const express = require('express')
const mysql = require('mysql2/promise')
const app = express()

// It parses the data in the req body and converts it into json object
app.use(express.json())
const pool = mysql.createPool({
     database: 'express_database',
        host: 'localhost',
        
        password: 'sachin',
        user: 'kd3-98807-Sachin'
})


app.get('/user',async(req,res)=>{
    const sql = `select * from user` // dql Operation []
    try{
        const data = await pool.query(sql)
        res.send(data[0])
    }catch(error){
        res.send(error)
    }
})


app.post('/user',async(req,res)=>{
    const {name, email,password,mobile} = req.body
    
    const sql = `insert into user(name,email,password,mobile) values (?,?,?,?)` // dql Operation []
    try{
        const data = await pool.query(sql,[name,email,password,mobile])
        res.send(data[0])
    }catch(error){
        res.send(error)
    }
})


app.put('/user',async(req,res)=>{
    const {id,mobile} = req.body
    
    const sql = `update user SET mobile = ? where uid = ?` // dql Operation []
    try{
        const data = await pool.query(sql,[mobile, id])
        res.send(data[0])
        
    }catch(error){
        res.send(error)
    }
})


app.delete('/user/:id',(req,res)=>{
    const  uid = req.params.id
    const sql = `delete from user where uid = ?`
    try{
        const data = pool.query(sql,[uid])
        res.send(data[0])
    }catch(error){
        console.log(error)
    }
})
app.listen(4000, 'localhost', ()=>{
    console.log('App Listen on port 4000')
})