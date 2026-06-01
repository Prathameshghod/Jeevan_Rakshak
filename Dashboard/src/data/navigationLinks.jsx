import React from 'react';
import { AiOutlineShoppingCart, AiFillHeart, AiOutlineCalendar } from 'react-icons/ai';
import { FiShoppingBag, FiBarChart2, FiShield, FiEdit, FiMap, FiFlag } from 'react-icons/fi';
import { BsKanban, BsBoxSeam, BsChatLeft, BsGridFill, BsFillArchiveFill, BsCurrencyDollar } from 'react-icons/bs';
import { IoMdContacts } from 'react-icons/io';
import { RiContactsLine, RiStockLine } from 'react-icons/ri';
import { MdOutlineSupervisorAccount } from 'react-icons/md';
import { HiOutlineRefresh } from 'react-icons/hi';
import { TbApps } from 'react-icons/tb';
import { FaHandHoldingWater, FaVirus, FaClinicMedical } from 'react-icons/fa';
import { MapPin } from 'lucide-react';

export const links = [
  {
    title: 'Dashboard',
    links: [
      { name: 'dashboard', icon: <FiShoppingBag />, role: 'admin' },
      { name: 'user-dashboard', icon: <FiShoppingBag />, role: 'user' },
      { name: 'asha-dashboard', icon: <FaClinicMedical />, role: 'asha-worker' },
      { name: 'Water-Quality', icon: <FaHandHoldingWater />, role: 'admin' },
    ],
  },
  {
    title: 'GIS-MAPPING',
    links: [
      { name: 'gis-tracking', icon: <MapPin />, role: 'admin' },
    ],
  },
  {
    title: 'Health Monitoring',
    links: [
      { name: 'health-data', icon: <FaClinicMedical />, role: 'asha-worker' },
      { name: 'submitted-health-reports', icon: <FiBarChart2 />, role: 'asha-worker' },
      { name: 'portable-device-guide', icon: <BsBoxSeam />, role: 'asha-worker' },
      { name: 'collected-health-data', icon: <FiBarChart2 />, role: 'admin' },
      { name: 'outbreak-risk', icon: <FaVirus />, role: 'admin' },
      { name: 'water-sensors', icon: <BsBoxSeam />, role: 'admin' },
      { name: 'leakage-detection', icon: <HiOutlineRefresh />, role: 'admin' },
    ],
  },
  {
    title: 'Administration',
    links: [
      { name: 'complaint-management', icon: <FiShield />, role: 'admin' },
      { name: 'login', icon: <FiShield /> },
    ],
  },
  {
    title: 'Community',
    links: [
      { name: 'submit-complaint', icon: <FiFlag />, role: 'user' },
      { name: 'my-complaints', icon: <AiOutlineShoppingCart />, role: 'user' },
      { name: 'complaints-awareness', icon: <BsChatLeft />, role: 'user' },
      { name: 'view-complaints', icon: <FiBarChart2 />, role: 'admin' },
      { name: 'complains-data', icon: <FiBarChart2 />, role: 'admin' },
    ],
  },
  {
    title: 'Apps',
    links: [
      { name: 'sensor-allocation', icon: <AiOutlineCalendar />, role: 'admin' },
      { name: 'editor', icon: <FiEdit />, role: 'admin' },
      { name: 'color-picker', icon: <FiMap />, role: 'admin' },
    ],
  },
];
