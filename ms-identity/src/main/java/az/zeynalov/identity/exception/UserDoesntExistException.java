package az.zeynalov.identity.exception;

public class UserDoesntExistException extends RuntimeException {

  private UserDoesntExistException(String message) {
    super(message);
  }

  public static UserDoesntExistException of(String message){
    return new UserDoesntExistException(message);
  }
}
