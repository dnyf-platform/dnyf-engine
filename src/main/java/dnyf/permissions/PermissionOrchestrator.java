package dnyf.permissions;

public class PermissionOrchestrator {

    private static String lastAction = "";

    public static PermissionResult grant(PermissionRequest req) {
        try {
            SystemBridge.grant(req.packageName, req.permission, req.userId);

            lastAction = "GRANT " + req.packageName + " " + req.permission;

            return new PermissionResult(true,
                    "Granted " + req.permission + " to " + req.packageName);

        } catch (Exception e) {
            return new PermissionResult(false,
                    "Grant failed: " + e.getMessage());
        }
    }

    public static void undoLast() {
        if (lastAction.isEmpty()) {
            System.out.println("[DNYF] Nothing to rollback");
            return;
        }

        System.out.println("[DNYF] Rolling back: " + lastAction);
        lastAction = "";
    }
}
