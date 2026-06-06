package dnyf.cli;

import dnyf.permissions.PermissionOrchestrator;
import dnyf.permissions.PermissionRequest;
import dnyf.permissions.PermissionResult;

public class DnyfPermCLI {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("DNYF CLI ready");
            System.out.println("Usage:");
            System.out.println("  grant <package> <permission> <userId> [reason]");
            System.out.println("  rollback");
            System.out.println("  audit");
            return;
        }

        String command = args[0];

        switch (command) {

            case "grant":

                if (args.length < 4) {
                    System.out.println("Usage: grant <package> <permission> <userId> [reason]");
                    return;
                }

                PermissionRequest req = new PermissionRequest(
                        args[1],
                        args[2],
                        Integer.parseInt(args[3]),
                        args.length > 4 ? args[4] : "CLI request"
                );

                PermissionResult result = PermissionOrchestrator.grant(req);

                System.out.println("[DNYF] " + result.message);
                break;

            case "rollback":

                PermissionOrchestrator.undoLast();
                System.out.println("[DNYF] rollback executed");
                break;

            case "audit":

                System.out.println("[DNYF] audit log located at /data/local/tmp/dnyf_permission_log.txt");
                break;

            default:

                System.out.println("Unknown command: " + command);
        }
    }
}
