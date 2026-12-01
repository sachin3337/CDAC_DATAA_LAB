const express = require('express')
const pool = require('../db/pool')
const result = require('../utils/results')
const Skey = require('../utils/config')
const jwt = require('jsonwebtoken')
const cryptojs = require('crypto-js')

const router = express.Router()

router.post('/signin',async(req,res)=>{
    const {uid, password} = req.body
    const hashPassword = cryptojs.SHA256(password)
    const sql = `select * from user where id = ? AND password = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[uid,hashPassword])
        const dbuser = data[0][0]
        const playload = {"id":dbuser.id}
        const token = jwt.sign(playload,Skey.SECRETE)

        console.log(token)
        const user = {...dbuser}
        delete user.id
        delete user.password

        user.token = token


        res.send(result.createSuccessResult(user))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.post('/signup',async(req,res)=>{
    const {name, email,password,mobile} = req.body
    const hashPassword = cryptojs.SHA256(password)
    
    const sql = `insert into user(name,email,password,mobile) values (?,?,?,?)` // dql Operation []
    try{
        const data = await pool.query(sql,[name,email,hashPassword,mobile])
        res.send(result.createSuccessResult(data[0]))

    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.put('/profile',async(req,res)=>{
    const token = req.headers.token
    console.log(token)
    const playload = jwt.verify(token,Skey.SECRETE)
    const id = playload.id
    const sql = `SELECT * FROM user where id = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[id])
        const user = data[0][0]
        delete user.id
        delete user.password 
        res.send(result.createSuccessResult(user))
        
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.delete('/',async(req,res)=>{
    const token = req.headers.token
    const playload = jwt.verify(token, Skey.SECRETE)
    const id = playload.id
    const sql = `delete from user where id = ?`

    try{
        const data = await pool.query(sql,[id])
        res.send(result.createSuccessResult(data[0]))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})

module.exports = router