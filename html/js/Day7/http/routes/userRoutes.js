

const users = [
    { name: 'anil', age: 30, mobile: '9876543210' },
    { name: 'mukesh', age: 32, mobile: '9876543211' },
    { name: 'ramesh', age: 34, mobile: '9876543212' },
    { name: 'suresh', age: 36, mobile: '9876543213' }
]

function userRoutes(req,res){
     const method = req.method

    if(method=='GET'){
        res.setHeader('content-type', 'application/json')
        res.end(JSON.stringify(users))
     }else if(method=='POST'){
        res.end('<h1>product post</h1>')
     }
     else if(method=='PUT'){
        res.end('<h1>Product put</h1>')
     }
     else if(method=='DELETE'){
        res.end('<h1>product delete</h1>')
     }
}

module.exports = userRoutes