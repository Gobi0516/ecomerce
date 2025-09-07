import React, {useEffect, useState} from "react";
import { useAuth0 } from "@auth0/auth0-react";
import axios from "axios";
import DOMPurify from "dompurify";

export default function OrderList(){
  const { getAccessTokenSilently } = useAuth0();
  const [orders, setOrders] = useState([]);

  useEffect(()=>{
    (async ()=>{
      const token = await getAccessTokenSilently();
      const res = await axios.get("/api/orders", {
        baseURL: process.env.REACT_APP_API_URL || "https://localhost:8443",
        headers: { Authorization: `Bearer ${token}` }
      });
      setOrders(res.data);
    })();
  },[getAccessTokenSilently]);

  return (
    <div>
      <h3>My Orders</h3>
      <ul>
        {orders.map(o => (
          <li key={o.id}>
            <strong>{o.productName}</strong> — {o.quantity} on {o.purchaseDate} at {o.deliveryTime}
            <div dangerouslySetInnerHTML={{__html: DOMPurify.sanitize(o.message) }} />
          </li>
        ))}
      </ul>
    </div>
  );
}
