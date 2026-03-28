import { AsteroidCalculator } from './components/AsteroidCalculator';
import './App.css';

function App() {
  return (
    <div className="app-root min-vh-100 d-flex flex-column align-items-center py-5 px-3">
      <header className="text-center mb-4">
        <h1 className="app-title mb-2">Asteroid Calculator</h1>
        <p className="app-subtitle text-muted mb-0">An Asteroid City arithmetic detour</p>
      </header>
      <main className="w-100 d-flex justify-content-center">
        <AsteroidCalculator />
      </main>
    </div>
  );
}

export default App;
