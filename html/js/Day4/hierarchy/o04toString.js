

function Person(name){
    this.name = name
}

Person.prototype.display = function(){
    console.log(`Name : ${this.name}`)
}

Person.prototype.toString = function(){
    console.log(`Name : ${this.name}`)
}

const p = new Person('sachoion')
p.display()
console.log(p.toString())
console.log(p)