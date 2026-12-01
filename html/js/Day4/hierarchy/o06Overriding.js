

function Person(name, age){
    this.name = name;
    this.age =age;
}

Person.prototype.display = function(){
    console.log(`Name : ${this.name}`)
    console.log(`Age : ${this.age}`)
}

function Employee(name,age,empid, sal){
    Person.call(this,name,age)
    this.empid = empid
    this.sal = sal
}

Object.setPrototypeOf(Employee.prototype, Person.prototype)
Employee.prototype.display = function (){
    Object.getPrototypeOf(Employee.prototype).display.call(this)
    console.log(`empId : ${this.empid}`)
    console.log(`Salary : ${this.sal}`)
    // this.displayPerson()
}
const emp = new Employee(
    'sachin',22,1111,25100001
)
emp.display()
console.log(emp)

