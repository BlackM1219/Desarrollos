import { useEffect, useState } from "react";
import axios from "axios";
import NavBar from "./NavBar";
import { saveAs } from "file-saver";
import * as XLSX from "xlsx";
import React from "react";

const CargaEstudiantes = () => {
  const [estudiantes, setEstudiantes] = useState([]);

  const exportarEstudiantes = () => {
    // Crea una nueva hoja de trabajo
    const ws = XLSX.utils.json_to_sheet(estudiantes);

    // Crea un libro de trabajo y añade la hoja
    const wb = XLSX.utils.book_new();
    XLSX.utils.book_append_sheet(wb, ws, "Estudiantes");

    // Genera el archivo Excel
    const excelBuffer = XLSX.write(wb, { bookType: "xlsx", type: "array" });

    // Convierte el buffer a un blob y descarga el archivo
    const data = new Blob([excelBuffer], { type: EXCEL_TYPE });
    saveAs(data, "estudiantes.xlsx");
  };

  const EXCEL_TYPE =
    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8";

  // Manejo de archivos JSON para cargar estudiantes
  const handleFileJSONEstudiantes = (event) => {
    const fileReader = new FileReader();
    fileReader.readAsText(event.target.files[0], "UTF-8");
    fileReader.onload = (event) => {
      const parsedData = JSON.parse(event.target.result);
      handleCargarEstudiantes(parsedData);
    };
  };

  // Cargar estudiantes desde archivo JSON
  const handleCargarEstudiantes = (parsedData) => {
    axios
      .post("http://localhost:4000/cargarEstudiantes", parsedData)
      .then((response) => {
        alert(response.data.msg);
        handleViewEstudiantes(); // Actualizamos la vista de estudiantes
      })
      .catch((error) => console.log(error));
  };

  // Obtener la lista de estudiantes
  const handleViewEstudiantes = () => {
    axios.get("http://localhost:4000/verEstudiantes").then((response) => {
      setEstudiantes(response.data); // Actualizamos el estado de estudiantes
    });
  };

  // Eliminar un estudiante
  const handleEliminarEstudiante = (carnet) => {
    axios
      .delete("http://localhost:4000/eliminarEstudiante/" + carnet)
      .then((response) => {
        alert(response.data.msg);
        handleViewEstudiantes(); // Actualizamos la vista tras eliminar
      })
      .catch((error) => console.log(error));
  };
  useEffect(() => {
    handleViewEstudiantes();
  },[]);
  return (
    <>
    <NavBar />
      <div className="container center-align grey lighten-4">
        <h3>Estudiantes</h3>
        <input type="file" onChange={handleFileJSONEstudiantes} />
        <button onClick={exportarEstudiantes}>Exportar</button>
        <table>
          <thead>
            <tr>
              <th>Carnet</th>
              <th>Nombre</th>
              <th>Correo</th>
              <th>Genero</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            {estudiantes.map((item) => (
              <tr key={item.carnet}>
                <td>{item.carnet}</td>
                <td>{item.nombre}</td>
                <td>{item.correo}</td>
                <td>{item.genero}</td>
                <td>
                  <button onClick={() => handleEliminarEstudiante(item.carnet)}>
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
  );
};
export default CargaEstudiantes;
