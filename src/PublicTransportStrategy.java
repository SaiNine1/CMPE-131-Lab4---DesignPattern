import java.util.ArrayList;
import java.util.List;

public class PublicTransportStrategy implements RouteStrategy {

    @Override
    public List<String> buildRoute(String origin, String destination) {
        List<String> route = new ArrayList<>();

        route.add("Map includes train and bus lines.");
        route.add("Take Bus #42 from " + origin + " to " + destination + ".");
        route.add("Estimated time: 45 minutes.");

        return route;
    }
}
