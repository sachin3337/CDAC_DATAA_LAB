

function myfun(fn){ // higher order function are such function who are taking parameter as another function
    console.log('inside myfun')
    fn()
}

function f1(){
    console.log('inside f1')
}


function f2(){
    console.log('inside f2')
}


function f3(){
    console.log('inside f3')
}

const myfunnc = myfun(f1) // callack function pass argumet as another function