
import EmployeeComponent from "./Components/EmployeeComponent"
import PersonComponent from "./Components/PersonComponent"
import ProductComponent from "./Components/ProductComponent"
import type { Employee } from "./type/Employee"
import type { Person } from "./type/Person"
import type { Product } from "./type/Product"


function App() {

  const person : Person={
   age:22,
   name:"sachin"
  }


  const employee : Employee={
    deptno:1,
    empid:11,
    name:"Shreya",
    salary:25000000
  }


  const  product : Product={
     pid:1,
    name:"pen",
    price:10
  }


  return (
    <>
      <h1>Hello Word</h1>
      <EmployeeComponent  emp = {employee}/>
      <PersonComponent name={'Shreya'} age={16} />
      <ProductComponent pid={1} name={'sachin'} price={10}/>
      
    </>
  )
}

export default App
