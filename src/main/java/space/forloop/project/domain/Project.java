package space.forloop.project.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;

/** @author Chris Turner (***REDACTED-EMAIL***) */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Project {

  @Id @Builder.Default private String id = UUID.randomUUID().toString();

  private String source;

  private String gitBaseDirectory;

  private String workingDirectory;

  private String position;

  private String level;

  private String applicant;

  @Builder.Default
  private boolean underReview = true;

  @Builder.Default
  private long created = Instant.now().toEpochMilli();

  @Builder.Default
  private HashSet<Reviewer> reviewers = new HashSet<>();

  @Builder.Default
  private HashSet<Feedback> feedback = new HashSet<>();

}
