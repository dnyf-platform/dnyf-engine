package dnyf.permissions;

public class SystemBridge {

    public static void grant(String pkg, String perm, int userId) {
        System.out.println("[DNYF-SIM] GRANT " + perm + " -> " + pkg + " (user " + userId + ")");
    }

    public static void revoke(String pkg, String perm, int userId) {
        System.out.println("[DNYF-SIM] REVOKE " + perm + " -> " + pkg + " (user " + userId + ")");
    }
}
