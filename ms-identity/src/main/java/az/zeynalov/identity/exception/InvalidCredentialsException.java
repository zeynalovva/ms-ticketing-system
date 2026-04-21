package az.zeynalov.identity.exception;

public class InvalidCredentialsException extends RuntimeException {

  private InvalidCredentialsException(String message) {
    super(message);
  }

  public static InvalidCredentialsException of(String message){
    return new InvalidCredentialsException(message);
  }
}
