const express = require('express')

const routes = express.Router()


// get all food items (no token)
routes.get('/menu',(req,res)=>{
    
})


// token create
routes.post('/add',(req,res)=>{
     res.send(" food added success")
})

// // get all user data
// routes.get('/foodImage',(req,res)=>{
//      res.send("All user data")
// })



module.exports =routes