

function createResult(data, error){
    if(data){
        return successResult(data)
    }else
        return errorResult(error)
}

function successResult(data){
    return {statuss:"success", data}
}
function errorResult(error){
    return {status : "error", error}
}

module.exports = {createResult, successResult, errorResult}