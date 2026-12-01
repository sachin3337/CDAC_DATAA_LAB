const express = require('express')
const routes = require('./routes/user')
const authUser = require('./utils/uthorization')
const app = express()


app.use(authUser)
app.use(express.json())
app.use('/user', routes)

app.listen(4000, 'localhost', ()=>{
    console.log('App Listen on port 4000')
})

