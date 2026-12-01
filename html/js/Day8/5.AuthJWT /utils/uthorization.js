const jwt = require('jsonwebtoken')
const result = require('./results')
const config = require('./config')

function authUser(req, res, next) {
    const path = req.path
    // console.log("hello")
    if (path == '/user/signin' || path == '/user/signup')
        next()
    else {
        // If the routes are other then signin and signup, get the token from header
        const token = req.headers.token
        // check if token is present in header.
        if (token) {
            // if token is present but its a fake token then verify throws an error
            try {
                const payload = jwt.verify(token, config.SECRETE)
                req.headers.uid = payload.uid
                next()
            } catch (error) {
                res.send(result.createErrorResult('Invalid Token'))
            }
        } else
            res.send(result.createErrorResult('Token is Missing'))
    }
}

module.exports = authUser