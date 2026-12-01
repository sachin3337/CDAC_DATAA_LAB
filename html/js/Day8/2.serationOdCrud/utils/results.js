

function createResult(data,error){
    if(data) return {"status":"success", "data":data}
    else return {"status":"Error","data":error}
}

function createSuccessResult(data){
     return { status: 'success', data }
}

function createErrorResult(error){
    return { status: 'success', error }
}

module.exports = {createResult, createSuccessResult, createErrorResult}