class AppConfiguration {
    static String appName;
    static String version;
    static int maxSessions;
    static {
        appName = "Akash Application";
        version = "2.0";
        maxSessions = 100;
        System.out.println("Configuration Initialized!");
    }

    static void displayConfiguration() {

        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static void checkVersion(String requestedVersion) {

        if (version.equals(requestedVersion)) {
            System.out.println("Version " + requestedVersion + " is supported.");
        } 
        else {
            System.out.println("Version " + requestedVersion + " is not supported.");
        }
    }
}

public class ApplicationConf {

    public static void main(String[] args) {

        // Display configuration
        AppConfiguration.displayConfiguration();

        System.out.println("----------------------");

        // Check versions without creating objects
        AppConfiguration.checkVersion("2.0");
        AppConfiguration.checkVersion("3.0");
    }
}
