package ProxyDesignPattern;

public class EmployeeDaoProxy implements EmployeeDao{

    EmployeeDao employeeDao ;

    EmployeeDaoProxy(){
        employeeDao = new EmployeeDaoImpl();
    }

    @Override
    public void createUser(String client,EmployeeDao employeeDao1) throws Exception {
        if("ADMIN".equals(client)){
            employeeDao.createUser(client,employeeDao);
            return;
        }
        throw new Exception("Access Denied");
    }

    @Override
    public void editUser(String client,EmployeeDao employeeDao) throws Exception {
        if("ADMIN".equals(client)){
            employeeDao.editUser(client,employeeDao);
            return;
        }
        throw new Exception("Access Denied");
    }

    @Override
    public void deleteUser(String client,EmployeeDao employeeDao) throws Exception {
        if("ADMIN".equals(client)){
            employeeDao.deleteUser(client,employeeDao);
            return;
        }
        throw new Exception("Access Denied");
    }
}
