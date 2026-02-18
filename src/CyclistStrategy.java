import java.util.ArrayList;
import java.util.List;

public class CyclistStrategy implements RouteStrategy {

    @Override
    public List<String> buildRoute(String origin, String destination) {
        List<String> route = new ArrayList<>();

        route.add("Avoiding highways and stairs.");
        route.add("Bike via the river trail from " + origin + " to " + destination + ".");
        route.add("Estimated time: 1 hour 15 minutes.");

        return route;
    }
}
