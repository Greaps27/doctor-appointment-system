export default function DoctorList({ doctors = [] }) {
  return (
    <div style={{ padding: "10px" }}>
      <h3>Doctors List</h3>
      {doctors.length === 0 ? (
        <p>No doctors available.</p>
      ) : (
        <ul>
          {doctors.map((doc, index) => (
            <li key={index}>
              {doc.name} - {doc.specialty}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
