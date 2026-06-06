package dnyf.permissions;

public class PermissionResult {

    public final boolean success;
    public final String message;

    public PermissionResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
