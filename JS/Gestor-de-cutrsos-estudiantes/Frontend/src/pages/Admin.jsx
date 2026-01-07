import { useEffect, useState } from "react";
import axios from "axios";
import NavBar from "./NavBar";
import { saveAs } from "file-saver";
import * as XLSX from "xlsx";

const Admin = () => {
  // Estados separados para profesores y estudiantes
  const [profesores, setProfesores] = useState([]);
  

  // Manejo de archivos JSON para cargar profesores
  const handleFileJSONProfesores = (event) => {
    const fileReader = new FileReader();
    fileReader.readAsText(event.target.files[0], "UTF-8");
    fileReader.onload = (event) => {
      const parsedData = JSON.parse(event.target.result);
      handleCargarProfesores(parsedData);
    };
  };

  // Lógica de edición
  const handleEditarProfesor = (profesor) => {
    setProfesorEditado(profesor);
    setEditando(true);
  };

  const handleGuardarCambios = () => {
    axios
      .put("http://localhost:4000/editarProfesor", profesorEditado)
      .then((response) => {
        alert(response.data.msg);
        handleViewProfesores();
        setEditando(false);
        setProfesorEditado(null);
      })
      .catch((error) => console.log(error));
  };

  const exportarProfesores = () => {
    // Crea una nueva hoja de trabajo
    const ws = XLSX.utils.json_to_sheet(profesores);

    // Crea un libro de trabajo y añade la hoja
    const wb = XLSX.utils.book_new();
    XLSX.utils.book_append_sheet(wb, ws, "Profesores");

    // Genera el archivo Excel
    const excelBuffer = XLSX.write(wb, { bookType: "xlsx", type: "array" });

    // Convierte el buffer a un blob y descarga el archivo
    const data = new Blob([excelBuffer], { type: EXCEL_TYPE });
    saveAs(data, "profesores.xlsx");
  };

  const EXCEL_TYPE =
    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8";

 

  

  // Cargar profesores desde archivo JSON
  const handleCargarProfesores = (parsedData) => {
    axios
      .post("http://localhost:4000/cargarProfesores", parsedData)
      .then((response) => {
        alert(response.data.msg);
        handleViewProfesores(); // Actualizamos la vista de profesores
      })
      .catch((error) => console.log(error));
  };

  

  // Obtener la lista de profesores
  const handleViewProfesores = () => {
    axios.get("http://localhost:4000/verProfesor").then((response) => {
      setProfesores(response.data); // Actualizamos el estado de profesores
    });
  };

  

  

  // Eliminar un profesor
  const handleEliminarProfesor = (codigo) => {
    axios
      .delete("http://localhost:4000/eliminarProfesor/" + codigo)
      .then((response) => {
        alert(response.data.msg);
        handleViewProfesores(); // Actualizamos la vista tras eliminar
      })
      .catch((error) => console.log(error));
  };

  

  

  // Se actualizan las vistas cuando se carga el componente
  useEffect(() => {
    handleViewProfesores();
    
  }, []);

  return (
    <>
      <NavBar /> {/* Incluimos el NavBar aquí */}
      <div className="container center-align grey lighten-4">
        <h3>Profesores</h3>
        <input type="file" onChange={handleFileJSONProfesores} />
        <button onClick={exportarProfesores}>Exportar</button>

        <table>
          <thead>
            <tr>
              <th>Código</th>
              <th>Nombre</th>
              <th>Correo</th>
              <th>Genero</th>
              <th>Acciones</th>
            </tr>
          </thead>
          <tbody>
            {profesores.map((item) => (
              <tr key={item.codigo}>
                <td>{item.codigo}</td>
                <td>{item.nombre}</td>
                <td>{item.correo}</td>
                <td>{item.genero}</td>
                <td>
                  <button onClick={() => handleEliminarProfesor(item.codigo)}>
                    Eliminar
                  </button>
                  <button>Editar</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
      {/* Estudiantes */}
      
      {/* Cursos*/}
      
    </>
  );
};

export default Admin;
