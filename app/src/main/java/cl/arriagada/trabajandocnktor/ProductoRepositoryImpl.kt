package cl.arriagada.trabajandocnktor

import androidx.room.util.copy

class ProductoRepositoryImpl: Productorepository{

     val bd = mutableMapOf<Long, Producto>()
    private var nextId: Long = 1

    override fun guardar(producto: Producto): Producto{
        val nuevoProducto = producto.copy(id = nextId++)
        bd[nuevoProducto.id] = nuevoProducto
        println("[oracle-sim] CREADO: insert into productos. id: ${nuevoProducto.id}")
        return nuevoProducto
    }

    override fun buscarPorId(id: Long): Producto?{
        println("[Oracle-Sim] READ: SELECT * FROM PRODUCTOS WHERE ID = $id")
        return bd[id]
    }

    override fun buscarTodos(): List<Producto> {
        // ORM genera: SELECT * FROM PRODUCTOS
        println("[Oracle-Sim] READ: SELECT * FROM PRODUCTOS")
        return bd.values.toList()
    }

    override fun actualizar(producto: Producto): Producto? {
        if (!bd.containsKey(producto.id)) {
            return null // Producto no existe
        }
        // ORM genera: UPDATE PRODUCTOS SET NOMBRE = :nombre, PRECIO = :precio WHERE ID = :id
        bd[producto.id] = producto
        println("[Oracle-Sim] ACTUALIZADO: UPDATE PRODUCTOS SET... WHERE ID = ${producto.id}")
        return producto
    }

    override fun eliminarPorId(id: Long): Boolean {
        // ORM genera: DELETE FROM PRODUCTOS WHERE ID = :id
        val fueEliminado = bd.remove(id) != null
        if (fueEliminado) {
            println("[Oracle-Sim] ELIMINADO: DELETE FROM PRODUCTOS WHERE ID = $id")
        }
        return fueEliminado
    }
}