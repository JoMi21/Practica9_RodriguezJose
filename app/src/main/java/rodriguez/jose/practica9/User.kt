package rodriguez.jose.practica9

data class User(var name: String? = null, var lastName: String? = null, var age: Int? = null){
    override fun toString(): String {
        return "Nombre: $name, Apellidos: $lastName, Edad: $age"
    }
}
