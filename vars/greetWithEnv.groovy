// Shared library global step: greetWithEnv(name)
// Uses an env var if provided, otherwise falls back to name
def call(String name = 'equipo') {
  def prefix = env.GREETING_PREFIX ?: 'Hola'
  echo "${prefix}, ${name}!"
}
