const express = require('express')
const userRoutes = require('./routes/userRoutes.js')
const productRoutes = require('./routes/productRoutes.js')
const app = express()

// middleware 
// problem is there each time first check user all routes unneceesary
// then all productroutes for every request
// app.use(userRoutes)
// app.use(productRoutes)

//solution 
app.use('/user',userRoutes)
app.use('/product',productRoutes)


// without Creating seperating code look like this folder
// app.get('/user',(req,res)=>{
//     res.send('<h1>User Get Request</h1>')
// })

// app.post('/user',(req,res)=>{
//     res.send('<h1>User Post Request</h1>')
// })


// app.put('/user',(req,res)=>{
//     res.send('<h1>User Put Request</h1>')
// })


// app.delete('/user',(req,res)=>{
//     res.send('<h1>User delete Request</h1>')
// })


// /product routes
// app.get('/product',(req,res)=>{
//     res.send('<h1>Product get Request</h1>')
// })

// app.post('/product',(req,res)=>{
//     res.send('<h1>Product Post Request</h1>')
// })


// app.put('/product',(req,res)=>{
//     res.send('<h1>Product Put Request</h1>')
// })

// app.delete('/product',(req,res)=>{
//     res.send('<h1>Product delete Request</h1>')
// })


app.listen(4000,'localhost',()=>{
    console.log("App Is running");
})