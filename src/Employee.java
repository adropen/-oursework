public class Employee {
    private String fullName;
    private int department;
    private int salary;
    private int id;
    private static int counter = 1;
    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        this.id = counter++;
    }
    public void setDepartment(int department) {
        this.department = department;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public int getDepartment() {
        return department;
    }

    public String getFullName() {
        return fullName;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj==null || getClass() != obj.getClass()) return false;
        Employee employee  = (Employee) obj;
        return this.salary == employee.salary;
    }

    @Override
    public String toString() {
        return "id = "+id+", Ф.И.О = " + fullName + ", отдел = " + department + ", ЗП = "+salary;
    }
    public void printShortInfo() {
        System.out.println("ФИО = "+fullName+", ЗП = "+ salary);
    }
}
