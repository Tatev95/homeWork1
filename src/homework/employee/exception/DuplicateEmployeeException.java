package homework.employee.exception;

public class DuplicateEmployeeException extends Exception{
    public DuplicateEmployeeException(String message){
        super(message);
    }
}
