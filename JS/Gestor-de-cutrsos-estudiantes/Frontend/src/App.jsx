import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
//import './App.css'
import 'materialize-css/dist/css/materialize.min.css';
import 'materialize-css/dist/js/materialize.min.js';
import {BrowserRouter, Routes, Route} from 'react-router-dom';
import Login from './pages/Login';
import Admin from './pages/Admin';
import Profesor from './pages/Profesor';
import PaginaCurso from './pages/PaginaCurso';
import CargaEstudiantes from './pages/cargaEstudiantes';
import CargarCursos from './pages/CargarCursos';




function App() {
  

  return (
    <>
      <BrowserRouter>
        <Routes>
          <Route path='/Login' element={<Login/>}/>
          <Route path='/admin' element={<Admin/>}/>
          <Route path='/Profesor' element= {<Profesor/>}/>
          <Route path= '/detalle-curso/:idcurso' element= {<PaginaCurso/>}/>
          <Route path='/carga-estudiante' element={<CargaEstudiantes/>}/>
          <Route path= '/carga-cursos' element={<CargarCursos/>}/>
        </Routes>
      </BrowserRouter>
    </>
  )
}

export default App
