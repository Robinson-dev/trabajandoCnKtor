package cl.arriagada.trabajandocnktor

class main {
    // Archivo: src/main/kotlin/main.kt (Demostración del CRUD)

    fun main() {
        val repository = ProductoRepositoryImpl()

        println("----- 1. C - CREATE (Crear Productos) -----")

        // Crear el primer producto
        val lapiz = Producto(nombre = "Lápiz Grafito HB", descripcion = "Lápiz de madera", precio = 0.50, stock = 1000)
        val lapizGuardado = repository.guardar(lapiz)
        println("Producto Guardado: $lapizGuardado")

        // Crear el segundo producto
        val cuaderno = Producto(nombre = "Cuaderno Anillado", descripcion = "Cuaderno de 100 hojas", precio = 3.25, stock = 500)
        repository.guardar(cuaderno)

        println("\n----- 2. R - READ (Leer Productos) -----")

        // Leer por ID
        val productoBuscado = repository.buscarPorId(lapizGuardado.id)
        println("Búsqueda por ID ${lapizGuardado.id}: $productoBuscado")

        // Leer todos
        val todosLosProductos = repository.buscarTodos()
        println("Lista Completa (Total ${todosLosProductos.size}):")
        todosLosProductos.forEach { println(" - ${it.nombre}") }

        println("\n----- 3. U - UPDATE (Actualizar Producto) -----")

        // Creamos una COPIA con el stock y precio modificados (la inmutabilidad de Kotlin)
        val lapizActualizado = lapizGuardado.copy(
            precio = 0.75, // Sube el precio
            stock = 999    // Se vendió uno
        )

        val resultadoActualizado = repository.actualizar(lapizActualizado)
        println("Producto Actualizado: ${resultadoActualizado?.precio}")

        println("\n----- 4. D - DELETE (Eliminar Producto) -----")

        // Eliminar el producto
        val fueEliminado = repository.eliminarPorId(lapizGuardado.id)
        println("El producto con ID ${lapizGuardado.id} fue eliminado: $fueEliminado")

        // Verificar que ya no exista
        val productoEliminado = repository.buscarPorId(lapizGuardado.id)
        println("Búsqueda después de eliminar: $productoEliminado")
    }
}