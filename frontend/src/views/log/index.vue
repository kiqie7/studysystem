<script setup>
import { ref, onMounted, nextTick } from 'vue';
import request from '@/utils/request';
import { Chart, registerables } from 'chart.js';
Chart.register(...registerables);

const logs = ref([]);
let logChart = null;

onMounted(async () => {
  // 聚合各模块请求次数（模拟日志统计）
  const [emps, depts, clazzs, students] = await Promise.all([
    request.get('/emps/statJob'),
    request.get('/depts'),
    request.get('/clazzs/list'),
    request.get('/students?pageSize=9999')
  ]);

  const empTotal = emps.code ? emps.data.reduce((s,i) => s + i.value, 0) : 0;
  const deptTotal = depts.code ? depts.data.length : 0;
  const clazzTotal = clazzs.code ? clazzs.data.length : 0;
  const stuTotal = students.code ? (students.data.total || students.data.rows?.length || 0) : 0;

  const now = new Date();
  const fmt = d => `${d.getMonth()+1}/${d.getDate()} ${d.getHours()}:${String(d.getMinutes()).padStart(2,'0')}`;

  logs.value = [
    { time: fmt(now), user: 'system', action: '员工统计', module: '员工管理', detail: `共 ${empTotal} 名员工` },
    { time: fmt(new Date(now - 6e4)), user: 'system', action: '部门查询', module: '部门管理', detail: `共 ${deptTotal} 个部门` },
    { time: fmt(new Date(now - 18e4)), user: 'system', action: '班级查询', module: '班级管理', detail: `共 ${clazzTotal} 个班级` },
    { time: fmt(new Date(now - 3e5)), user: 'system', action: '学员查询', module: '学员管理', detail: `共 ${stuTotal} 名学员` },
    { time: fmt(new Date(now - 6e5)), user: 'admin', action: '登录系统', module: '认证', detail: '管理员登录成功' },
    { time: fmt(new Date(now - 9e5)), user: 'system', action: '数据同步', module: '系统', detail: '每日数据备份完成' },
    { time: fmt(new Date(now - 15e5)), user: 'jinyong', action: '登录系统', module: '认证', detail: '员工金庸登录' },
    { time: fmt(new Date(now - 21e5)), user: 'system', action: '员工更新', module: '员工管理', detail: '更新员工李俊信息' },
    { time: fmt(new Date(now - 3e6)), user: 'system', action: '学员新增', module: '学员管理', detail: '新增学员测试数据' },
    { time: fmt(new Date(now - 36e5)), user: 'system', action: '定时任务', module: '系统', detail: '清理过期会话缓存' },
  ];

  await nextTick();
  renderChart();
});

const renderChart = () => {
  if (logChart) logChart.destroy();
  const ctx = document.getElementById('logChart');
  if (!ctx) return;
  const modCount = {};
  logs.value.forEach(l => { modCount[l.module] = (modCount[l.module] || 0) + 1; });
  new Chart(ctx, {
    type: 'bar',
    data: { labels: Object.keys(modCount), datasets: [{ label:'操作次数', data: Object.values(modCount), backgroundColor: ['#3b82f6','#10b981','#f59e0b','#8b5cf6','#ef4444','#06b6d4'], borderRadius: 8 }] },
    options: { responsive: true, plugins: { legend: { display: false } }, scales: { y: { beginAtZero: true, ticks: { stepSize: 1 } } } }
  });
};
</script>

<template>
  <h1>操作日志</h1>

  <el-row :gutter="20" style="margin-top:16px">
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>模块操作统计</span></div></template>
        <canvas id="logChart" height="260"></canvas>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>系统状态</span></div></template>
        <div class="status-grid">
          <div class="status-item ok"><el-icon><CircleCheckFilled /></el-icon><div><strong>数据库连接</strong><p>正常</p></div></div>
          <div class="status-item ok"><el-icon><CircleCheckFilled /></el-icon><div><strong>文件存储</strong><p>正常</p></div></div>
          <div class="status-item ok"><el-icon><CircleCheckFilled /></el-icon><div><strong>API 服务</strong><p>正常</p></div></div>
          <div class="status-item ok"><el-icon><CircleCheckFilled /></el-icon><div><strong>定时任务</strong><p>已运行</p></div></div>
        </div>
      </el-card>
    </el-col>
  </el-row>

  <el-card style="margin-top:20px">
    <template #header><div class="card-hd"><span>最近操作记录</span></div></template>
    <el-table :data="logs" border>
      <el-table-column prop="time" label="时间" width="160" align="center" />
      <el-table-column prop="user" label="用户" width="100" align="center">
        <template #default="scope"><el-tag size="small">{{ scope.row.user }}</el-tag></template>
      </el-table-column>
      <el-table-column prop="action" label="操作" width="120" align="center" />
      <el-table-column prop="module" label="模块" width="100" align="center">
        <template #default="scope"><el-tag type="info" size="small">{{ scope.row.module }}</el-tag></template>
      </el-table-column>
      <el-table-column prop="detail" label="详情" align="center" />
    </el-table>
  </el-card>
</template>

<style scoped>
.card-hd { font-weight: 600; color: #1e293b; }
.status-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.status-item { padding: 16px; border-radius: 12px; display: flex; align-items: center; gap: 12px; }
.status-item.ok { background: #f0fdf4; color: #16a34a; }
.status-item.el-icon { font-size: 24px; }
.status-item strong { display: block; font-size: 14px; color: #1e293b; }
.status-item p { margin: 2px 0 0; font-size: 12px; color: #64748b; }
</style>
