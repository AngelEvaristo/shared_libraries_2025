package org.example

import com.lesfurets.jenkins.unit.BasePipelineTest
import org.junit.Before
import org.junit.Test

class VarsStepsTest extends BasePipelineTest {
  def sayHello

  @Before
  void setUp() {
    super.setUp()
    sayHello = loadScript('vars/sayHello.groovy')
  }

  @Test
  void sayHello_printsMessage() {
    sayHello.call('Ana')
    assertTrue(helper.callStack.find { it.methodName == 'echo' && it.args[0].toString().contains('Ana') })
  }
}
