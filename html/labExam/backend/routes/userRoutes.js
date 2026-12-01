const express = require('express')
const pool = require('../db/pool')
const result = require('../utils/results')
const crypto = require('crypto-js')
const jwt = require('jsonwebtoken')
const config = require('../utils/config')

const routes = express.Router()


routes.post('/signin',async(req,res)=>{
    const {email,password} = req.body
    const sql = `select * from users where email = ? and password = ?`
     const hashpass = crypto.SHA256(password)
     try{
        const data = await pool.query(sql,[email,hashpass])
        const dbuser = data[0][0]
        const playload = {uid : dbuser.uid}
        const token = jwt.sign(playload,config.SCRETE)
        const user = dbuser
        delete user.uid
        delete user.password
        user.token = token
        res.send(result.successResult(user))
    }catch(error){
        res.send(result.errorResult(error))
    }
})

routes.post('/signup',async(req,res)=>{
    const {name,email,password,mobile} = req.body
    const hashpass = crypto.SHA256(password)
    const sql = `insert into users(name,email,password,mobile) values(?,?,?,?)`
    try{
        const data = await pool.query(sql,[name,email,hashpass,mobile])
        res.send(result.successResult(data[0]))
    }catch(error){
        res.send(result.errorResult(error))
    }
})

routes.get('/data',async(req,res)=>{
    const sql = `select * from users`
    try{
        const data = await pool.query(sql)
        res.send(result.successResult(data[0]))
    }catch(error){
        res.send(result.errorResult(error))
    }
})

module.exports = routes