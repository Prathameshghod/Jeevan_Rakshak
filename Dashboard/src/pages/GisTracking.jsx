import React from 'react';
import { Header } from '../components';
import { MapPin, ExternalLink } from 'lucide-react';

const GIS_APP_URL = import.meta.env.VITE_GIS_APP_URL || 'http://localhost:3000';

const GisTracking = () => (
  <div className="mt-20 px-4 md:px-6 pb-8">
    <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 mb-4">
      <Header category="GIS" title="Gis Tracking Map" />
      <a
        href={GIS_APP_URL}
        target="_blank"
        rel="noopener noreferrer"
        className="inline-flex items-center gap-2 px-4 py-2 rounded-lg bg-teal-600 text-white text-sm font-medium hover:bg-teal-700"
      >
        <ExternalLink className="w-4 h-4" />
        Open in new tab
      </a>
    </div>
    <p className="text-gray-600 dark:text-gray-300 mb-4 text-sm flex items-center gap-2">
      <MapPin className="w-4 h-4" />
      Nagpur water network &amp; zone map — requires GIS app on port 3000 (
      <code className="bg-gray-100 dark:bg-gray-800 px-1 rounded">npm start</code> in gisTracking-main)
    </p>
    <div className="rounded-xl overflow-hidden shadow-lg border border-gray-200 dark:border-gray-700 bg-white">
      <iframe
        title="Jeevan-Rakshak GIS Map"
        src={GIS_APP_URL}
        className="w-full border-0"
        style={{ minHeight: 'calc(100vh - 220px)', height: '75vh' }}
        allowFullScreen
      />
    </div>
  </div>
);

export default GisTracking;
