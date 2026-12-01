const express = require('express')
const pool = require('../db/pool')
const result = require('../utils/results')
const router = express.Router()

router.get('/',async(req,res)=>{
    const sql = `select * from user` // dql Operation []
    try{
        const data = await pool.query(sql)
        res.send(result.createSuccessResult(data[0]))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.post('/',async(req,res)=>{
    const {name, email,password,mobile} = req.body
    
    const sql = `insert into user(name,email,password,mobile) values (?,?,?,?)` // dql Operation []
    try{
        const data = await pool.query(sql,[name,email,password,mobile])
        res.send(result.createSuccessResult(data[0]))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.put('/',async(req,res)=>{
    const {id,mobile} = req.body
    
    const sql = `update user SET mobile = ? where uid = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[mobile, id])
        res.send(result.createSuccessResult(data[0]))
        
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})


router.delete('/:id',(req,res)=>{
    const  uid = req.params.id
    const sql = `delete from user where uid = ?`
    try{
        const data = pool.query(sql,[uid])
        res.send(result.createSuccessResult(data[0]))
    }catch(error){
        res.send(result.createErrorResult(error))
    }
})

module.exports = router