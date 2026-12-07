import { FormEvent, useEffect, useState } from "react";
import { Compass, MapPin, CalendarDays, Wallet, Plus, RefreshCw, Trash2, Plane, ArrowUpRight } from "lucide-react";

const API = (import.meta.env.VITE_API_BASE_URL || "http://localhost:8080").replace(/\/$/, "");

type Trip = {
  id?: number;
  destination?: string;
  startDate?: string;
  endDate?: string;
  budget?: number;
  description?: string;
};

export default function App() {
  const [trips, setTrips] = useState<Trip[]>([]);
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState("");
  const [form, setForm] = useState<Trip>({ destination: "", startDate: "", endDate: "", budget: 0, description: "" });

  async function loadTrips() {
    setLoading(true);
    setMessage("");
    try {
      const response = await fetch(`${API}/travel`);
      if (!response.ok) throw new Error(`API returned ${response.status}`);
      const data = await response.json();
      setTrips(Array.isArray(data) ? data : []);
    } catch {
      setMessage("Could not load trips. Check that the Spring Boot API is running and CORS allows this frontend origin.");
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { void loadTrips(); }, []);

  async function addTrip(event: FormEvent) {
    event.preventDefault();
    setMessage("");
    try {
      const response = await fetch(`${API}/travel`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(form)
      });
      if (!response.ok) throw new Error(`API returned ${response.status}`);
      setForm({ destination: "", startDate: "", endDate: "", budget: 0, description: "" });
      setMessage("Trip submitted successfully.");
      await loadTrips();
    } catch {
      setMessage("Could not save trip. The field names may need to be matched with your Java Travel entity.");
    }
  }

  async function deleteTrip(id?: number) {
    if (!id) return;
    try {
      const response = await fetch(`${API}/travel/${id}`, { method: "DELETE" });
      if (!response.ok) throw new Error();
      await loadTrips();
      setMessage("Trip deleted.");
    } catch {
      setMessage("Delete is not enabled by the current backend API.");
    }
  }

  return <div className="app-shell">
    <header className="topbar">
      <a className="brand" href="#"><span className="brand-icon"><Compass size={21}/></span> wanderly<span className="brand-dot">.</span></a>
      <span className="top-note">YOUR NEXT JOURNEY STARTS HERE</span>
      <a className="api-link" href={`${API}/travel`} target="_blank" rel="noreferrer">API status <ArrowUpRight size={15}/></a>
    </header>

    <main>
      <section className="hero">
        <div className="hero-copy">
          <span className="eyebrow"><Plane size={15}/> PLAN · EXPLORE · EXPERIENCE</span>
          <h1>Collect moments,<br/><em>not things.</em></h1>
          <p>Bring your travel ideas together, plan the details, and make room for your next great story.</p>
          <a className="hero-button" href="#planner">Plan a trip <ArrowUpRight size={17}/></a>
        </div>
        <div className="hero-art">
          <div className="sun"></div><div className="mountain mountain-back"></div><div className="mountain mountain-front"></div>
          <div className="art-label"><MapPin size={15}/> Somewhere wonderful</div>
        </div>
      </section>

      <section className="stats">
        <div><span className="stat-number">{trips.length.toString().padStart(2, "0")}</span><span className="stat-label">TRIPS PLANNED</span></div>
        <div><span className="stat-number">∞</span><span className="stat-label">PLACES TO DISCOVER</span></div>
        <div><span className="stat-number">01</span><span className="stat-label">NEXT ADVENTURE</span></div>
      </section>

      <section className="content-grid" id="planner">
        <div className="section-heading">
          <span className="eyebrow dark">MAKE IT HAPPEN</span>
          <h2>Your travel <em>planner</em></h2>
          <p>Start with a destination. The rest is part of the adventure.</p>
        </div>
        <form className="planner-card" onSubmit={addTrip}>
          <div className="card-title"><div><span className="eyebrow dark">NEW ITINERARY</span><h3>Plan your getaway</h3></div><span className="round-icon"><Plus/></span></div>
          <label>Destination<input required placeholder="Where do you want to go?" value={form.destination || ""} onChange={e => setForm({...form, destination:e.target.value})}/></label>
          <div className="form-row">
            <label><span><CalendarDays size={14}/> Start date</span><input type="date" value={form.startDate || ""} onChange={e => setForm({...form, startDate:e.target.value})}/></label>
            <label><span><CalendarDays size={14}/> End date</span><input type="date" value={form.endDate || ""} onChange={e => setForm({...form, endDate:e.target.value})}/></label>
          </div>
          <label><span><Wallet size={14}/> Budget (₹)</span><input type="number" min="0" placeholder="Your estimated budget" value={form.budget || ""} onChange={e => setForm({...form, budget:Number(e.target.value)})}/></label>
          <label>Notes<textarea rows={3} placeholder="What would make this trip special?" value={form.description || ""} onChange={e => setForm({...form, description:e.target.value})}/></label>
          <button className="submit-button" type="submit"><Plus size={17}/> Save trip</button>
          {message && <p className="message">{message}</p>}
        </form>

        <div className="trips-panel">
          <div className="trips-heading"><div><span className="eyebrow dark">YOUR COLLECTION</span><h3>Upcoming journeys</h3></div><button className="refresh" onClick={loadTrips} aria-label="Refresh"><RefreshCw size={17}/></button></div>
          {loading ? <p className="empty">Loading your trips…</p> : trips.length === 0 ? <div className="empty-state"><div className="empty-icon"><MapPin size={25}/></div><h4>Your map is waiting.</h4><p>Your saved trips will appear here once you add your first destination.</p></div> :
            <div className="trip-list">{trips.map((trip, index) => <article className="trip-item" key={trip.id ?? index}><div className="trip-marker"><MapPin size={18}/></div><div className="trip-info"><h4>{trip.destination || `Trip ${index + 1}`}</h4><p>{trip.startDate || "Date not set"} {trip.endDate ? `— ${trip.endDate}` : ""}</p>{trip.description && <small>{trip.description}</small>}</div><div className="trip-actions">{trip.budget ? <b>₹{trip.budget.toLocaleString("en-IN")}</b> : null}{trip.id && <button onClick={() => deleteTrip(trip.id)} aria-label="Delete trip"><Trash2 size={16}/></button>}</div></article>)}</div>}
          <p className="api-hint">Connected to Spring Boot API · {API}</p>
        </div>
      </section>
    </main>
    <footer>WANDERLY <span>·</span> MADE FOR THE JOURNEY</footer>
  </div>;
}