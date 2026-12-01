

const express = require('express')

const route = express.Router()

route.get('/',(req,res)=>{
    res.send("<h1>User Get Request</h1>")
})

route.post('/',(req,res)=>{
    res.send('<h1>User Post Request</h1>')
})


route.put('/',(req,res)=>{
    res.send('<h1>User Put Request</h1>')
})


route.delete('/',(req,res)=>{
    res.send('<h1>User delete Request</h1>')
})

module.exports = route