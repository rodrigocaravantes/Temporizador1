object Temporizador1 {
  def unaVezPorSegundo(fcallback: () => Unit): Unit = {
    var n = 0
    var continue = true
    while (continue) {
      fcallback()
      Thread sleep 1000
      if n == 6 then continue = false
      n += 1
    }
  }

  def tiempoVuela(): Unit = {
    println("The time fly and never comeback...")
  }

  def main(args: Array[String]): Unit = {
    unaVezPorSegundo(tiempoVuela)
  }
}

