import java.util.ArrayList;
import java.util.List;

public class WalkingStrategy implements RouteStrategy {

    @Override
    public List<String> buildRoute(String origin, String destination) {
        List<String> route = new ArrayList<>();

        route.add("Map includes pedestrian paths.");
        route.add("Walk through Central Park from " + origin + " to " + destination + ".");
        route.add("Estimated time: 2 hours.");

        return route;
    }
}
