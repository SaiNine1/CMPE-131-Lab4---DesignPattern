public class Main {

    public static void main(String[] args) {

        Navigator navigator = new Navigator(new RoadStrategy());

        navigator.buildRoute("Home", "Airport");

        System.out.println("\n[User selects Walking]");
        navigator.setRouteStrategy(new WalkingStrategy());
        navigator.buildRoute("Home", "Airport");

        System.out.println("\n[User selects Public Transport]");
        navigator.setRouteStrategy(new PublicTransportStrategy());
        navigator.buildRoute("Home", "Airport");

        System.out.println("\n[User selects Cycling]");
        navigator.setRouteStrategy(new CyclistStrategy());
        navigator.buildRoute("Home", "Airport");
    }
}
