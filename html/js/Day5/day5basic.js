

// let arr = [10,20,30]
// console.log(arr)
// console.log(typeof arr)


// for(let i = 0; i<arr.length; i++){
//     console.log(arr[i])
// }

// for(let i of arr){
//     console.log(i)
// }


// const arr = []

// arr[0] = 10
// arr[1]=20
// arr[2]=30

// arr[6] = 10
// console.log(arr)
// // console.log(arr[3])

// arr.splice(1,1)
// console.log(arr)



// const arr = []
// arr.push(10)
// arr.push(20)
// arr.push(30)
// arr.push(40)
// arr.push(50)

// // arr.forEach((i,aay)=>{
// //     // console.log(`value - ${v}`)
// //     console.log(`index - ${i}`)
// //     console.log(aay)

// // })

// const a = arr.map(e=>{e*e})
// console.log(a);

// const att = ['sachin ghusinge', 'ram sham', 'radhe shyam']
// console.log('Map -> '+att.map(e=>e.split(" ")))

// const arr =[
//     function sum(a,b) {
//         console.log(arguments)
//         return a+b;
//     },
//     function mul(a,b) {
//         return a*b;
//     },
//     function sub(a,b) {
//         return a-b;
//     },function sub(a,b) {
//         return a/b;
//     }
// ]

// const op = arr[0]
// console.log(op(10,20))
// console.log(arr[1](20,20))


const pg_courses = ['CPAC', 'CPMC', 'CPBDA', 'CPESD', 'CPITISS']
const modular_courses = ['CPP', 'JAVA', 'Python', 'DSA']
const [, , ...arr] = pg_courses
console.log(arr)

// const sunbeam_courses = [...pg_courses, ...modular_courses]
// console.log(sunbeam_courses)
