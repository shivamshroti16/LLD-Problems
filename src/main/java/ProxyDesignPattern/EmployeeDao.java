package ProxyDesignPattern;

public interface EmployeeDao {
    public void createUser(String client,EmployeeDao employeeDao) throws Exception;
    public void editUser(String client,EmployeeDao employeeDao) throws Exception;
    public void deleteUser(String client,EmployeeDao employeeDao) throws Exception;

}
