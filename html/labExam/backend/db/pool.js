const mysql = require('mysql2/promise')

const pool = mysql.createPool({
    user:'kd3-98807-Sachin',
    host:'localhost',
    password:'sachin',
    database:'express'
})

module.exports = pool