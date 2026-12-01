const express = require('express')
const crypto = require('crypto-js')
const jwt = require('jsonwebtoken')

const pool = require('../db/pool')
const result = require('../utils/results')
const config = require('../utils/config')
const routes = express.Router()


// simple signup (insert hashpassword)
routes.post('/signup',async(req,res)=>{
     const {name,email,password,mobile} = req.body
    const sql = `insert into user(name,email,password,mobile) values(?,?,?,?)`
    const hashPassword = crypto.SHA256(password)
    try{
     const data = await pool.query(sql, [name,email,hashPassword,mobile])
     res.send(result.successResult(data[0]))
    }catch(error){
     res.send(result.errorResult(error))
    }
})


// token create
routes.post('/signin',async(req,res)=>{
     const sql = `select * from user where email = ? and password = ?`
     const email = req.body.email;
     const password = crypto.SHA256(req.body.password)
     try{
          const data = await pool.query(sql,[email,password])
          const dbuser = data[0][0]
          const payload = {uid : dbuser.uid}
          const token = jwt.sign(payload,config.SECRET)
          delete dbuser.uid
          delete dbuser.password
          dbuser.token = token
          
          res.send(result.successResult(dbuser))
     }catch(error){
          res.send(result.errorResult(error))
     }
})

// get all user data
routes.get('/',async(req,res)=>{
     const sql = 'select * from user where uid = ?'
     // console.log(req.headers.uid)
     try{ 
          const data = await pool.query(sql,[req.headers.uid])
          const user = data[0][0]
          delete user.uid
          delete user.password
          res.send(result.successResult(user))
     }catch(error){
          res.send(result.errorResult(error))
     }
})

//update mobile number
routes.put('/',async(req,res)=>{
     const sql = 'UPDATE user SET mobile = ? WHERE uid = ?';
     const uid = req.headers.uid

     try{
          const data = await pool.query(sql,[req.body.mobile,uid])
        
          res.send(result.successResult(data[0]))
     }catch(error){
          res.send(result.errorResult(error))
     }
})

module.exports =routes