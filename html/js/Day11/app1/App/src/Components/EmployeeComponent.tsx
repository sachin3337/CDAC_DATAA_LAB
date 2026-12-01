import type { Employee } from "../type/Employee"


function EmployeeComponent({emp}:{emp:Employee}){
    return (
         <div>
            <h1>Employee Details : </h1>
            <p>Empid : {emp.empid} </p>
            <p>Name : {emp.name}</p>
            <p>Salary : {emp.salary}</p>
            <p>Deptno : {emp.deptno}</p>
            <hr />
        </div>
    )
}

export default EmployeeComponent