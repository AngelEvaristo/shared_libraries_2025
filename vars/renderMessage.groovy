// Shared library global step: renderMessage(name, build, status)
// Reads a template from resources and replaces placeholders

def call(String name, String build, String status) {
  def template = libraryResource('message-template.txt')
  def msg = template
    .replace('{{name}}', name)
    .replace('{{build}}', build)
    .replace('{{status}}', status)
  echo msg
}
