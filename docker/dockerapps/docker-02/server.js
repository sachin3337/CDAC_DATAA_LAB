const os = require('os')
const express = require('express')
const app = express()

app.get("/", (req, resp) => {
    resp.send("Hello from Express!!")
})

app.get("/health", (req, resp) => {
    resp.json({
        "status": "okay",
        "hostname": os.hostname(),
        "machine": os.machine(),
        "platform": os.platform(),
        "memory": os.freemem() + " free out of " + os.totalmem(),
        "node_version": process.version
    })
})

app.get("/products", (req, resp) => {
    resp.json([
        {id: 1, name: 'iPhone17', price: 90000.0},
        {id: 2, name: 'Mac Book Pro', price: 180000.0},
    ])
})

app.listen(4000, (req,resp) => {
    console.log("server ready at port 4000...")
})

