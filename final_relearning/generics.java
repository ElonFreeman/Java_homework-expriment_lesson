public class generics {

    static class plane<boeing,airbus> {
        private boeing b737;
        private airbus a320;

        void setBoeing(boeing b737) {
            this.b737=b737;
        }
        void setAirbus(airbus a320) {
            this.a320=a320;
        }
        boeing getBoeing() {
            return b737;
        }
        airbus geAirbus() {
            return a320;
        }
    }

    public static void main(String[] args) {
        plane fly=new plane<String,String>();
        fly.setAirbus("a320");
        fly.setBoeing("b737");
        System.out.println(fly.geAirbus());
        System.out.println(fly.getBoeing());

        plane pl=new plane<Integer,Integer>();
        fly.setAirbus(320);
        fly.setBoeing(737);
        System.out.println(fly.geAirbus());
        System.out.println(fly.getBoeing());
    }
}
