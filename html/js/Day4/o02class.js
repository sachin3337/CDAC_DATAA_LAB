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



class Person extends Date{
    constructor(day,month,year,name,age) {
        super(day,month,year)
        this.name = name
        this.age = age
    }

    display(){
        super.display()
        console.log(this.name)
        console.log(this.age)
    }
}

const p = new Person( 5,6,2004,'sachin', 22)
p.display()