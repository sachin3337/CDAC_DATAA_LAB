const express = require('express')
const route = express.Router()

route.get('/',(req,res)=>{
    res.send('<h1>Product get Request</h1>')
})



route.post('/',(req,res)=>{
    res.send('<h1>Product post Request</h1>')
})


route.put('/',(req,res)=>{
    res.send('<h1>Product put Request</h1>')
})

route.delete('/',(req,res)=>{
    res.send('<h1>Product delete Request</h1>')
}) 

module.exports = route