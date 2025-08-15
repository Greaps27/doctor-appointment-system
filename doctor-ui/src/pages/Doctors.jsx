import { useState, useEffect } from "react";
import { getDoctors, addDoctor } from "../api";
import { Button, Form, Table, Container } from "react-bootstrap";

export default function Doctors() {
  const [doctors, setDoctors] = useState([]);
  const [form, setForm] = useState({ name: "", email: "", phone: "", specialty: "" });

  const fetchData = async () => {
    try {
      const data = await getDoctors();
      setDoctors(data);
    } catch (error) {
      console.error("Error fetching doctors:", error);
      setDoctors([]);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await addDoctor(form);
      setForm({ name: "", email: "", phone: "", specialty: "" });
      fetchData();
    } catch (error) {
      console.error("Error adding doctor:", error);
    }
  };

  useEffect(() => { fetchData(); }, []);

  return (
    <Container className="py-4">
      <h2 style={{ color: "var(--primary)" }}>Doctors</h2>
      <Form onSubmit={handleSubmit} className="mb-3">
        <Form.Control placeholder="Name" value={form.name} onChange={e => setForm({ ...form, name: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Email" value={form.email} onChange={e => setForm({ ...form, email: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Phone" value={form.phone} onChange={e => setForm({ ...form, phone: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Specialty" value={form.specialty} onChange={e => setForm({ ...form, specialty: e.target.value })} className="mb-2" />
        <Button type="submit" variant="success">Add Doctor</Button>
      </Form>

      <Table bordered hover>
        <thead>
          <tr>
            <th>Name</th><th>Email</th><th>Phone</th><th>Specialty</th>
          </tr>
        </thead>
        <tbody>
          {doctors.length > 0 ? doctors.map((d, i) => (
            <tr key={i}>
              <td>{d.name}</td>
              <td>{d.email}</td>
              <td>{d.phone}</td>
              <td>{d.specialty}</td>
            </tr>
          )) : (
            <tr><td colSpan="4" className="text-center">No doctors found</td></tr>
          )}
        </tbody>
      </Table>
    </Container>
  );
}
