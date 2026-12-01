import type { Person } from "../type/Person"

const PersonComponent = (person: Person) => {
    
  return (
    <div>
        <h1>Person Details</h1>
        <p>Name : {person.name}</p>
        <p>Age : {person.age}</p>
        <hr />
    </div>
  )
}



// const PersonComponent = () => {

//      const person={
//    age:22,
//    name:"sachin"
//   }

    
//   return (
//     <div>
//         <h1>Person Details</h1>
//         <p>Name : {person.name}</p>
//         <p>Age : {person.age}</p>
//         <hr />
//     </div>
//   )
// }


export default PersonComponent