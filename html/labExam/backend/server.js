const express = require('express')
const userRoutes = require('./routes/userRoutes')
const jwt = require('jsonwebtoken')
const config = require('./utils/config')
const cors = require('cors')


const app = express()

app.use(cors())
app.use((req,res,next)=>{
    // next()
    const path = req.path 
    console.log(path)
    if(path=='/user/signin' || path=='/user/signup'){
        next()
    }else{
        const token = req.headers.token;
        if(token){
            try{
                const playload = jwt.verify(token,config.SCRETE)
                req.headers.uid = playload.uid
                next()
            }catch(error){
                res.send('invalid token')
            }
        }else{
            res.send("token not exist...");
        }
    }
})

app.use(express.json())
app.use('/user',userRoutes)




app.listen(4000,'localhost',()=>{
    console.log('Server Run On Port 4000');
});