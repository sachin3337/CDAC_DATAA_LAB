const mysql=require('mysql2/promise')
// It parses the data in the req body and converts it into json object)
const pool = mysql.createPool({
     database: 'express_database',
        host: 'localhost',
        
        password: 'sachin',
        user: 'kd3-98807-Sachin'
})

module.exports = pool