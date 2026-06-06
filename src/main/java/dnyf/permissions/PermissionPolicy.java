package dnyf.permissions;

import java.util.HashSet;
import java.util.Set;

public class PermissionPolicy {

    private static final Set<String> BLOCKED_PERMISSIONS = new HashSet<>();

    static {
        BLOCKED_PERMISSIONS.add("android.permission.READ_SMS");
        BLOCKED_PERMISSIONS.add("android.permission.RECEIVE_SMS");
        BLOCKED_PERMISSIONS.add("android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static boolean isAllowed(PermissionRequest req) {
        if (BLOCKED_PERMISSIONS.contains(req.permission)) return false;
        if (req.packageName == null || req.packageName.isEmpty()) return false;
        return true;
    }
}
