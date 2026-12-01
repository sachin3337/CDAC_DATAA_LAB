import React from 'react'
import { useNavigate } from 'react-router'
function signup() {
    const navigate = useNavigate()

    function handleSigninClick( ){
        if(true)
        navigate('/signin')
    }

    return (
        <div>
            <h1 className='title'>Signin Page</h1>
            <button className='btn btn-success' onClick={handleSigninClick}>signin</button>
        </div>
    )
}

export default signup