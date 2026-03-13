// Shared library global step: printBanner(text)
// Renders a banner from resources
import org.example.TextTemplates

def call(String text = 'Build') {
  echo TextTemplates.banner(text)
}
