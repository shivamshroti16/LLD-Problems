package ProxyDesignPattern;

public class EmployeeDaoImpl implements EmployeeDao{

    @Override
    public void createUser(String client,EmployeeDao employeeDao) {
        System.out.println("user is created");
        return;
    }

    @Override
    public void editUser(String client,EmployeeDao employeeDao) {
        System.out.println("user is edited");
        return;
    }

    @Override
    public void deleteUser(String client,EmployeeDao employeeDao) {
        System.out.println("user is deleted");
        return;
    }
}
