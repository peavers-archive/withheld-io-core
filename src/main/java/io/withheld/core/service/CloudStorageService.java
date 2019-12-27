/* Licensed under Apache-2.0 */
package io.withheld.core.service;

import java.io.File;
import java.io.IOException;

/** @author Chris Turner (***REDACTED-EMAIL***) */
public interface CloudStorageService {

  String uploadFile(File file, String name, String bucketName) throws IOException;
}
