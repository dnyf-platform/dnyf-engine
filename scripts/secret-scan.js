const fs = require("fs");
const path = require("path");

// Only detect REAL secret patterns (not words)
const PATTERNS = [
  /AKIA[0-9A-Z]{16}/,                 // AWS key pattern
  /AIza[0-9A-Za-z\-_]{35}/,           // Google API key
  /-----BEGIN RSA PRIVATE KEY-----/,  // private key blocks
  /-----BEGIN PRIVATE KEY-----/,      // generic private key
  /[A-Za-z0-9]{40}/,                  // long raw token (generic heuristic)
  /access_key\s*=\s*['"][^'"]+['"]/i,
  /secret_key\s*=\s*['"][^'"]+['"]/i,
  /api_key\s*=\s*['"][^'"]+['"]/i
];

function scanFile(filePath) {
  const content = fs.readFileSync(filePath, "utf8");

  for (const pattern of PATTERNS) {
    if (pattern.test(content)) {
      console.log(`🚨 DNYF ALERT: REAL SECRET PATTERN FOUND → ${filePath}`);
      process.exit(1);
    }
  }
}

function walk(dir) {
  const entries = fs.readdirSync(dir);

  for (const file of entries) {
    const fullPath = path.join(dir, file);

    if (fullPath.includes("node_modules") || fullPath.includes(".git")) {
      continue;
    }

    if (fs.statSync(fullPath).isDirectory()) {
      walk(fullPath);
    } else {
      scanFile(fullPath);
    }
  }
}

walk(process.cwd());
console.log("✅ No secrets detected — clean build state.");
