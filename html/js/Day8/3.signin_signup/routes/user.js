const express = require('express')
const pool = require('../db/pool')
const result = require('../utils/results')
const cryptojs = require('crypto-js')

const router = express.Router()

router.post('/signin',async(req,res)=>{
    const {uid, password} = req.body
    const hashPassword = cryptojs.SHA256(password)
    const sql = `select * from user where id = ? AND password = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[uid,hashPassword])
        res.send(result.createSuccessResult(data[0]))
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


router.put('/',async(req,res)=>{
    const {id,mobile} = req.body
    
    const sql = `update user SET mobile = ? where id = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[mobile, id])
        res.send(result.createSuccessResult(data[0]))
        
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.delete('/:id',async(req,res)=>{
    const  uid = req.params.id
    const sql = `delete from user where id = ?`

    try{
        const data = await pool.query(sql,[uid])
        console.log(data)
        res.send(result.createSuccessResult(data[0]))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})

module.exports = router