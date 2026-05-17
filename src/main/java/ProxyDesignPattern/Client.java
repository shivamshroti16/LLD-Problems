package ProxyDesignPattern;

public class Client {
    public static void main(String args[]) throws Exception {
        EmployeeDao employeeDao = new EmployeeDaoProxy();

        employeeDao.createUser("ADMIN", null);
    }
}
