
export default function Footer() {
  return (
    <footer style={{ padding: "20px", background: "#fff", textAlign: "center", borderTop: "1px solid #ddd" }}>
      <p>© {new Date().getFullYear()} Doctor Appointment System</p>
    </footer>
  );
}
