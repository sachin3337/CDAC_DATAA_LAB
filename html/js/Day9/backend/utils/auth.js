
const result = require('./results')
const jwt = require('jsonwebtoken')
const config = require('./config')


function auth(req,res,next){
    const path = req.path
    if(path=='/user/signin' || path=='/user/signup' ||path == '/food/menu') {
        next()
    }
    else{
        const token = req.headers.token
        if(token){
            try{
                const payload = jwt.verify(token,config.SECRET)
                req.headers.uid = payload.uid
                next()
            }catch(error){
                res.send(result.errorResult("token missmatch"))
            }
        }else {
            res.send(result.createResult("token missing"))
        }
    }
}

module.exports = auth