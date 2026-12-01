
function sum(a,b){
    console.log(`Addition - ${a+b}`)
}

function sub(a,b){
    console.log(`Sub - ${a-b}`)
}

function mul(a,b){
    console.log(`Multiplication - ${a*b}`)
}

function div(a,b){
    console.log(`Div - ${a/b}`)
}

// let res = sum(10,20)
// console.log(res);

// res = sub(10,20)
// console.log(res);

// res = mul(10,20)
// console.log(res);

// res = div(10,20)
// console.log(res);

function executer(sum,a,b){
    console.log('Executer..')
    sum(a,b);
}

executer(sum,10,20)
executer(mul,10,20)
executer(sub,10,20)
executer(div,10,20)


// we can directly pass function 
executer((x,y) => {
    console.log(`Add => ${x+y}`)
},10,20)