import LoginButton from "./components/LoginButton";
import OrderForm from "./components/OrderForm";
import OrderList from "./components/OrderList";
import Profile from "./components/Profile";
import React from "react";
import { useAuth0 } from "@auth0/auth0-react";


function App() {
  const {isAuthenticated}=useAuth0();

  return (
   <div style={{ padding: "20px" }}>
      <h1>Secure E-commerce</h1>
      <LoginButton />
      {isAuthenticated ? (
        <>
          <Profile />
          <OrderForm />
          <OrderList />
        </>
      ) : (
        <p>Please log in to continue.</p>
      )}
    </div>
  );
}

export default App;
