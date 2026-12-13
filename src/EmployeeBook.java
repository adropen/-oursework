public class EmployeeBook {
    private Employee[] employees = new Employee[10];
    public void printAllEmployees() {
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }
    public void calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp == null) {
                break;
            } else {
                count++;
                sum += emp.getSalary();
                
            }
        }
        if (count > 0) {
            System.out.println("Среднее значение = " + sum / count);
        } else {
            System.out.println("сори сотрудников нет");
        }
    }
    public void printTaxes(String taxType) {
        for (Employee emp : employees) {
            if (emp == null) {
                break;
            }
            switch (taxType) {
                case "PROPORTIONAL" -> {
                    System.out.println("Налог = " + (emp.getSalary() * 13 / 100));
                }
                case "PROGRESSIVE" -> {
                    if (emp.getSalary() < 150) {
                        System.out.println("Налог = " + (emp.getSalary() * 13 / 100));
                    } else if (emp.getSalary() < 350) {
                        System.out.println("Налог = " + (emp.getSalary() * 17 / 100));
                    } else {
                        System.out.println("Налог = " + (emp.getSalary() * 21 / 100));
                    }
                }
            }
        }
    }
    public void indexSalaries(int department, int percent) {
        for (Employee emp : employees) {
            if (emp == null) {
                break;
            }
            if (emp.getDepartment() != department) {
                continue;
            }
            int newZp= emp.getSalary() + (emp.getSalary() * percent / 100);
            emp.setSalary(newZp);
        }
    }
    public void findFirstEmployee(int department, int wage) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                continue;
            }
            if (employees[i].getDepartment() != department) {
                continue;
            }
            if (employees[i].getSalary() <= wage) {
                continue;
            }
            System.out.println("Порядковый номер: " + (i + 1));
            employees[i].printShortInfo();
            break;
        }

    }

    public void findEmployeesWithLowerSalary(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        while (i < employees.length) {
            if (employees[i] == null) {
                break;
            }
            if (employees[i].getSalary() <= wage) {
                count++;
                employees[i].printShortInfo();
            }
            if (count == employeeNumber) {
                break;
            }
            i++;
        }
    }
    public boolean addEmployee(Employee emp) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = emp;
                return true;
            }
        } return false;
    }
}
