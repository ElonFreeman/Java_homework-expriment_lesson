import java.util.Scanner;

public class one {

    class Student {

        private String name;
        private int age;
        private double score;

        Student() {
        }

        Student(String name, int age, double score) {
        }

        String getname() {
            return name;
        }

        int getage() {
            return age;
        }

        double getscore() {
            return score;
        }

        void setname(String name) {
            this.name = name;
        }

        void setage(int age) {
            if (age >= 1 && age <= 120) {
                this.age = age;
            } else {
                this.age = 18;
            }
        }

        void setscore(double score) {
            if (score >= 0 && score <= 100) {
                this.score = score;
            } else {
                this.score = 0;
            }
        }

        @Override 
        public String toString() {
            return "name:"+name+"age:"+age+"score:"+score;
        }
    }

    public class test {

        public void main() {
            Scanner reader = new Scanner(System.in);
            String name = reader.next();
            int age = reader.nextInt();
            double score = reader.nextDouble();

            Student stu = new Student();
            stu.setname(name);
            stu.setage(age);
            stu.setscore(score);

            System.out.println(stu.getname());
            System.out.println(stu.getage());
            System.out.println(stu.getscore());
            System.out.println(stu.toString());
        }
    }
}