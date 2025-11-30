package org.codecraft.config;

import io.quarkus.logging.Log;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RequestLoggingFilter implements ContainerRequestFilter {

    @Override
    public void filter(ContainerRequestContext context) {

        var method = context.getMethod();
        var path = context.getUriInfo().getPath();

        Log.infof("method: '%s' path: '%s'", method, path);
    }
}
