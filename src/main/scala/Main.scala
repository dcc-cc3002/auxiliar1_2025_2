object Main {
  def main(args: Array[String]): Unit = {
    println("Ingrese un número:")
    val num = scala.io.StdIn.readInt()
    if (Tarea0.isOdd(num)) {
      println("El número ingresado es impar")
    }
    else {
      println("El número ingresado es par")
    }
  }
}
