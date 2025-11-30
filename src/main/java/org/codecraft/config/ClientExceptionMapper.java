package org.codecraft.config;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.codecraft.api.ApiResponse;
import org.jboss.resteasy.reactive.ClientWebApplicationException;

@Provider
public class ClientExceptionMapper implements ExceptionMapper<ClientWebApplicationException> {

    @Override
    public Response toResponse(ClientWebApplicationException ex) {
        var statusInfo = ex.getResponse().getStatusInfo();
        var resp = new ApiResponse<>(statusInfo.getStatusCode(), statusInfo.getReasonPhrase(), statusInfo.getReasonPhrase(), null);

        return resp.response();
    }
}
