package cl.arriagada.trabajandocnktor

abstract class Productorepository {
    abstract fun guardar(producto: Producto): Producto

    abstract fun buscarPorId(id: Long): Producto?

    abstract fun buscarTodos(): List<Producto>

    abstract fun actualizar(producto: Producto): Producto?

    abstract fun eliminarPorId(id: Long): Boolean

}