<script setup>
import { ref, onMounted, watch } from 'vue';
import { ElMessageBox, ElMessage } from 'element-plus';
import { useRouter, useRoute } from 'vue-router';

const loginName = ref('');
const router = useRouter();
const route = useRoute();
const isCollapse = ref(false);

const pageTitle = ref('首页');
watch(() => route.path, (path) => {
  const map = { '/index':'首页','/clazz':'班级管理','/stu':'学员管理','/dept':'部门管理','/emp':'员工管理','/empReport':'员工统计','/stuReport':'学员统计','/log':'操作日志' };
  pageTitle.value = map[path] || '';
}, { immediate: true });

onMounted(() => {
  try {
    const u = JSON.parse(localStorage.getItem('loginUser'));
    if (u && u.name) loginName.value = u.name;
  } catch(e) { localStorage.removeItem('loginUser'); }
});

const logout = () => {
  ElMessageBox.confirm('确认退出登录?', '提示', { confirmButtonText: '确认', cancelButtonText: '取消', type: 'warning' })
    .then(() => { ElMessage.success('退出成功'); localStorage.removeItem('loginUser'); router.push('/login'); })
    .catch(() => ElMessage.info('已取消'));
};
</script>

<template>
  <div class="layout-wrapper">
    <el-container class="full-height">
      <!-- ===== 侧边栏 ===== -->
      <el-aside :width="isCollapse ? '72px' : '248px'" class="sidebar">
        <div class="logo-area" :class="{ collapsed: isCollapse }">
          <div class="logo-icon"><el-icon size="22"><School /></el-icon></div>
          <div v-if="!isCollapse" class="logo-text">
            <h1>Tlias 管理系统</h1>
            <span>Smart Education Platform</span>
          </div>
        </div>

        <div class="nav-scroll">
          <el-menu :default-active="route.path" router :collapse="isCollapse" class="side-menu">
            <el-menu-item index="/index">
              <template #title><el-icon><HomeFilled /></el-icon><span>首页看板</span></template>
            </el-menu-item>

            <el-sub-menu index="/manage">
              <template #title><el-icon><Grid /></el-icon><span>班级学员</span></template>
              <el-menu-item index="/clazz">班级管理</el-menu-item>
              <el-menu-item index="/stu">学员管理</el-menu-item>
            </el-sub-menu>

            <el-sub-menu index="/system">
              <template #title><el-icon><Setting /></el-icon><span>系统管理</span></template>
              <el-menu-item index="/dept">部门管理</el-menu-item>
              <el-menu-item index="/emp">员工管理</el-menu-item>
            </el-sub-menu>

            <el-sub-menu index="/report">
              <template #title><el-icon><DataAnalysis /></el-icon><span>数据统计</span></template>
              <el-menu-item index="/empReport">员工统计</el-menu-item>
              <el-menu-item index="/stuReport">学员统计</el-menu-item>
              <el-menu-item index="/log">操作日志</el-menu-item>
            </el-sub-menu>
          </el-menu>
        </div>

        <div class="sidebar-footer" v-if="!isCollapse">
          <div class="user-avatar">{{ loginName.charAt(0) }}</div>
          <div class="user-info">
            <p class="user-name">{{ loginName }}</p>
            <p class="user-role">系统管理员</p>
          </div>
        </div>
      </el-aside>

      <!-- ===== 右侧主体 ===== -->
      <el-container class="main-area">
        <el-header class="topbar">
          <div class="topbar-left">
            <div class="collapse-btn" @click="isCollapse = !isCollapse">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                   stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"
                   :style="{ transform: isCollapse ? 'rotate(180deg)' : 'none', transition: 'transform .3s ease' }">
                <line x1="3" y1="6" x2="21" y2="6"/><line x1="3" y1="12" x2="15" y2="12"/><line x1="3" y1="18" x2="21" y2="18"/>
              </svg>
            </div>
            <h2>{{ pageTitle }}</h2>
          </div>
          <div class="topbar-right">
            <span class="topbar-time">{{ new Date().toLocaleDateString('zh-CN', { year:'numeric', month:'long', day:'numeric', weekday:'long' }) }}</span>
            <el-button circle text @click="logout" class="logout-btn"><el-icon size="18"><SwitchButton /></el-icon></el-button>
          </div>
        </el-header>
        <el-main class="content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<style>
