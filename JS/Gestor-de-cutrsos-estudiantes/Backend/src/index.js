const express = require('express')
const cors = require('cors')
const routes = require('./routes/routes')

const app = express()

app.use(cors());
app.use(express.json({ limit: '50mb'}))
//para usar imagenes
app.use(express.urlencoded({limit: '25mb', extended: 'true'}))

const PORT = 4000;

const indexRouter = require('./routes/routes')

app.use('/', indexRouter)

app.listen(PORT, () => {
    console.log('El servidor esta corriendo en el puerto ' + PORT)
})