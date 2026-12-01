const express = require('express')
const routes = require('./routes/user')
const app = express()

app.use((req,res,next)=>{
    // if(req.path == '/user/signin' || req.path=='/user/signup'){
        next()
    // }else res.send("<h1>Invalid path</h1>")
})

app.use(express.json())
app.use('/user', routes)
app.listen(4000, 'localhost', ()=>{
    console.log('App Listen on port 4000')
})