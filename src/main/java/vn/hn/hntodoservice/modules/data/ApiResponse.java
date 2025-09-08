package vn.hn.hntodoservice.modules.data;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    @Builder.Default
    public static final String SUCCESS = "200";
    public static final String FAIL = "500";
    private String code;
    private String message;
    private T result;
    
    public static <T> ApiResponse<T> ok(T result) {
        return restResult(result, SUCCESS, "Thành công");
    }
    
    public static <T> ApiResponse<T> ok() {
        return restResult(null, SUCCESS, "Thành công");
    }
    
    private static <T> ApiResponse<T> restResult(T result, String code, String message) {
        ApiResponse<T> r = new ApiResponse<>();
        r.setCode(code);
        r.setResult(result);
        r.setMessage(message);
        return r;
    }
}
