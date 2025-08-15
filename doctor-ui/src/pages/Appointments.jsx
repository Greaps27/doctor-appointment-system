import { useState, useEffect } from "react";
import { getAppointments, addAppointment } from "../api";
import { Button, Form, Table, Container } from "react-bootstrap";

export default function Appointments() {
  const [appointments, setAppointments] = useState([]);
  const [form, setForm] = useState({ doctorId: "", patientId: "", date: "", time: "" });

  const fetchData = async () => {
    try {
      const data = await getAppointments();
      setAppointments(data);
    } catch (error) {
      console.error("Error fetching appointments:", error);
      setAppointments([]);
    }
  };

  const handleSubmit = async (e) => {
  e.preventDefault();
  try {
    const appointmentData = {
      doctor: { id: parseInt(form.doctorId) },
      patient: { id: parseInt(form.patientId) },
      appointmentDateTime: `${form.date}T${form.time}:00`, // combine date & time
      status: "BOOKED"
    };

    await addAppointment(appointmentData);
    setForm({ doctorId: "", patientId: "", date: "", time: "" });
    fetchData();
  } catch (error) {
    console.error("Error adding appointment:", error.response?.data || error.message);
  }
};


  useEffect(() => { fetchData(); }, []);

  return (
    <Container className="py-4">
      <h2 style={{ color: "var(--primary)" }}>Appointments</h2>
      <Form onSubmit={handleSubmit} className="mb-3">
        <Form.Control placeholder="Doctor ID" value={form.doctorId} onChange={e => setForm({ ...form, doctorId: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Patient ID" value={form.patientId} onChange={e => setForm({ ...form, patientId: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Date" type="date" value={form.date} onChange={e => setForm({ ...form, date: e.target.value })} className="mb-2" />
        <Form.Control placeholder="Time" type="time" value={form.time} onChange={e => setForm({ ...form, time: e.target.value })} className="mb-2" />
        <Button type="submit" variant="success">Add Appointment</Button>
      </Form>

      <Table bordered hover>
        <thead>
          <tr>
            <th>Doctor ID</th><th>Patient ID</th><th>Date</th><th>Time</th>
          </tr>
        </thead>
        <tbody>
          {appointments.length > 0 ? appointments.map((a, i) => (
            <tr key={i}>
              <td>{a.doctorId}</td>
              <td>{a.patientId}</td>
              <td>{a.date}</td>
              <td>{a.time}</td>
            </tr>
          )) : (
            <tr><td colSpan="4" className="text-center">No appointments found</td></tr>
          )}
        </tbody>
      </Table>
    </Container>
  );
}
