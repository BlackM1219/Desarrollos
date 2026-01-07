const Estudiante = require("../models/Estudiante");
const Cursos = require("../models/Cursos");
const {
  listaEstudiantes,
  listaProfesores,
  listaCursos,
  listaActividades,
} = require("../database/database");
const Profesor = require("../models/Profesor");
const Actividades = require("../models/Actividades");


const registroEstudiante = (req, res) => {
  const { carnet, nombre, correo, genero, contraseña } = req.body;
  const estudiante = new Estudiante(carnet, nombre, correo, genero, contraseña);

  listaEstudiantes.push(estudiante);
  res.status(200).json({ msg: "El estudiante se registró correctamente" });
};

function registroProfesor(req, res) {
  const { codigo, nombre, correo, genero, contraseña } = req.body;
  const profesor = new Profesor(codigo, nombre, correo, genero, contraseña);

  listaProfesores.push(profesor); // Agregar profesor a la lista

  res.status(200).json({ msg: "El profesor se registró correctamente" });
}

const registroCursos = (req, res) => {
  const { codigo, nombre, creditos, profesor } = req.body;
  const curso = new Cursos(codigo, nombre, creditos, profesor);

  listaCursos.push(curso);
  res.status(200).json({ msg: "El curso se registro correctamente" });
};

const verEstudiante = (req, res) => {
  res.json(listaEstudiantes); // Devolver la lista de estudiantes
};

const verProfesor = (req, res) => {
  res.status(200).json(listaProfesores);
};

const verCursos = (req, res) => {
  res.status(200).json(listaCursos);
};

const login = (req, res) => {
  const { codigo, contraseña, rol } = req.body;

  console.log("codigo:", codigo);
  console.log("contraseña:", contraseña);
  console.log("rol:", rol);

  let usuario;

  if (rol === "estudiante") {
    usuario = listaEstudiantes.find((user) => user.carnet === codigo);
    console.log("Usuario encontrado (estudiante):", usuario);
  } else if (rol == "profesor") {
    usuario = listaProfesores.find((user) => user.codigo === codigo);
    console.log("Usuario encontrado (profesor):", usuario);
  } else {
    usuario = {
      usuario: "admin",
      nombre: "admin",
    };
  }

  if (!usuario) {
    console.log("Usuario no encontrado o contraseña incorrecta");
    return res.json({ msg: "Usuario incorrecto", ok: false });
  } else {
    return res.json({
      msg: "Usuario logeado correctamente",
      usuario: usuario,
      rol: rol,
      ok: true,
    });
  }
};

// Profesores
const cargarProfesores = (req, res) => {
  const jsonData = req.body;

  for (const data of jsonData) {
    const profesor = new Profesor(
      data.codigo,
      data.nombre,
      data.correo,
      data.genero,
      data.contraseña
    );
    listaProfesores.push(profesor);
  }
  res.json({ msg: "Se registraron los profesores" });
};

const eliminarProfesor = (req, res) => {
  const codigo = req.params.codigo;

  const posicionUsuario = listaProfesores.findIndex(
    (user) => user.codigo == codigo
  );

  if (posicionUsuario == -1) {
    return res.json({ msg: "No existe el usuario" });
  } else {
    listaProfesores.splice(posicionUsuario, 1);
    return res.json({ msg: "Se eliminó el usuario" });
  }
};

// Estudiantes
const cargarEstudiantes = (req, res) => {
  const jsonData = req.body;

  for (const data of jsonData) {
    const estudiante = new Estudiante(
      data.carnet,
      data.nombre,
      data.correo,
      data.genero,
      data.contraseña
    );
    listaEstudiantes.push(estudiante);
  }
  res.json({ msg: "Se registraron los estudiantes" });
};

const eliminarEstudiante = (req, res) => {
  const codigo = req.params.codigo;

  const posicionUsuario = listaEstudiantes.findIndex(
    (user) => user.carnet == codigo
  );

  if (posicionUsuario == -1) {
    return res.json({ msg: "No existe el usuario" });
  } else {
    listaEstudiantes.splice(posicionUsuario, 1);
    return res.json({ msg: "Se eliminó el estudiante" });
  }
};

