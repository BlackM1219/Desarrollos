import { Link } from "react-router-dom";

const NavBarProf = () => {
  const handleLogout1 = () => {
    localStorage.removeItem("usuario");
    return (window.location.href = "/Login");
  };

  return (
    <>
      <nav>
        <div className="nav-wrapper #607d8b blue-grey">
          <a href="/Profesor" className="brand-logo">
            Profesor
          </a>
          <ul id="nav-mobile" className="right hide-on-med-and-down">
            <li>
              <Link onClick={handleLogout1}>Cerrar Sesión</Link>
            </li>
          </ul>
        </div>
      </nav>
    </>
  );
};

export default NavBarProf;
