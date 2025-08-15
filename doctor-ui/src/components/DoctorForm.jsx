import { useState } from "react";

export default function DoctorForm({ onSubmit }) {
  const [form, setForm] = useState({ name: "", specialty: "" });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (onSubmit) onSubmit(form);
    setForm({ name: "", specialty: "" });
  };

  return (
    <form onSubmit={handleSubmit} style={{ padding: "10px" }}>
      <input
        type="text"
        name="name"
        placeholder="Doctor Name"
        value={form.name}
        onChange={handleChange}
        required
      />
      <input
        type="text"
        name="specialty"
        placeholder="Specialty"
        value={form.specialty}
        onChange={handleChange}
        required
      />
      <button type="submit">Add Doctor</button>
    </form>
  );
}
