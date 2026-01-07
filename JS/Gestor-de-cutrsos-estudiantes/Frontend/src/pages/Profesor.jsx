import { useEffect, useState } from "react";

import axios from "axios";
import NavBarProf from "./NavBarProf";


const Profesor = () => {
  const [cursos, setCursos] = useState([]);
  

  const { codigo, nombre, contraseña } = JSON.parse(
    localStorage.getItem("usuario")
  );

  const handleViewCursosProfesor = () => {
    console.log("Código del profesor:", codigo);
    axios
      .get("http://localhost:4000/verCursosProfesor/" + codigo)
      .then((response) => {
       setCursos(response.data)
      })
      .catch((error) => {
        console.log("Error al obtener cursos:", error);
      });
  };

  const handleDetalleCurso = (idCurso) => {
    
    return window.location.href = "/detalle-curso/" + idCurso
  }

  useEffect(() => {
    handleViewCursosProfesor();
  });

  return (
    <>
      <NavBarProf />
      <h3>Cursos Asignados </h3>
      <table>
        <thead>
          <th>Codigo</th>
          <th>Nombre</th>
          <th>ver</th>
        </thead>
        <tbody>
          {cursos.map((item) => {
            return (
              <>
                <tr>
                  <td>{item.codigo}</td>
                  <td>{item.nombre}</td>
                  <td><button onClick={() => handleDetalleCurso(item.codigo)}>Ver Curso</button></td>
                </tr>
              </>
            );
          })}
        </tbody>
      </table>
    </>
  );
};

export default Profesor;
