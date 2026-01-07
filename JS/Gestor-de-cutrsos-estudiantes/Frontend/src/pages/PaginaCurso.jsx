import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import NavBarProf from "./NavBarProf";
import axios from "axios";

const PaginaCurso = () => {
  const { idcurso } = useParams(); // Mover aquí para asegurarse de que se llame correctamente
  const [jsonData, setJsonData] = useState([]);
  const [actividades, setActividades] = useState([]);

  //manejo de JSON para Actividades
  const handleFileJSONActividades = (event) => {
    const fileReader = new FileReader(); // Cambiar a FileReader con "F" mayúscula
    fileReader.readAsText(event.target.files[0], "UTF-8");
    fileReader.onload = (event) => {
      const parsedData = JSON.parse(event.target.result);
      handleCargarActividades(parsedData); 
    };
  };
  
  // Cargar Actividades
  const handleCargarActividades= (json) => {
    axios
      .post(`http://localhost:4000/cargarActividades/`, json)
      .then((response) => {
        alert(response.data.msg);
        handleViewActividades();
      })
      .catch((error) => console.log(error));
  };

  // Obtener la lista de Actividades
  const handleViewActividades = () => {
    axios
      .get("http://localhost:4000/verActividades/")
      .then((response) => {
        setActividades(response.data); // Actualizamos el estado de estudiantes
      })
      .catch((error) => console.log(error));
  };

  // Manejo de archivos JSON para cargar Estudiantes
  const handleFileJSONEstudiantesAsignados = (event) => {
    const fileReader = new FileReader();
    fileReader.readAsText(event.target.files[0], "UTF-8");
    fileReader.onload = (event) => {
      const parsedData = JSON.parse(event.target.result);
      handleCargarCurso(parsedData); 
    };
  };

  // Cargar estudiantes al curso
  const handleCargarCurso = (json) => {
    axios
      .post(`http://localhost:4000/asignarEstudiante/` + idcurso, json)
      .then((response) => {
        alert(response.data.msg);
        handleViewEstudiantesAsignados();
      })
      .catch((error) => console.log(error));
  };

  // Obtener la lista de estudiantes asignados
  const handleViewEstudiantesAsignados = () => {
    axios
      .get("http://localhost:4000/verEstudiantesAsignados/" + idcurso)
      .then((response) => {
        setJsonData(response.data); // Actualizamos el estado de estudiantes
      })
      .catch((error) => console.log(error));
  };

  useEffect(() => {
    handleViewEstudiantesAsignados(); // Llama la función cuando se monta el componente
  }, [idcurso]); // Dependencia para que se ejecute al cargar el curso

  return (
    <>
      <NavBarProf />
      <div class="row #fafafa grey lighten-5">
        <h1>Curso {idcurso}</h1>
        <div>
          <h3>Listado de alumnos </h3>

          <input type="file" onChange={handleFileJSONEstudiantesAsignados} />

          <table class="highlight">
            <thead>
              <tr>
                <th>Carnet</th>
                <th>Nombre</th>
              </tr>
            </thead>
            <tbody>
              {jsonData.map((item) => (
                <tr key={item.carnet}>
                  <td>{item.carnet}</td>
                  <td>{item.nombre}</td>{" "}
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        <h3>Listado de actividades</h3>
        <div>
          <input type="file" onChange={handleFileJSONActividades} />
          <table class="highlight">
            <thead>
              <tr>
                <th>Nombre</th>
                <th>Descripcion</th>
                <th>Ponderacion</th>
                <th>promedio</th>
              </tr>
            </thead>
            <tbody>
              {actividades.map((item) => (
                <tr key={item.nombre}>
                  <td>{item.nombre}</td>
                  <td>{item.descripcion}</td>
                  <td>{item.ponderacion}</td>
                  <td>{item.promedio}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </>
  );
};

export default PaginaCurso;
