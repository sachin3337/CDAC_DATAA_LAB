
function Date(day=0,month=0,year=0){
    this.day=day
    this.month = month
    this.year = year
}

Date.prototype.displayDate = function(){
    console.log(`Date - ${this.day}/${this.month}/${this.year}`)
}

// const dt = new Date(10,10,2004)
// dt.displayDate()

function Person(name='',day=0,month=0,year=0){
    this.name = name
    this.dob = new Date(day,month,year)
}

Person.prototype.displayPerson = function(){
    console.log(`Name : ${this.name}`);
    this.dob.displayDate()
    
}

const p = new Person('Sachin Ghusinge', 5, 6, 2004)
p.displayPerson()