package org.example

class StringTools implements Serializable {
  static String titleCase(String input) {
    if (!input) return ''
    return input.split(/\s+/).collect { it.capitalize() }.join(' ')
  }
}
