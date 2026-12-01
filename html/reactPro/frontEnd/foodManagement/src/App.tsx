import React from 'react'
import { Routes, Route } from 'react-router'
import SignupPage from './pages/SigninPage'
import SigninPage from './pages/SignupPage'
import HomePage from './pages/HomePage'

function App() {
    return (
        <Routes>
            <Route path="/" element={<HomePage />} />
            <Route path="/signup" element={<SignupPage />} />
            <Route path="/signin" element={<SigninPage />} />
        </Routes>
    )
}

export default App