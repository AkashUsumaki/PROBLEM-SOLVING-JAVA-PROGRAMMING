// Abstract Base Class
abstract class RobotModule {
    // Module ID must not be modified after initialization
    final String moduleId;
    protected String moduleName;

    RobotModule(String moduleId, String moduleName) {
        this.moduleId = moduleId;
        this.moduleName = moduleName;
    }

    // Common module identification mechanism - final so subclasses cannot alter it
    public final void identifyModule() {
        System.out.println("Module ID: " + moduleId + " | Subsystem: " + moduleName);
    }

    // Abstract methods: each module defines its own initialization and operation
    public abstract void initialize();
    public abstract void executeOperation();
}

// Subclass 1: Navigation Module
class NavigationModule extends RobotModule {
    private String destination;

    NavigationModule(String moduleId, String destination) {
        super(moduleId, "Navigation");
        this.destination = destination;
    }

    @Override
    public void initialize() {
        System.out.println("Initializing GPS, IMU sensors, and path-planning map...");
    }

    @Override
    public void executeOperation() {
        System.out.println("Calculating optimal route and navigating toward: " + destination);
    }
}

// Subclass 2: Object Detection Module
class ObjectDetectionModule extends RobotModule {
    private double detectionRangeMeters;

    ObjectDetectionModule(String moduleId, double detectionRangeMeters) {
        super(moduleId, "Object Detection");
        this.detectionRangeMeters = detectionRangeMeters;
    }

    @Override
    public void initialize() {
        System.out.println("Loading computer vision model and calibrating cameras...");
    }

    @Override
    public void executeOperation() {
        System.out.println("Scanning environment within " + detectionRangeMeters + " meters for objects.");
    }
}

// Subclass 3: Obstacle Avoidance Module
class ObstacleAvoidanceModule extends RobotModule {
    private double safeDistanceMeters;

    ObstacleAvoidanceModule(String moduleId, double safeDistanceMeters) {
        super(moduleId, "Obstacle Avoidance");
        this.safeDistanceMeters = safeDistanceMeters;
    }

    @Override
    public void initialize() {
        System.out.println("Activating LiDAR and ultrasonic proximity sensors...");
    }

    @Override
    public void executeOperation() {
        System.out.println("Monitoring surroundings and maintaining safe clearance of " + safeDistanceMeters + " meters.");
    }
}

// Driver Class
public class AutomationRobot {
    public static void main(String[] args) {
        RobotModule nav = new NavigationModule("MOD-NAV-01", "Warehouse Zone B");
        RobotModule detect = new ObjectDetectionModule("MOD-OBJ-02", 15.0);
        RobotModule avoid = new ObstacleAvoidanceModule("MOD-OBS-03", 1.5);

        RobotModule[] modules = { nav, detect, avoid };

        System.out.println("=== Autonomous Robot Control System ===");
        for (RobotModule module : modules) {
            System.out.println("----------------------------------------");
            module.identifyModule();
            module.initialize();
            module.executeOperation();
        }
    }
}