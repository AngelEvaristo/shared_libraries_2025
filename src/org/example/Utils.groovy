package org.example

class Utils implements Serializable {
  static String buildTag(String branch, String buildNumber) {
    return "${branch}-${buildNumber}"
  }
}
