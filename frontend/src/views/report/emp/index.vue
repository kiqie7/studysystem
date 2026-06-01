<script setup>
import { ref, onMounted, nextTick } from 'vue';
import request from '@/utils/request';
import { Chart, registerables } from 'chart.js';
Chart.register(...registerables);

const jobData = ref([]);
const genderData = ref([]);
let jobChart = null, genderChart = null;

onMounted(async () => {
  const [jobRes, genderRes] = await Promise.all([
    request.get('/emps/statJob'),
    request.get('/emps/statGender')
  ]);
  if (jobRes.code) jobData.value = jobRes.data;
  if (genderRes.code) genderData.value = genderRes.data;

  await nextTick();
  renderCharts();
});

const renderCharts = () => {
  const colors = ['#3b82f6','#10b981','#f59e0b','#8b5cf6','#ef4444','#06b6d4'];

  if (jobChart) jobChart.destroy();
  const jCtx = document.getElementById('jobChart');
  if (jCtx) jobChart = new Chart(jCtx, {
    type: 'bar',
    data: { labels: jobData.value.map(d=>d.name), datasets: [{ label:'人数', data: jobData.value.map(d=>d.value), backgroundColor: colors, borderRadius: 8 }] },
    options: { responsive: true, plugins: { legend: { display: false } }, scales: { y: { beginAtZero: true, ticks: { stepSize: 2 } } } }
  });

  if (genderChart) genderChart.destroy();
  const gCtx = document.getElementById('genderPieChart');
  if (gCtx) genderChart = new Chart(gCtx, {
    type: 'doughnut',
    data: { labels: genderData.value.map(d=>d.name), datasets: [{ data: genderData.value.map(d=>d.value), backgroundColor: ['#3b82f6','#ec4899'], borderWidth: 3 }] },
    options: { responsive: true, plugins: { legend: { position: 'bottom' } } }
  });
};
</script>

<template>
  <h1>员工信息统计</h1>

  <el-row :gutter="20" style="margin-top:16px">
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>职位分布</span></div></template>
        <canvas id="jobChart" height="300"></canvas>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>性别比例</span></div></template>
        <canvas id="genderPieChart" height="300"></canvas>
      </el-card>
    </el-col>
  </el-row>

  <el-row :gutter="20" style="margin-top:20px">
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>职位明细</span></div></template>
        <el-table :data="jobData" border>
          <el-table-column prop="name" label="职位" align="center" />
          <el-table-column prop="value" label="人数" align="center" />
          <el-table-column label="占比" align="center">
            <template #default="scope">
              <el-progress :percentage="Math.round(scope.row.value / jobData.reduce((s,i) => s + i.value, 0) * 100)" color="#3b82f6" style="width:180px" />
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card>
        <template #header><div class="card-hd"><span>性别明细</span></div></template>
        <el-table :data="genderData" border>
          <el-table-column prop="name" label="性别" align="center" />
          <el-table-column prop="value" label="人数" align="center" />
          <el-table-column label="占比" align="center">
            <template #default="scope">
              <el-progress :percentage="Math.round(scope.row.value / genderData.reduce((s,i) => s + i.value, 0) * 100)" :color="scope.row.name==='男'?'#3b82f6':'#ec4899'" style="width:180px" />
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<style scoped>
.card-hd { font-weight: 600; color: #1e293b; }
</style>
