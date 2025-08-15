export default function PatientList({ patients = [] }) {
  return (
    <div style={{ padding: "10px" }}>
      <h3>Patients List</h3>
      {patients.length === 0 ? (
        <p>No patients available.</p>
      ) : (
        <ul>
          {patients.map((patient, index) => (
            <li key={index}>
              {patient.name} - Age {patient.age}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
