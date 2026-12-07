public class one {

        public static class Student {
        protected String name;
        protected String major;
        protected int age;

        public Student(String name, String major, int age) {
            this.name = name;
            this.major = major;
            this.age = age;
        }

        public void getInfo() {
            System.out.println("Name: " + name);
            System.out.println("Major: " + major);
            System.out.println("Age: " + age);
        }
    }

     public static class GraduateStudent extends Student {
        private String researchDirection;

        public GraduateStudent(String name, String major, int age, String researchDirection) {
            super(name, major, age);
            this.researchDirection = researchDirection;
        }

        public void showResearch() {
            System.out.println("Research Direction: " + researchDirection);
        }
    }

    public class Main1 {
        public static void main(String[] args) {
            GraduateStudent gs = new GraduateStudent("Zhang San", "Computer Science and Technology", 20, "Interactive Technology and Human Behavior");
            gs.getInfo();
            gs.showResearch();
        }
    }
}
