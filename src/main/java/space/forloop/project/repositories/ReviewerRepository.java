/* Licensed under Apache-2.0 */
package space.forloop.project.repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import space.forloop.project.domain.Reviewer;

/** @author Chris Turner (***REDACTED-EMAIL***) */
public interface ReviewerRepository extends ReactiveMongoRepository<Reviewer, String> {}
