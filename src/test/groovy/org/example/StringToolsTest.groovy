package org.example

import org.junit.Test
import static org.junit.Assert.*

class StringToolsTest {
  @Test
  void titleCase_handlesNullAndEmpty() {
    assertEquals('', StringTools.titleCase(null))
    assertEquals('', StringTools.titleCase(''))
  }

  @Test
  void titleCase_capitalizesWords() {
    assertEquals('Hola Mundo', StringTools.titleCase('hola mundo'))
  }
}
