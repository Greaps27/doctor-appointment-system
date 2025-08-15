import { useState, useEffect } from "react";
import { getPatients, addPatient } from "../api";
import { Button, Form, Table, Container } from "react-bootstrap";

export default function Patients() {
  const [patients, setPatients] = useState([]);
  const [form, setForm] = useState({ name: "", email: "", phone: "", age: "" });

  const fetchData = async () => {
    try {
      const data = await getPatients();
      setPatients(data);
    } catch (error) {
      console.error("Error fetching patients:", error);
      setPatients([]);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await addPatient(form);
      setForm({ name: "", email: "", phone: "", age: "" });
      fetchData();
    } catch (error) {
      console.error("Error adding patient:", error);
    }
  };

  useEffect(() => { fetchData(); }, []);

  return (
    <Container className="py-4">
      <h2 style={{ color: "var(--primary)" }}>Patients</h2>
      <Form onSubmit={handleSubmit} className="mb-3">
        <Form.Control placeholder="Name" value={form.name} onChange={e => setForm({ ...form, name: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Email" value={form.email} onChange={e => setForm({ ...form, email: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Phone" value={form.phone} onChange={e => setForm({ ...form, phone: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Age" value={form.age} onChange={e => setForm({ ...form, age: e.target.value })} className="mb-2" />
        <Button type="submit" variant="success">Add Patient</Button>
      </Form>

      <Table bordered hover>
        <thead>
          <tr>
            <th>Name</th><th>Email</th><th>Phone</th><th>Age</th>
          </tr>
        </thead>
        <tbody>
          {patients.length > 0 ? patients.map((p, i) => (
            <tr key={i}>
              <td>{p.name}</td>
              <td>{p.email}</td>
              <td>{p.phone}</td>
              <td>{p.age}</td>
            </tr>
          )) : (
            <tr><td colSpan="4" className="text-center">No patients found</td></tr>
          )}
        </tbody>
      </Table>
    </Container>
  );
}
