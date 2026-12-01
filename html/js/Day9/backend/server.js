const express = require('express')
const auth = require('./utils/auth')

// importing routes
const userRoutes = require('./routes/user')
const foodRoutes = require('./routes/food')
const orderRoutes = require('./routes/order')

const app = express()




//middleware
app.use(express.json())
app.use(auth)
app.use('/user',userRoutes)
app.use('/order',orderRoutes)
app.use('/food',foodRoutes)

app.listen(4000, 'localhost' , ()=>{
    console.log("Server Running On Port 4000")
})