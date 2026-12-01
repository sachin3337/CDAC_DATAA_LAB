

function outer(){
    console.log('outer function')
    let val = 0
    return function inner(){
        val++;
        console.log(val)
    }
}

const in_fun=outer()
in_fun()
in_fun()
in_fun()
in_fun()
in_fun()
