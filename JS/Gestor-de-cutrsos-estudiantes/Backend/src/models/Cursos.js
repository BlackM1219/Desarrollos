class Cursos {
    constructor(codigo, nombre, creditos, codigo_profesor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.codigo_profesor = codigo_profesor; 
        this.listaEstudiantes = [];
    }

    getCodigo() {
        return this.codigo;
    }

    getNombre() {
        return this.nombre;
    }

    getCreditos() {
        return this.creditos;
    }

    getcodigo_profesorr() {
        return this.codigo_profesor; 
    }
}

module.exports = Cursos;
