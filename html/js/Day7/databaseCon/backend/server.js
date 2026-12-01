const express = require('express')
const mysql = require('mysql2/promise')
const cors = require('cors');
const app = express()


app.use(cors()); 
const pool = mysql.createPool(
    {
        database: 'express_database',
        host: 'localhost',
        
        password: 'sachin',
        user: 'kd3-98807-Sachin'

    }
)

app.get('/user',async(req,res)=>{
    const sql = `SELECT * FROM user`
    try{
        const data = await pool.query(sql)
        const result = {"message":'success',"user":data[0]}
        res.send(result)
    }catch(error){
        res.send(error)
    }
})

app.get('/product',async(req,res)=>{
    const sql = `SELECT * FROM products`
    try{
        const data = await pool.query(sql)
        const result = {"message":'success',"product":data[0]}
        res.send(result)
    }catch(error){
        res.send(error)
    }
})
app.listen(4000, 'localhost', () => {
    console.log('App run on Server');
})