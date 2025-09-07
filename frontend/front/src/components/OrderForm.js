import React, {useState} from "react";
import { useAuth0 } from "@auth0/auth0-react";
import axios from "axios";

export default function OrderForm(){
  const { getAccessTokenSilently } = useAuth0();
  const [form, setForm] = useState({
    purchaseDate: "", deliveryTime: "10 AM", location: "", productName: "", quantity: 1, message: ""
  });

  const submit = async (e) => {
    e.preventDefault();
    try {
      const token = await getAccessTokenSilently();
      await axios.post("/api/orders", {
        ...form
      }, {
        baseURL: process.env.REACT_APP_API_URL || "https://localhost:8443",
        headers: { Authorization: `Bearer ${token}` }
      });
      alert("Order placed");
    } catch (err) {
      console.error(err);
      alert("Error: " + (err.response?.data || err.message));
    }
  };

  return (
    <form onSubmit={submit}>
      <h3>Place Order</h3>
      <label>Purchase date</label>
      <input type="date" value={form.purchaseDate} onChange={e=>setForm({...form, purchaseDate: e.target.value})} required/>
      <label>Delivery time</label>
      <select value={form.deliveryTime} onChange={e=>setForm({...form, deliveryTime:e.target.value})}>
        <option>10 AM</option><option>11 AM</option><option>12 PM</option>
      </select>
      <label>Location</label>
      <input value={form.location} onChange={e=>setForm({...form, location:e.target.value})} required/>
      <label>Product</label>
      <select value={form.productName} onChange={e=>setForm({...form, productName:e.target.value})}>
        <option value="Product A">Product A</option>
        <option value="Product B">Product B</option>
      </select>
      <label>Quantity</label>
      <input type="number" min="1" value={form.quantity} onChange={e=>setForm({...form, quantity: parseInt(e.target.value)})}/>
      <label>Message</label>
      <textarea value={form.message} onChange={e=>setForm({...form, message:e.target.value})} maxLength={500}/>
      <button type="submit">Place Order</button>
    </form>
  );
}
