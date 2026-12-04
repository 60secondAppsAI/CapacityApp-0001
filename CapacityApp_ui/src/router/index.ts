import { createRouter, createWebHashHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import CapacityPools from '../components/CapacityPools.vue';
import CapacityPoolDetail from '../components/CapacityPoolDetail.vue';
import CapacityAllocations from '../components/CapacityAllocations.vue';
import CapacityAllocationDetail from '../components/CapacityAllocationDetail.vue';
import CapacityForecasts from '../components/CapacityForecasts.vue';
import CapacityForecastDetail from '../components/CapacityForecastDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/capacityPools',
    name: 'CapacityPools',
    component: CapacityPools
  },
  {
    path: '/capacityPool/:id',
    name: 'CapacityPoolDetail',
    component: CapacityPoolDetail,
    props: true
  },
  {
    path: '/capacityAllocations',
    name: 'CapacityAllocations',
    component: CapacityAllocations
  },
  {
    path: '/capacityAllocation/:id',
    name: 'CapacityAllocationDetail',
    component: CapacityAllocationDetail,
    props: true
  },
  {
    path: '/capacityForecasts',
    name: 'CapacityForecasts',
    component: CapacityForecasts
  },
  {
    path: '/capacityForecast/:id',
    name: 'CapacityForecastDetail',
    component: CapacityForecastDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHashHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
