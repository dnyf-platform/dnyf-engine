package dnyf.permissions;

public class PermissionRequest {

    public final String packageName;
    public final String permission;
    public final int userId;
    public final String reason;

    public PermissionRequest(String packageName, String permission, int userId, String reason) {
        this.packageName = packageName;
        this.permission = permission;
        this.userId = userId;
        this.reason = reason;
    }
}
