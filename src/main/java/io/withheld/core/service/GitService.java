/* Licensed under Apache-2.0 */
package io.withheld.core.service;

import reactor.core.publisher.Mono;
import io.withheld.core.domain.Project;

/** @author Chris Turner (***REDACTED-EMAIL***) */
public interface GitService {

  Mono<Project> clone(Project url);
}
