import { TooltipComponent } from '@syncfusion/ej2-react-popups';
import React, { useEffect } from 'react';
import { FiSettings } from 'react-icons/fi';
import { BrowserRouter, Route, Routes } from 'react-router-dom';

import './App.css';
import { Footer, Navbar, Sidebar, ThemeSettings, AlertSystem } from './components';
import ErrorBoundary from './components/ErrorBoundary';
import { ColorPicker, ComplainsData, Dashboard, WaterQuality, Editor, SensorAllocation, HealthDataCollection, OutbreakRisk, WaterQualitySensors, ComplaintsAwareness, ComplaintForm, SubmittedComplaints, Login, MyComplaints, AdminDashboard, SubmittedHealthReports, PortableDeviceGuide, CollectedHealthData, UserDashboard, AshaWorkerDashboard, GisTracking, LeakageDetection } from './pages';

import { useStateContext } from './contexts/ContextProvider';
import { Navigate } from 'react-router-dom';

// Protected Route Component
const ProtectedRoute = ({ children }) => {
  const token = localStorage.getItem('authToken');
  return token ? children : <Navigate to="/login" replace />;
};

// Redirect based on authentication and role
const LandingRedirect = () => {
  const token = localStorage.getItem('authToken');
  const userRole = localStorage.getItem('userRole');
  
  if (!token) {
    return <Navigate to="/login" replace />;
  }
  
  if (userRole === 'admin') {
    return <Navigate to="/dashboard" replace />;
  } else if (userRole === 'asha-worker') {
    return <Navigate to="/asha-dashboard" replace />;
  } else if (userRole === 'user') {
    return <Navigate to="/user-dashboard" replace />;
  }
  
  return <Navigate to="/login" replace />;
};

const AppLayout = () => {
  const { setCurrentColor, setCurrentMode, currentMode, activeMenu, currentColor, themeSettings, setThemeSettings } = useStateContext();

  return (
    <div className="flex min-h-screen w-full overflow-x-hidden dark:bg-main-dark-bg bg-main-bg">
      <div className="fixed right-4 bottom-4 z-[1000]">
        <TooltipComponent
          content="Settings"
          position="Top"
        >
          <button
            type="button"
            aria-label="Open settings"
            onClick={() => setThemeSettings(true)}
            style={{ background: currentColor, borderRadius: '50%' }}
            className="text-3xl text-white p-3 hover:drop-shadow-xl hover:bg-light-gray"
          >
            <FiSettings />
          </button>
        </TooltipComponent>
      </div>
      {activeMenu && (
        <aside className="fixed inset-y-0 left-0 z-30 w-72 shrink-0 border-r border-gray-200 dark:border-gray-700 bg-white dark:bg-secondary-dark-bg shadow-sm">
          <Sidebar />
        </aside>
      )}
      <div
        className={`flex min-h-screen flex-1 flex-col min-w-0 transition-[margin] duration-200 ${
          activeMenu ? 'ml-72' : 'ml-0'
        }`}
      >
        <header className="sticky top-0 z-20 w-full bg-main-bg dark:bg-main-dark-bg border-b border-gray-100 dark:border-gray-800">
          <Navbar />
        </header>
        <main className="flex-1 w-full max-w-full overflow-x-auto">
          {themeSettings && (<ThemeSettings />)}
          <AlertSystem />

          <Routes>
            {/* Landing - Redirect based on auth status */}
            <Route path="/" element={<LandingRedirect />} />
            
            {/* dashboard  */}
            <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
            <Route path="/user-dashboard" element={<ProtectedRoute><UserDashboard /></ProtectedRoute>} />
            <Route path="/asha-dashboard" element={<ProtectedRoute><AshaWorkerDashboard /></ProtectedRoute>} />
            <Route path="/Water-Quality" element={<ProtectedRoute><WaterQuality /></ProtectedRoute>} />
            <Route path="/gis-tracking" element={<ProtectedRoute><GisTracking /></ProtectedRoute>} />

            {/* pages  */}
            <Route path="/leakage-detection" element={<ProtectedRoute><LeakageDetection /></ProtectedRoute>} />
            <Route path="/health-data" element={<ProtectedRoute><HealthDataCollection /></ProtectedRoute>} />
            <Route path="/submitted-health-reports" element={<ProtectedRoute><SubmittedHealthReports /></ProtectedRoute>} />
            <Route path="/portable-device-guide" element={<ProtectedRoute><PortableDeviceGuide /></ProtectedRoute>} />
            <Route path="/collected-health-data" element={<ProtectedRoute><CollectedHealthData /></ProtectedRoute>} />
            <Route path="/outbreak-risk" element={<ProtectedRoute><OutbreakRisk /></ProtectedRoute>} />
            <Route path="/water-sensors" element={<ProtectedRoute><WaterQualitySensors /></ProtectedRoute>} />
            <Route path="/complaints-awareness" element={<ProtectedRoute><ComplaintsAwareness /></ProtectedRoute>} />
            <Route path="/complains-data" element={<ProtectedRoute><ComplainsData /></ProtectedRoute>} />
            <Route path="/submit-complaint" element={<ProtectedRoute><ComplaintForm /></ProtectedRoute>} />
            <Route path="/view-complaints" element={<ProtectedRoute><SubmittedComplaints /></ProtectedRoute>} />
            <Route path="/my-complaints" element={<ProtectedRoute><MyComplaints /></ProtectedRoute>} />
            <Route path="/complaint-management" element={<ProtectedRoute><AdminDashboard /></ProtectedRoute>} />

            {/* apps  */}
            <Route path="/editor" element={<ProtectedRoute><Editor /></ProtectedRoute>} />
            <Route path="/sensor-allocation" element={<ProtectedRoute><SensorAllocation /></ProtectedRoute>} />
            <Route path="/color-picker" element={<ProtectedRoute><ColorPicker /></ProtectedRoute> } />

            {/* charts  */}
            {/* <Route path="/line" element={<Line />} />
              <Route path="/area" element={<Area />} />
              <Route path="/bar" element={<Bar />} />
              <Route path="/pie" element={<Pie />} />
              <Route path="/financial" element={<Financial />} />
              <Route path="/color-mapping" element={<ColorMapping />} />
              <Route path="/pyramid" element={<Pyramid />} />
              <Route path="/stacked" element={<Stacked />} /> */}
          </Routes>
        </main>
        <Footer />
      </div>
    </div>
  );
};

const App = () => {
  const { setCurrentColor, setCurrentMode, currentMode } = useStateContext();

  useEffect(() => {
    const currentThemeColor = localStorage.getItem('colorMode');
    if (currentThemeColor) {
      setCurrentColor(currentThemeColor);
    }

    // Match deployed default: always start in Light mode.
    localStorage.setItem('themeMode', 'Light');
    setCurrentMode('Light');
  }, []);

  return (
    <ErrorBoundary>
      <div className={currentMode === 'Dark' ? 'dark' : ''}>
        <BrowserRouter>
          <Routes>
            {/* Authentication - outside layout */}
            <Route path="/login" element={<Login />} />
            
            {/* All other routes with layout */}
            <Route path="/*" element={<AppLayout />} />
          </Routes>
        </BrowserRouter>
      </div>
    </ErrorBoundary>
  );
};

export default App;
