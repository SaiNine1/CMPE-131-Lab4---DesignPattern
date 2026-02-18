import java.util.ArrayList;
import java.util.List;

public class RoadStrategy implements RouteStrategy {

    @Override
    public List<String> buildRoute(String origin, String destination) {
        List<String> route = new ArrayList<>();

        route.add("Map limits to roads only.");
        route.add("Drive from " + origin + " to " + destination + " via Highway 101.");
        route.add("Estimated time: 30 minutes.");

        return route;
    }
}