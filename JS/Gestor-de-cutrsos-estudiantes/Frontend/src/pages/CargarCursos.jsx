import { useEffect, useState } from "react";
import axios from "axios";
import NavBar from "./NavBar";
import { saveAs } from "file-saver";
import * as XLSX from "xlsx";
import React from "react";

const CargarCursos = () => {
  const [cursos, setCursos] = useState([]);

  const exportarCursos = () => {
    // Crea una nueva hoja de trabajo
    const ws = XLSX.utils.json_to_sheet(cursos);

    // Crea un libro de trabajo y añade la hoja
    const wb = XLSX.utils.book_new();
    XLSX.utils.book_append_sheet(wb, ws, "cursos");

    // Genera el archivo Excel
    const excelBuffer = XLSX.write(wb, { bookType: "xlsx", type: "array" });

    // Convierte el buffer a un blob y descarga el archivo
    const data = new Blob([excelBuffer], { type: EXCEL_TYPE });
    saveAs(data, "cursos.xlsx");
  };

  const EXCEL_TYPE =
    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8";

  // Manejo de archivos JSON para cargar Cursos
  const handleFileJSONCursos = (event) => {
    const fileReader = new FileReader();
    fileReader.readAsText(event.target.files[0], "UTF-8");
    fileReader.onload = (event) => {
      const parsedData = JSON.parse(event.target.result);
      handleCargarCursos(parsedData);
    };
  };

  // Obtener la lista de Cursos
  const handleViewCursos = () => {
    axios.get("http://localhost:4000/verCursos").then((response) => {
      setCursos(response.data); // Actualizamos el estado de estudiantes
    });
  };

  // Cargar cursos desde archivo JSON
  const handleCargarCursos = (parsedData) => {
    axios
      .post("http://localhost:4000/cargarCursos", parsedData)
      .then((response) => {
        alert(response.data.msg);
        handleViewCursos(); // Actualizamos la vista de estudiantes
      })
      .catch((error) => console.log(error));
  };

  const handleEliminarCursos = (codigo) => {
    axios
      .delete("http://localhost:4000/eliminarCurso/" + codigo)
      .then((response) => {
        alert(response.data.msg);
        handleViewCursos(); // Actualizamos la vista tras eliminar
      })
      .catch((error) => console.log(error));
  };
  useEffect(() => {
    handleViewCursos();
    
  }, [])

  return (
    <>
    <NavBar />
    <div className="container center-align grey lighten-4">
        <h3>Cursos</h3>
        <input type="file" onChange={handleFileJSONCursos} />
        <button onClick={exportarCursos}>Exportar</button>
        <table>
          <thead>
            <tr>
              <th>Codigo</th>
              <th>Nombre</th>
              <th>Creditos</th>
              <th>Profesor</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            {cursos.map((item) => (
              <tr key={item.codigo}>
                <td>{item.codigo}</td>
                <td>{item.nombre}</td>
                <td>{item.creditos}</td>
                <td>{item.codigo_profesor}</td>
                <td>
                  <button onClick={() => handleEliminarCursos(item.codigo)}>
                    Eliminar
                  </button>
                  <button>Editar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </>
  )
};
export default CargarCursos;
