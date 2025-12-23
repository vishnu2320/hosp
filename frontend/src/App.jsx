import { useState, useEffect } from 'react';
import './App.css';
import PatientRegistration from './components/PatientRegistration';
import api from './api/axios';

function App() {
    const [hospitalId, setHospitalId] = useState(localStorage.getItem('hospital_id') || '');
    const [patients, setPatients] = useState([]);

    useEffect(() => {
        if (hospitalId) {
            localStorage.setItem('hospital_id', hospitalId);
            loadPatients();
        } else {
            localStorage.removeItem('hospital_id');
            setPatients([]);
        }
    }, [hospitalId]);

    const loadPatients = async () => {
        try {
            const response = await api.get('/patients');
            setPatients(response.data);
        } catch (error) {
            console.error("Failed to load patients", error);
        }
    };

    if (!hospitalId) {
        return (
            <div className="min-h-screen bg-gray-100 flex flex-col items-center justify-center">
                <h1 className="text-3xl font-bold mb-8">Select Hospital</h1>
                <div className="space-x-4">
                    <button onClick={() => setHospitalId('hospital_a')} className="px-6 py-3 bg-indigo-600 text-white rounded-lg shadow hover:bg-indigo-700">
                        Login to Hospital A (Bangalore)
                    </button>
                    <button onClick={() => setHospitalId('hospital_b')} className="px-6 py-3 bg-emerald-600 text-white rounded-lg shadow hover:bg-emerald-700">
                        Login to Hospital B (Hyderabad)
                    </button>
                </div>
            </div>
        );
    }

    return (
        <div className="min-h-screen bg-gray-50 p-8">
            <header className="flex justify-between items-center mb-8">
                <h1 className="text-2xl font-bold text-gray-800">
                    HMS Dashboard - <span className="text-blue-600">{hospitalId === 'hospital_a' ? 'Hospital A' : 'Hospital B'}</span>
                </h1>
                <button onClick={() => setHospitalId('')} className="text-red-500 hover:underline">Logout</button>
            </header>

            <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
                <PatientRegistration />

                <div className="bg-white p-6 rounded shadow-md">
                    <h2 className="text-xl font-bold mb-4">Registered Patients (Found in DB)</h2>
                    {patients.length === 0 ? (
                        <p className="text-gray-500">No patients found for this hospital.</p>
                    ) : (
                        <ul className="space-y-2">
                            {patients.map(p => (
                                <li key={p.id} className="border-b pb-2 flex justify-between">
                                    <span>{p.fullName} ({p.age} / {p.gender})</span>
                                    <span className="text-sm text-gray-400">{p.registrationDate}</span>
                                </li>
                            ))}
                        </ul>
                    )}
                    <button onClick={loadPatients} className="mt-4 text-sm text-blue-500 underline">Refresh List</button>
                </div>
            </div>
        </div>
    );
}

export default App;
