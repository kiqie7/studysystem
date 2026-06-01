<script setup>
import { ref, onMounted } from 'vue';
import request from '@/utils/request';

const stats = ref({ empCount: 0, deptCount: 0, clazzCount: 0, stuCount: 0, violationCount: 0 });

onMounted(async () => {
  const [emps, depts, clazzs, students] = await Promise.all([
    request.get('/emps/list'),
    request.get('/depts'),
    request.get('/clazzs/list'),
    request.get('/students?pageSize=9999')
  ]);
  if (emps.code) stats.value.empCount = emps.data.length;
  if (depts.code) stats.value.deptCount = depts.data.length;
  if (clazzs.code) stats.value.clazzCount = clazzs.data.length;
  if (students.code) {
    const rows = students.data.rows || students.data;
    stats.value.stuCount = students.data.total || (Array.isArray(rows) ? rows.length : 0);
    if (Array.isArray(rows)) stats.value.violationCount = rows.filter(s => s.violationCount > 0).length;
  }
});

const cards = [
  { title: '员工总数', value: () => stats.value.empCount, icon: 'Avatar', color: '#3b82f6', bg: '#eff6ff' },
  { title: '部门总数', value: () => stats.value.deptCount, icon: 'OfficeBuilding', color: '#10b981', bg: '#ecfdf5' },
  { title: '班级总数', value: () => stats.value.clazzCount, icon: 'School', color: '#f59e0b', bg: '#fffbeb' },
  { title: '学员总数', value: () => stats.value.stuCount, icon: 'UserFilled', color: '#8b5cf6', bg: '#f5f3ff' },
  { title: '违纪学员', value: () => stats.value.violationCount, icon: 'WarningFilled', color: '#ef4444', bg: '#fef2f2' },
];
</script>

<template>
  <div class="dashboard">
    <div class="welcome-banner">
      <div>
        <h2>欢迎回来 👋</h2>
        <p>今日系统运行状态良好，以下是当前数据概览</p>
      </div>
    </div>

    <div class="stat-grid">
      <div v-for="card in cards" :key="card.title" class="stat-card">
        <div class="stat-icon" :style="{ background: card.bg, color: card.color }">
          <el-icon size="26"><component :is="card.icon" /></el-icon>
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ card.value() }}</span>
          <span class="stat-label">{{ card.title }}</span>
        </div>
      </div>
    </div>

    <el-row :gutter="20" style="margin-top: 24px">
      <el-col :span="16">
        <el-card>
          <template #header><div class="card-header"><span>快捷入口</span></div></template>
          <el-row :gutter="16">
            <el-col :span="8" v-for="item in [
              { path: '/dept', label: '部门管理', icon: 'OfficeBuilding', color: '#10b981' },
              { path: '/emp', label: '员工管理', icon: 'Avatar', color: '#3b82f6' },
              { path: '/clazz', label: '班级管理', icon: 'School', color: '#f59e0b' },
              { path: '/stu', label: '学员管理', icon: 'UserFilled', color: '#8b5cf6' },
              { path: '/empReport', label: '数据统计', icon: 'DataAnalysis', color: '#06b6d4' },
              { path: '/log', label: '操作日志', icon: 'Document', color: '#64748b' }
            ]" :key="item.path">
              <router-link :to="item.path" class="quick-link">
                <div class="quick-card" :style="{ borderColor: item.color }">
                  <el-icon size="24" :color="item.color"><component :is="item.icon" /></el-icon>
                  <span>{{ item.label }}</span>
                </div>
              </router-link>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card>
          <template #header><div class="card-header"><span>系统信息</span></div></template>
          <div class="sys-info">
            <div class="info-row"><span>系统版本</span><span class="info-val">Tlias v1.0</span></div>
            <div class="info-row"><span>前端框架</span><span class="info-val">Vue 3 + Element Plus</span></div>
            <div class="info-row"><span>后端框架</span><span class="info-val">Spring Boot 3</span></div>
            <div class="info-row"><span>数据库</span><span class="info-val">MySQL 8.0</span></div>
            <div class="info-row"><span>JAVA版本</span><span class="info-val">JDK 17</span></div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.dashboard { max-width: 1400px; }
.welcome-banner {
  background: linear-gradient(135deg, #3b82f6, #06b6d4); color: #fff;
  padding: 28px 32px; border-radius: 16px; margin-bottom: 24px;
}
.welcome-banner h2 { margin: 0 0 6px; font-size: 22px; }
.welcome-banner p { margin: 0; opacity: .85; font-size: 14px; }

.stat-grid { display: grid; grid-template-columns: repeat(5, 1fr); gap: 16px; }
.stat-card {
  background: #fff; border-radius: 14px; padding: 20px; display: flex; align-items: center; gap: 16px;
  box-shadow: 0 1px 3px rgba(0,0,0,.05); transition: all .25s;
}
.stat-card:hover { transform: translateY(-2px); box-shadow: 0 8px 25px rgba(0,0,0,.08); }
.stat-icon { width: 52px; height: 52px; border-radius: 14px; display: flex; align-items: center; justify-content: center; }
.stat-value { font-size: 28px; font-weight: 800; color: #1e293b; display: block; }
.stat-label { font-size: 13px; color: #64748b; margin-top: 2px; display: block; }

.card-header { display: flex; align-items: center; justify-content: space-between; font-weight: 600; color: #1e293b; }

.quick-link { text-decoration: none; }
.quick-card {
  border: 2px solid; border-radius: 12px; padding: 20px; text-align: center;
  display: flex; flex-direction: column; align-items: center; gap: 8px;
  color: #1e293b; font-size: 14px; font-weight: 500; transition: all .2s;
}
.quick-card:hover { background: #f8fafc; transform: scale(1.03); }

.sys-info { font-size: 13px; }
.info-row { display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #f1f5f9; }
.info-val { color: #64748b; }
</style>
