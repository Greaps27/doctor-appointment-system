// api.js
import axios from "axios";

const API_URL = "http://localhost:8080";

export const getDoctors = async () => {
  const res = await axios.get(`${API_URL}/doctors`);
  // backend returns { content: [...] }
  return Array.isArray(res.data.content) ? res.data.content : [];
};

export const getPatients = async () => {
  const res = await axios.get(`${API_URL}/patients`);
  return Array.isArray(res.data.content) ? res.data.content : [];
};

export const getAppointments = async () => {
  const res = await axios.get(`${API_URL}/appointments`);
  return Array.isArray(res.data.content) ? res.data.content : [];
};

// Also fix your POST functions so they return created objects
export const addDoctor = async (doctor) => {
  return axios.post(`${API_URL}/doctors`, doctor);
};

export const addPatient = async (patient) => {
  return axios.post(`${API_URL}/patients`, patient);
};

export const addAppointment = async (appointment) => {
  return axios.post(`${API_URL}/appointments`, appointment);
};

