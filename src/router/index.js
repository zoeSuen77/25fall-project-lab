import { createRouter, createWebHistory } from 'vue-router'
import request from "../utils/request"; // ✅ 引入 axios 封装


const routes = [
  { path: '/login', component: () => import('../views/Login.vue') },
  {
    path: '/',
    component: () => import('../views/Layout.vue'), // ✅ 父容器
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', component: () => import('../views/Dashboard.vue') },
      //{ path: 'profile', component: () => import('../views/Profile.vue') },


      // ✅ 实验室管理
      { path: 'labs', component: () => import('../views/Lab/LabList.vue') },
      { path: 'labs/create', component: () => import('../views/Lab/LabCreate.vue'), meta: { roles: [2] } },
      { path: 'labs/:id', component: () => import('../views/Lab/LabDetail.vue') },
      { path: 'labs/edit/:id', component: () => import('../views/Lab/LabEdit.vue') , meta: { roles: [2] }},

      // ✅ 设备管理
      { path: 'equipment', component: () => import('../views/Equipment/EquipmentList.vue') },
      { path: 'equipment/:id', component: () => import('../views/Equipment/EquipmentDetail.vue') },
      { path: 'equipment/edit/:id', component: () => import('../views/Equipment/EquipmentEdit.vue') ,meta: { roles: [2] }},
      { path: 'equipment/create', component: () => import('../views/Equipment/EquipmentEdit.vue') ,  meta: { roles: [2] }},  // 同用 Edit 页面

      // ✅ 预约管理（简化版）
      { path: 'reservations', component: () => import('../views/Reservation/ReservationList.vue') },
      { path: 'reservations/:id', component: () => import('../views/Reservation/ReservationDetail.vue') , meta: { roles: [1,2] }},
      { path: 'reservations/create', component: () => import('../views/Reservation/ReservationCreate.vue'),  meta: { roles: [1] } },
      { path: 'reservations/approval', component: () => import('../views/Reservation/ReservationApproval.vue') ,  meta: { roles: [2] }},

      // ✅ 其他模块
      { path: 'announcements/:id', component: () => import('../views/Announcement/AnnouncementDetail.vue')},
      { path: 'announcements', component: () => import('../views/Announcement/AnnouncementList.vue') },
      { path: 'announcements/edit', component: () => import('../views/Announcement/AnnouncementEdit.vue') },
      
      { path: 'users', component: () => import('../views/User/UserList.vue') }
  
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
})


// ✅ 全局路由守卫

router.beforeEach(async (to, from, next) => {
  const token = localStorage.getItem("token");
/** 
  if (!token && to.path !== "/login") {
    // 没有 token，跳到登录页
    return next("/login");
  }*/

  if (token && to.path !== "/login") {
    try {
      // 调用 /api/auth/me 校验 token
      console.log("即将调用 /auth/me");

      const res = await request.get("/auth/me");
        console.log("/auth/me 成功返回:", res);

      // 注意：这里根据你的 ApiResponse 结构，需要取 res.data
     // localStorage.setItem("user", JSON.stringify(res.data.user));
      //localStorage.setItem("role", res.data.role);
      localStorage.setItem("user", JSON.stringify(res.user));
      localStorage.setItem("role", res.role);
      next();
    } catch (e) {
      // token 失效，清空并跳登录
      localStorage.removeItem("token");
      localStorage.removeItem("user");
      localStorage.removeItem("role")
        console.error("/auth/me 校验失败:", e.response ? e.response.data : e);
;
      next("/login");
    }
  } else {
    next();
  }
});



export default router
