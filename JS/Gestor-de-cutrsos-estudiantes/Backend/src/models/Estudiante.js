class Estudiante {

    constructor(carnet, nombre, correo, genero, contraseña){
        this.carnet = carnet;
        this.nombre = nombre;
        this.correo = correo;
        this.genero = genero;
        this.contraseña = contraseña;
    }

//geters and setters
    getCarnet(){
        return this.carnet;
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


    setCarnet(carnet){
        this.carnet = carnet;
    }

}

module.exports = Estudiante;