import java.util.List;

public class Navigator {

    private RouteStrategy routeStrategy;

    // Constructor
    public Navigator(RouteStrategy strategy) {
        this.routeStrategy = strategy;
    }

    // Change strategy at runtime
    public void setRouteStrategy(RouteStrategy strategy) {
        this.routeStrategy = strategy;
    }

    public void buildRoute(String origin, String destination) {

        if (routeStrategy == null) {
            System.out.println("Please select a routing strategy.");
            return;
        }

        System.out.println("\n--- Calculating Route ---");

        List<String> route = routeStrategy.buildRoute(origin, destination);

        for (String step : route) {
            System.out.println(step);
        }
    }
}