// cursos

const cargarCursos = (req, res) => {
  const jsonData = req.body;

  for (const data of jsonData) {
    const curso = new Cursos(
      data.codigo,
      data.nombre,
      data.creditos,
      data.codigo_profesor
    );
    listaCursos.push(curso);
  }
  res.json({ msg: "se registraron los Cursos" });
};

const eliminarCursos = (req, res) => {
  const codigo = req.params.codigo;

  const posicionUsuario = listaCursos.findIndex(
    (user) => user.codigo == codigo
  );

  if (posicionUsuario == -1) {
    return res.json({ msg: "No existe el curso" });
  } else {
    listaCursos.splice(posicionUsuario, 1);
    return res.json({ msg: "Se eliminó el curso" });
  }
};

// asignacion de cursos
const asignarEstudiantes = (req, res) => {
  const jsonData = req.body; // Recibir el JSON con los carnets
  const codigo_curso = req.params.codigo_curso; // Obtener el código del curso
  const objetoCurso = listaCursos.find(
    (curso) => curso.codigo === codigo_curso
  );

  if (!objetoCurso) {
    return res.status(404).json({ msg: "Curso no encontrado" });
  }

  const estudiantesAsignados = []; // Para guardar los estudiantes encontrados

  jsonData.forEach((data) => {
    const estudiante = listaEstudiantes.find(
      (est) => est.carnet === data.carnet
    );
    if (estudiante) {
      estudiantesAsignados.push(estudiante); // Agregar estudiante encontrado
      objetoCurso.listaEstudiantes.push(estudiante); // Agregar al curso
    }
  });

  return res.json({
    msg: "Se cargaron los estudiantes al curso",
    estudiantes: estudiantesAsignados,
  });
};

const verCursosProfesor = (req, res) => {
  const codigo_profesor = req.params.codigo_profesor; //

  const listaCursosProfesor = listaCursos.filter(
    (curso) => curso.codigo_profesor == codigo_profesor //
  );
  res.json(listaCursosProfesor); // Devuelve los cursos encontrados
};

//estudiantes asignados al curso
const verEstudiantesAsignados = (req, res) => {
  const codigo_curso = req.params.codigo_curso; // Obtener el código del curso de los parámetros
  const objetoCurso = listaCursos.find(
    (curso) => curso.codigo === codigo_curso
  ); // Buscar el curso

  if (!objetoCurso) {
    // Si no se encuentra el curso, devolver un mensaje de error
    return res.status(404).json({ msg: "Curso no encontrado" });
  }

  // Si se encuentra el curso, devolver la lista de estudiantes asignados
  return res.status(200).json(objetoCurso.listaEstudiantes1);
};

//registro actividades
const registroActividades = (req, res) => {
  const { nombre, descripcion, ponderacion, promedio } = req.body;
  const actividad = new Actividades(nombre, descripcion, ponderacion, promedio);

  listaActividades.push(actividad);
  res.status(200).json({ msg: "Se anadio la actividad correctamente" });
};
// ver actividades
const verActividades = (req, res) => {
  res.status(200).json(listaActividades);
};
//cargar Actividades
const cargarActividades = (req, res) => {
  const jsonData = req.body;

  for (const data of jsonData) {
    const actividades = new Actividades(
      data.nombre,
      data.descripcion,
      data.ponderacion,
      data.promedio
    );
    listaCursos.push(actividades);
  }
  res.json({ msg: "se registraron las actividades" });
};

module.exports = {
  registroEstudiante,
  registroProfesor,
  verEstudiante,
  verProfesor,
  login,
  cargarProfesores,
  eliminarProfesor,
  cargarEstudiantes,
  eliminarEstudiante,
  registroCursos,
  verCursos,
  eliminarCursos,
  cargarCursos,
  asignarEstudiantes,
  verCursosProfesor,
  verEstudiantesAsignados,
  registroActividades,
  cargarActividades,
  verActividades,
};
