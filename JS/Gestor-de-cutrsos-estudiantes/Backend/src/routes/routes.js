const usuarioControllers = require('../controllers/Usuarios.controller');
const express = require('express')


const router = express.Router()

//crea la ruta para que se consuma la funcion
router.post('/registroEstudiante', usuarioControllers.registroEstudiante);
router.post('/registroProfesor', usuarioControllers.registroProfesor);
router.post('/registroCursos', usuarioControllers.registroCursos);
router.post('/registroActividades', usuarioControllers.registroActividades);
router.post('/login', usuarioControllers.login);
//router.post('/cargarActividades', usuarioControllers.cargarActividades);
router.post('/cargarProfesores', usuarioControllers.cargarProfesores);
router.post('/cargarEstudiantes', usuarioControllers.cargarEstudiantes);
router.post('/cargarCursos', usuarioControllers.cargarCursos);
router.post('/asignarEstudiante/:codigo_curso', usuarioControllers.asignarEstudiantes);

router.get('/verEstudiantes', usuarioControllers.verEstudiante);
router.get('/verProfesor', usuarioControllers.verProfesor);
router.get('/verCursos', usuarioControllers.verCursos);
router.get('/verActividades', usuarioControllers.verActividades);
router.get('/verCursosProfesor/:codigo_profesor', usuarioControllers.verCursosProfesor)
router.get('/verEstudiantesAsignados/:codigo_curso', usuarioControllers.verEstudiantesAsignados);

router.delete('/eliminarProfesor/:codigo', usuarioControllers.eliminarProfesor);
router.delete('/eliminarEstudiante/:codigo', usuarioControllers.eliminarEstudiante);
router.delete('/eliminarCurso/:codigo', usuarioControllers.eliminarCursos);
module.exports = router;