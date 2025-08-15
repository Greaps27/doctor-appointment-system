import { useState } from "react";

export default function PatientForm({ onSubmit }) {
  const [form, setForm] = useState({ name: "", age: "" });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (onSubmit) onSubmit(form);
    setForm({ name: "", age: "" });
  };

  return (
    <form onSubmit={handleSubmit} style={{ padding: "10px" }}>
      <input
        type="text"
        name="name"
        placeholder="Patient Name"
        value={form.name}
        onChange={handleChange}
        required
      />
      <input
        type="number"
        name="age"
        placeholder="Age"
        value={form.age}
        onChange={handleChange}
        required
      />
      <button type="submit">Add Patient</button>
    </form>
  );
}
