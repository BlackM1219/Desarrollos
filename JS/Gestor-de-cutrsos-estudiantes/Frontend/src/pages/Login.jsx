import { useState } from "react";
import axios from "axios";

const Login = () => {
  const [usuario, setUsuario] = useState("");
  const [contraseña, setContraseña] = useState("");
  const [rol, setRol] = useState("");

  const handleChangeUsuario = (event) => {
    console.log(event.target.value);
    setUsuario(event.target.value);
  };

  const handleChangeContraseña = (event) => {
    console.log(event.target.value);
    setContraseña(event.target.value);
  };

  const handleChangeRol = (event) => {
    console.log(event.target.value);
    setRol(event.target.value);
  };

  const handlelogin = (event) => {
    event.preventDefault();

    axios
      .post("http://localhost:4000/login", {
        codigo: usuario,
        contraseña: contraseña,
        rol: rol,
      })
      .then((response) => {
        if (response.data.ok) {
          // Guarda la sesión
          localStorage.setItem(
            "usuario",
            JSON.stringify(response.data.usuario)
          );

          if (response.data.rol === "estudiante") {
            alert("Bienvenido Administrador");
            return (window.location.href = "/Estudiante");
          } else if (response.data.rol === "profesor") {
            alert("Bienvenido Profesor");
            return (window.location.href = "/Profesor");
          } else {
            alert("Bienvenido Administrador");
            return (window.location.href = "/Admin");
          }
        } else {
          alert("Error de usuario o contraseña");
        }
      });
  };

  return (
    <>
      <div className="container center-align grey lighten-4">
        <h1 className="center-align">
          <img
            src="/Imagenes/Logo.jpg"
            alt="Logo"
            style={{ width: "100px", height: "90px", verticalAlign: "middle" }}
          />
          Sistema ECYS
        </h1>
        <div className="row">
          <div className="col s12">
            <div className="card-panel hoverable">
              <form onSubmit={handlelogin}>
                <div className="card-content">
                  <div class="input-field col s12">
                    <i class="material-icons prefix"></i>
                    <input
                      id="icon_prefix"
                      type="text"
                      class="validate"
                      onChange={handleChangeUsuario}
                    />
                    <label for="icon_prefix">Usuario</label>
                  </div>
                </div>
                <div className="card-content ">
                  <div class="input-field col s12 ">
                    <i class="material-icons prefix "></i>
                    <input
                      id="icon_prefix"
                      type="password"
                      onChange={handleChangeContraseña}
                    />
                    <label for="icon_prefix">Contraseña</label>
                  </div>
                </div>

                <div className="card-content">
                  <p>
                    <label>
                      <input
                        className="with-gap"
                        name="group3"
                        type="radio"
                        value="estudiante"
                        checked={rol === "estudiante"}
                        onChange={handleChangeRol}
                      />
                      <span>Estudiante</span>
                    </label>
                  </p>
                  <p>
                    <label>
                      <input
                        className="with-gap"
                        name="group3"
                        type="radio"
                        value="profesor"
                        checked={rol === "profesor"}
                        onChange={handleChangeRol}
                      />
                      <span>Profesor</span>
                    </label>
                  </p>
                </div>
                <div className="card-action">
                  <button
                    className="btn waves-effect 1a237e indigo darken-4"
                    type="submit"
                  >
                    Iniciar Sesión
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </>
  );
};

export default Login;
