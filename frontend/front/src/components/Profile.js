import { useAuth0 } from "@auth0/auth0-react";

export default function Profile() {
  const { user } = useAuth0();
  // user contains name, email, sub (id) etc. (as configured in IdP)
  return (
    <div>
      <h2>Profile</h2>
      <p>Username: {user?.nickname || user?.sub}</p>
      <p>Name: {user?.name}</p>
      <p>Email: {user?.email}</p>
      <p>Country: {user?.country || "-"}</p>
    </div>
  );
}
