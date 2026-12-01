
function successResult(data){
    return({status:"success",data})
}

function errorResult(error){
    return({status:"error",error})
}

module.exports = {successResult,errorResult}