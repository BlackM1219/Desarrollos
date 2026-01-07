import { Link } from "react-router-dom"; 

const NavBar = () => {

const handleLogout = () =>{

  localStorage.removeItem("usuario")
  return window.location.href = "/Login"
}  

  return (
    <>
      <nav>
        <div className="nav-wrapper 283593 indigo darken-3">
          <a href="#" className="brand-logo">
            Administrador
          </a>
          <ul id="nav-mobile" className="right hide-on-med-and-down">
            <li>
              <Link to="/admin">Cargar Profesores</Link>
            </li>
            <li>
              <Link to="/carga-estudiante">Cargar Estudiantes</Link>
            </li>
            <li>
              <Link to="/carga-cursos">Cargar cursos</Link>
            </li>
            <li>
              <Link onClick={handleLogout}>Cerrar Sesión</Link>
            </li>
          </ul>
        </div>
      </nav>
    </>
  );
};

export default NavBar;
