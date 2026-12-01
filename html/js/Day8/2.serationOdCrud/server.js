const express = require('express')
const routes = require('./routes/user')
const app = express()

app.use(express.json())
app.use('/user', routes)
app.listen(4000, 'localhost', ()=>{
    console.log('App Listen on port 4000')
})