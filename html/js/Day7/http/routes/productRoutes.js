const products = [
    { pid: 1, name: 'pen', price: 20 },
    { pid: 2, name: 'pencil', price: 10 },
    { pid: 3, name: 'book', price: 50 },
    { pid: 4, name: 'crayons', price: 30 }
]
function productRouter(req, res) {
    const method = req.method
    if (method == 'GET') {
        res.setHeader('content-type', 'application/json')
        res.end(JSON.stringify(products))
    }
    else if (method == 'POST') {
        res.end('<h1>Product Added Successfully</h1>')
    }
    else if (method == 'PUT') {
        res.end('<h1>Product Updated Successfully</h1>')
    }
    else if (method == 'DELETE') {
        res.end('<h1>Product Deleted Successfully</h1>')
    }
}

module.exports = productRouter