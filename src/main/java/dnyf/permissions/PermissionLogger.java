package dnyf.permissions;

import java.io.FileWriter;
import java.io.IOException;

public class PermissionLogger {

    private static final String LOG_FILE = "/data/local/tmp/dnyf_permission_log.txt";

    public static void log(String event) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
            fw.write(System.currentTimeMillis() + " | " + event + "\n");
        } catch (IOException ignored) {}
    }
}
