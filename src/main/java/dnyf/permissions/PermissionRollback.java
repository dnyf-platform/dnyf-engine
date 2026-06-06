package dnyf.permissions;

import java.util.Stack;

public class PermissionRollback {

    static class Action {
        String pkg;
        String perm;
        int userId;

        Action(String p, String pe, int u) {
            pkg = p;
            perm = pe;
            userId = u;
        }
    }

    private static final Stack<Action> history = new Stack<>();

    public static void recordGrant(String pkg, String perm, int userId) {
        history.push(new Action(pkg, perm, userId));
    }

    public static void rollbackLast() {
        if (history.isEmpty()) return;
        Action a = history.pop();
        try {
            SystemBridge.revoke(a.pkg, a.perm, a.userId);
        } catch (Exception ignored) {}
    }
}
