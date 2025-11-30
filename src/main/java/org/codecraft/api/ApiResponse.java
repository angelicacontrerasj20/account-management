package org.codecraft.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.RestResponse;

public class ApiResponse<T> {

    public int code;
    public String status;
    public String message;
    
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public T data;

    public ApiResponse(int code, String status, String message, T data) {
        this.code = code;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public Response response() {
        return Response.status(code).entity(this).build();
    }

    public RestResponse<ApiResponse<T>> restResponse() {
        return RestResponse.status(RestResponse.Status.fromStatusCode(code), this);
    }

    public static <T> ApiResponse<T> status(Response.StatusType statusType, String message) {
        return new ApiResponse<>(statusType.getStatusCode(), statusType.getReasonPhrase(), message, null);
    }

    public static <T> ApiResponse<T> ok(String message, T data) {
        return new ApiResponse<>(RestResponse.Status.OK.getStatusCode(), RestResponse.Status.OK.getReasonPhrase(), message, data);
    }

    public static <T> ApiResponse<T> created(String message) {
        return new ApiResponse<>(RestResponse.Status.OK.getStatusCode(), RestResponse.Status.OK.getReasonPhrase(), message, null);
    }

    public static <T> ApiResponse<T> notFound(String message) {
        return new ApiResponse<>(RestResponse.Status.OK.getStatusCode(), RestResponse.Status.OK.getReasonPhrase(), message, null);
    }


}