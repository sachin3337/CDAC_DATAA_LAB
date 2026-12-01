const express = require('express')

const routes = express.Router()


// add order into table (token req)
routes.post('/',(req,res)=>{
    res.send("order successfully added")
})


// get all order history
routes.get('/',(req,res)=>{
     res.send("all order history")
})

//update order status (latter)
routes.put('/',(req,res)=>{
     res.send("update success")
})

module.exports =routes