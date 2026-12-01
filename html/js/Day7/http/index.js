const http = require('http')
const userRoutes = require('./routes/userRoutes.js')
const productRoutes = require('./routes/productRoutes.js')
const server = http.createServer((req,res)=>{
    // const method = req.method
    const path = req.url

    if(path=='/user'){
        userRoutes(req,res)
    }else if(path=='/product'){
        productRoutes(req,res)
    }else{
        res.end('<h1>Sorry Your path not valid<h2>')
    }
})


server.listen(4000,'localhost',()=>{
    console.log('server start on port 4000')
})