class Profesor{
 
    constructor(codigo, nombre, correo, genero, contraseña){
        this.codigo = codigo;
        this.nombre = nombre;
        this.correo = correo;
        this.genero = genero;
        this.contraseña = contraseña;
    }

    //geters and setters
    getCodigo(){
        return this.codigo;
    }
    getNombre(){
        return this.nombre;
    }
    getCorreo(){
        return this.correo;
    }
    getGenero(){
        return this.genero;
    }
    getContraseña(){
        return this.contraseña;
    }
    
}

module.exports = Profesor;