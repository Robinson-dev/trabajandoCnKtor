package cl.arriagada.trabajandocnktor

class Producto(val id: Long=0,
               val nombre: String,
               val descripcion: String?,
               val precio: Double?,
               val stock: Int,
               var isDisponible: Boolean
)