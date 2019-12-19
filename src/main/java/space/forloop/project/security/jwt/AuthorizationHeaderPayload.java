/* Licensed under Apache-2.0 */
package space.forloop.project.security.jwt;

import org.springframework.http.HttpHeaders;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/** @author Chris Turner (***REDACTED-EMAIL***) */
public class AuthorizationHeaderPayload {

  public static Mono<String> extract(final ServerWebExchange serverWebExchange) {
    return Mono.justOrEmpty(
        serverWebExchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION));
  }
}
