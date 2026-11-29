package dmit2015.restclient;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.ext.ResponseExceptionMapper;

public class AuthorizationResponseMapper
        implements ResponseExceptionMapper<WebApplicationException> {

    @Override
    public WebApplicationException toThrowable(Response response) {
        int status = response.getStatus();

        String message = switch (status) {
            case 401 -> "Your access token has expired or is invalid. Please log out and log in again.";
            case 403 -> "Access denied. You do not have permission to perform this operation.";
            default -> "Authorization error.";
        };

        return new WebApplicationException(message, status);
    }

    @Override
    public boolean handles(
            int status,
            MultivaluedMap<String, Object> headers) {
        return status == 401 || status == 403;
    }
}