:root {
  --primary: #3b82f6;
  --primary-light: #60a5fa;
  --primary-dark: #2563eb;
  --primary-50: #eff6ff;
  --el-color-primary: #3b82f6;
  --el-border-radius-base: 10px;
}
::-webkit-scrollbar { width: 5px; height: 5px; }
::-webkit-scrollbar-track { background: transparent; }
::-webkit-scrollbar-thumb { background: #d1d5db; border-radius: 4px; }

.el-card {
  border-radius: 14px !important; border: 1px solid #e5e7eb !important;
  box-shadow: 0 1px 2px rgba(0,0,0,.04) !important;
}
.el-table { border-radius: 12px; overflow: hidden; }
.el-table th.el-table__cell { background: #f9fafb !important; color: #6b7280; font-weight: 600; font-size: 13px; }
.el-button--primary { background: linear-gradient(135deg, #3b82f6, #2563eb) !important; border: none !important; }
</style>

<style scoped>
.layout-wrapper, .full-height { height: 100vh; overflow: hidden; }

/* =============================================
   侧边栏 — 亮色主题
   ============================================= */
.sidebar {
  background: #f8fafc;
  display: flex; flex-direction: column; overflow: hidden;
  transition: width .28s cubic-bezier(.4,0,.2,1);
  border-right: 1px solid #e2e8f0;
}

/* ---- Logo ---- */
.logo-area { padding: 24px 20px 20px; display: flex; align-items: center; transition: padding .28s; }
.logo-area.collapsed { padding: 20px 16px; }
.logo-icon {
  width: 38px; height: 38px; min-width: 38px;
  background: linear-gradient(135deg, #3b82f6 0%, #06b6d4 100%);
  border-radius: 10px; display: flex; align-items: center; justify-content: center; color: #fff;
}
.logo-text { margin-left: 12px; }
.logo-text h1 { color: #0f172a; font-size: 15px; font-weight: 700; margin: 0; letter-spacing: .3px; white-space: nowrap; }
.logo-text span { color: #64748b; font-size: 11px; font-weight: 500; white-space: nowrap; }

/* ---- 菜单滚动区 ---- */
.nav-scroll { flex: 1; overflow-y: auto; overflow-x: hidden; padding: 4px 10px; }

/* ---- 完全重置 Element Plus 菜单 ---- */
.side-menu,
.side-menu :deep(ul),
.side-menu :deep(li) {
  background: transparent !important;
  border-right: none !important;
}

/* 通用过渡 */
.side-menu :deep(.el-menu-item),
.side-menu :deep(.el-sub-menu__title) {
  transition: background .15s ease, color .15s ease;
}

/* ===== 一级菜单项 ===== */
.side-menu :deep(> .el-menu-item) {
  color: #475569 !important;
  height: 44px !important; line-height: 44px !important;
  margin: 1px 0 !important; border-radius: 8px !important;
  padding-left: 16px !important; font-size: 14px;
  background: transparent !important;
}
.side-menu :deep(> .el-menu-item:hover) {
  background: #e2e8f0 !important; color: #1e293b !important;
}
/* 一级激活 */
.side-menu :deep(> .el-menu-item.is-active) {
  background: #dbeafe !important; color: #1d4ed8 !important; font-weight: 600;
  box-shadow: inset 3px 0 0 #3b82f6;
}

/* ===== 子菜单标题 ===== */
.side-menu :deep(.el-sub-menu__title) {
  color: #475569 !important;
  height: 44px !important; line-height: 44px !important;
  margin: 1px 0 !important; border-radius: 8px !important;
  padding-left: 16px !important; font-size: 14px;
  background: transparent !important;
}
.side-menu :deep(.el-sub-menu__title:hover) {
  background: #e2e8f0 !important; color: #1e293b !important;
}
.side-menu :deep(.el-sub-menu.is-opened > .el-sub-menu__title) {
  color: #334155 !important; font-weight: 500;
}

/* 箭头 */
.side-menu :deep(.el-sub-menu__icon-arrow) {
  color: #94a3b8 !important; font-size: 13px !important;
  transition: transform .22s ease !important; margin-top: -5px !important;
}

/* ===== 子菜单容器 — 微深于底色以体现层级 ===== */
.side-menu :deep(.el-menu--inline) {
  background: #f1f5f9 !important;
  border-left: 1px solid #cbd5e1 !important;
  margin: 3px 0 3px 28px !important;
  padding: 4px 0 !important;
  border-radius: 8px !important;
}

/* 子菜单项 */
.side-menu :deep(.el-menu--inline .el-menu-item) {
  color: #475569 !important;
  height: 38px !important; line-height: 38px !important;
  margin: 1px 8px !important; padding-left: 16px !important;
  border-radius: 6px !important; font-size: 13px;
  background: transparent !important;
}
.side-menu :deep(.el-menu--inline .el-menu-item:hover) {
  background: #e2e8f0 !important; color: #1e293b !important;
}
/* 子菜单激活 */
.side-menu :deep(.el-menu--inline .el-menu-item.is-active) {
  background: #dbeafe !important; color: #1d4ed8 !important; font-weight: 600;
  box-shadow: inset 3px 0 0 #3b82f6;
}

/* ===== 折叠弹出菜单 ===== */
.side-menu :deep(.el-menu--vertical) {
  background: #fff !important;
  border: 1px solid #e2e8f0 !important; border-radius: 10px !important;
  padding: 6px 0 !important; box-shadow: 0 10px 30px rgba(0,0,0,.08) !important;
}
.side-menu :deep(.el-menu--vertical .el-menu-item) {
  color: #475569 !important; background: transparent !important;
}
.side-menu :deep(.el-menu--vertical .el-menu-item:hover) {
  background: #f1f5f9 !important; color: #1e293b !important;
}

/* ---- 底部用户 ---- */
.sidebar-footer {
  padding: 14px 20px; border-top: 1px solid #e2e8f0;
  display: flex; align-items: center; gap: 10px;
}
.user-avatar {
  width: 34px; height: 34px; min-width: 34px; border-radius: 8px;
  background: linear-gradient(135deg, #06b6d4, #3b82f6);
  color: #fff; display: flex; align-items: center; justify-content: center;
  font-weight: 700; font-size: 13px;
}
.user-info p { margin: 0; }
.user-name { color: #0f172a; font-size: 13px; font-weight: 600; }
.user-role { color: #64748b; font-size: 11px; }

/* =============================================
   顶栏
   ============================================= */
.main-area { background: #f1f5f9; }
.topbar {
  background: #fff; height: 60px; border-bottom: 1px solid #e2e8f0;
  display: flex; align-items: center; justify-content: space-between; padding: 0 24px;
}
.topbar-left { display: flex; align-items: center; gap: 14px; }
.topbar-left h2 { font-size: 17px; font-weight: 700; color: #0f172a; margin: 0; }

.collapse-btn {
  width: 34px; height: 34px; border-radius: 8px;
  display: flex; align-items: center; justify-content: center;
  cursor: pointer; color: #64748b; transition: all .2s;
}
.collapse-btn:hover { background: #f1f5f9; color: #0f172a; }

.topbar-right { display: flex; align-items: center; gap: 16px; }
.topbar-time { color: #94a3b8; font-size: 13px; }
.logout-btn { color: #94a3b8 !important; transition: color .2s; }
.logout-btn:hover { color: #ef4444 !important; background: #fef2f2 !important; }

/* 内容区 */
.content { padding: 24px; overflow-y: auto; }
</style>
