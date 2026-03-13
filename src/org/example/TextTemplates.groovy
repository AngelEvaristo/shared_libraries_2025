package org.example

class TextTemplates implements Serializable {
  static String banner(String text) {
    def line = '=' * (text.size() + 8)
    return "${line}\n=== ${text} ===\n${line}"
  }
}
