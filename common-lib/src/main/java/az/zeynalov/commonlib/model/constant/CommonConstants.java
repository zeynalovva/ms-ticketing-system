package az.zeynalov.commonlib.model.constant;

import lombok.NoArgsConstructor;

@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class CommonConstants {

  public static final class JwtConstants{
    public static final String USED_ID = "user_id";
    public static final String EMAIL = "email";
    public static final String ROLES = "roles";
    public static final String FIRST_NAME = "first_name";
    public static final String LAST_NAME = "last_name";
  }


  @NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
  public static final class HttpHeader {
    public static final String X_FORWARDED_FOR = "X-Forwarded-For";
    public static final String X_USER_ID = "X-User-ID";
    public static final String X_MOBILE_NUMBER = "X-Mobile-Number";
    public static final String X_USERNAME = "X-Username";
    public static final String X_USER_ROLE = "X-User-Role";
    public static final String X_USER_STATUS = "X-User-Status";
    public static final String X_REQUEST_ID = "X-Request-ID";
    public static final String AUTHORIZATION = "Authorization";
  }

  @NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
  public static final class PageConstants {
    public static final String DEFAULT_PAGE_SIZE = "20";
    public static final String DEFAULT_PAGE = "0";
  }
}
