class Date {
    constructor(day, month, year) {
        this.day = day
        this.month = month
        this.year = year
    }

    display(){
        console.log(`Date : ${this.day}/${this.month}/${this.year}`)
    }
}



class Person {
    constructor(name,age,day,month,year) {
        this.name = name
        this.age = age
        this.dob = new Date(day,month,year)
    }

    display(){
        console.log(this.name)
        console.log(this.age)
        this.dob.display()
    }
}

const p = new Person('sachin', 22, 5,6,2004)
p.display()