function Person(name, age){
    this.name = name;
    this.age = age
}

const p1 = new Person()
console.log(p1)

const p2 = new Person('anil', 30)
console.log(p2)

const p3 = new Person('mukesh', 32)
p3.mobile = '9876543210'
console.log(p3)