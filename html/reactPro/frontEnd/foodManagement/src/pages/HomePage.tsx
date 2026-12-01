import { useState } from "react"

function home() {
  const [conter, setCounter] = useState(0)

  function updateCounter (){
      setCounter(conter+1)
  }
   return (<>
   <h1 className="font-semibold w-50 h-20 p-10 ">Count Is : {conter}</h1>
    <button onClick={updateCounter} className="p-2, w-100 border rounded" >Click Me TO Increase Count</button>
  </>)
}

export default home