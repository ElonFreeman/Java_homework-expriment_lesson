public class twothree {
    
    public static class invalidage extends Exception {
        invalidage(String msg){
            super(msg);
        }
    }

    public static void setage(int age) throws invalidage {
        if(age<0 || age>150) {
            throw new invalidage("age illegally");
        } else {
            System.out.println("age setting successfully");
        }
    }

    public static void main() {
        try {
            setage(151);
        } catch (invalidage e) {
            System.out.println(e.getMessage());
        }

        try {
            setage(-1);
        } catch (invalidage e) {
            System.out.println(e.getMessage());
        }

        try {
            setage(20);
        } catch (invalidage e) {
            System.out.println(e.getMessage());
        }
    }
}
