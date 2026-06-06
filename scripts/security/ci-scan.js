const fs = require("fs");
const path = require("path");
const crypto = require("crypto");
const chalk = require("chalk");

// -------------------------
// CI CONFIG
// -------------------------

const IGNORE_DIRS = new Set([
  "node_modules",
  ".git",
  ".githooks",
  "dist",
  "build",
  ".next",
  ".cache",
  "coverage"
]);

const RULES = [
  /AKIA[0-9A-Z]{16}/,                 // AWS keys
  /AIza[0-9A-Za-z\-_]{35}/,          // Google API keys
  /-----BEGIN (RSA|PRIVATE) KEY-----/,
  /password\s*=\s*['"]/i,
  /secret\s*=\s*['"]/i,
  /token\s*=\s*['"]/i,
  /api[_-]?key\s*=\s*['"]/i
];

// -------------------------
// REPORT STORAGE
// -------------------------

const REPORT = {
  timestamp: new Date().toISOString(),
  issues: []
};

// -------------------------
// UTIL
// -------------------------

function sha256(input) {
  return crypto.createHash("sha256").update(input).digest("hex");
}

// -------------------------
// DETECTION ENGINE
// -------------------------

function scanContent(filePath, content) {
  for (const rule of RULES) {
    if (rule.test(content)) {
      REPORT.issues.push({
        file: filePath,
        match: rule.toString(),
        hash: sha256(filePath + rule.toString()),
      });

      console.log(chalk.red(`🚨 SECURITY ISSUE → ${filePath}`));
    }
  }
}

// -------------------------
// LANGUAGE HANDLING
// -------------------------

function scanFile(filePath) {
  const content = fs.readFileSync(filePath, "utf8");
  scanContent(filePath, content);
}

// -------------------------
// WALKER
// -------------------------

function shouldIgnore(dir) {
  return IGNORE_DIRS.has(path.basename(dir));
}

function walk(dir) {
  const files = fs.readdirSync(dir);

  for (const file of files) {
    const fullPath = path.join(dir, file);

    if (shouldIgnore(fullPath)) continue;

    const stat = fs.statSync(fullPath);

    if (stat.isDirectory()) {
      walk(fullPath);
    } else {
      scanFile(fullPath);
    }
  }
}

// -------------------------
// OUTPUT REPORTS
// -------------------------

function writeReports() {
  const jsonPath = "security-ci/reports/report.json";

  fs.writeFileSync(jsonPath, JSON.stringify(REPORT, null, 2));

  console.log("\n📊 CI SECURITY REPORT GENERATED");
  console.log(`Report: ${jsonPath}`);

  if (REPORT.issues.length > 0) {
    console.log(chalk.red(`❌ Build FAILED — ${REPORT.issues.length} issue(s)`));
    process.exit(1);
  } else {
    console.log(chalk.green("✅ Build PASSED — Clean Security State"));
  }
}

// -------------------------
// EXECUTION
// -------------------------

console.log("🧠 DNYF CI Security Engine Starting...");
walk(process.cwd());
writeReports();
