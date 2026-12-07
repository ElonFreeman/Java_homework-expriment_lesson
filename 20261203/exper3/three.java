public class three {
         public static class Employee {
        protected String name;
        private double salary;

        public Employee(String name) {
            this.name = name;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        public double getSalary() {
            return salary;
        }
    }

     public static class Clerk extends Employee {
        private double salary;

        public Clerk(String name, double salary) {
            super(name);
            this.salary = salary;
        }

        @Override
        public void setSalary(double salary) {
            this.salary = salary;
        }

        @Override
        public double getSalary() {
            return salary;
        }
    }

     public static class SalesPerson extends Employee {
        private double salary;
        private double sales;

        public SalesPerson(String name, double salary, double sales) {
            super(name);
            this.salary = salary;
            this.sales = sales;
        }

        @Override
        public void setSalary(double salary) {
            this.salary = salary;
        }

        public double getSalary(double name, double salary, double sales) {
            return salary + sales * 0.05;
        }
    }

     public static class Main3 {
        public static void main(String[] args) {
            Employee[] employees = new Employee[2];
            employees[0] = new Clerk("Zhang Ming", 5000);
            employees[1] = new SalesPerson("Li Hua", 3000, 50000);

            for (Employee emp : employees) {
                if (emp instanceof Clerk) {
                    System.out.println(emp.name + ": " + emp.getSalary() + " Yuan");
                } else if (emp instanceof SalesPerson) {
                    SalesPerson sp = (SalesPerson) emp;
                    System.out.println(sp.name + ": " + sp.getSalary(sp.name, sp.getSalary(), sp.sales) + " Yuan");
                }
            }
        }
    }
}
