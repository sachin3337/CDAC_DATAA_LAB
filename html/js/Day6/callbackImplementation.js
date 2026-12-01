const emps = [
    { empid: 1, name: "anil", salary: 10000, deptno: 10 },
    { empid: 2, name: "mukesh", salary: 20000, deptno: 20 },
    { empid: 3, name: "ramesh", salary: 30000, deptno: 40 },
]

const depts = [
    { deptno: 10, dname: "Operations", location: 'karad' },
    { deptno: 20, dname: "Sales", location: 'satara' },
    { deptno: 30, dname: "Development", location: 'pune' }
]

// function searchEmployee(id,fn){
//     let emp = null
//     for(let e of emps)
//         if(e.empid == id) 
//             emp = e

//     if(emp) 
//         fn(emp, null)
//     else  fn( null,"Employee not found")
// }

// function serachDepartment(deptno, fn) {
//     let dept = null
//     for (let d of depts)
//         if (d.deptno == deptno)
//             dept = d
//     if (dept)
//         fn(dept, null)
//     else
//         fn( null,"Department not found")
// }


// implementation of promises 

function serachEmployee(id) {
    const promis = new Promise((resolve, reject) => {
        let emp = null
        for (let e of emps)
            if (e.empid == id)
                emp = e

        if (emp)
            resolve(emp, null)
        else reject(null, "Employee not found")
    })

    return promis
}


function serachDepartment(deptno) {
    const promise = new Promise((resolve, reject) => {
        let dept = null
        for (let d of depts)
            if (d.deptno == deptno)
                dept = d
        if (dept)
            resolve(dept)
        else
            reject("Department not found")
    })
    return promise
}