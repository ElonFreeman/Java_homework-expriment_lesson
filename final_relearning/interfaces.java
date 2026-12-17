public class interfaces {
    interface Flyable {
        public static final int AIRSPEED=100;
        public abstract void takeoff();
        public abstract void landing();
        default void fly() {
            System.err.println("aviation");
        }
        static void engine() {
            System.err.println("TOGA");
        }
    }
    static class boeing implements Flyable {
        
        @Override
        public void takeoff() {
            System.out.println("boeing_takeoff");
        }

        @Override
        public void landing() {
            System.out.println("boeing_landing");
        }
    }
    static class airbus implements Flyable {
        @Override
        public void takeoff() {
            System.out.println("airbus_takeoff");
        }
        
        @Override
        public void landing() {
            System.out.println("airbus_landing");
        }
    }

    public static void main(String[] args) {
        
        boeing B737=new boeing();
        airbus A320=new airbus();

        B737.takeoff();
        B737.landing();
        A320.takeoff();
        A320.landing();
        B737.fly();
        A320.fly();
        Flyable.engine();
    }
}
