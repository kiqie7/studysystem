<script setup>
import { ref, onMounted, nextTick } from 'vue';
import request from '@/utils/request';
import { Chart, registerables } from 'chart.js';
Chart.register(...registerables);

// 数据
const degreeData = ref([]);
const clazzData = ref([]);
const genderData = ref([]);
const violationList = ref([]);
let degreeChart = null, clazzChart = null, genderChart = null;

onMounted(async () => {
  const result = await request.get('/students?pageSize=9999');
  if (!result.code) return;
  const students = result.data.rows || result.data;

  // 学历分布
  const degreeMap = { 1:'初中',2:'高中',3:'大专',4:'本科',5:'硕士',6:'博士' };
  const degreeCount = {};
  students.forEach(s => {
    const k = degreeMap[s.degree] || '未知';
    degreeCount[k] = (degreeCount[k] || 0) + 1;
  });
  degreeData.value = Object.entries(degreeCount).map(([k,v]) => ({ name: k, value: v }));

  // 班级人数
  const clazzCount = {};
  students.forEach(s => {
    const k = s.clazzName || `班级${s.clazzId}`;
    clazzCount[k] = (clazzCount[k] || 0) + 1;
  });
  clazzData.value = Object.entries(clazzCount).map(([k,v]) => ({ name: k, value: v }));

  // 性别
  let male = 0, female = 0;
  students.forEach(s => { s.gender === 1 ? male++ : female++; });
  genderData.value = [{ name: '男', value: male }, { name: '女', value: female }];

  // 违纪排行
  violationList.value = students.filter(s => s.violationCount > 0)
    .sort((a,b) => b.violationScore - a.violationScore).slice(0, 10);

  await nextTick();
  renderCharts();
});

const renderCharts = () => {
  const colors1 = ['#3b82f6','#10b981','#f59e0b','#8b5cf6','#ef4444','#06b6d4'];
  const colors2 = ['#3b82f6','#06b6d4','#10b981','#f59e0b','#8b5cf6','#ec4899','#f97316','#14b8a6'];

  if (degreeChart) degreeChart.destroy();
  const dCtx = document.getElementById('degreeChart');
  if (dCtx) degreeChart = new Chart(dCtx, {
    type: 'bar',
    data: { labels: degreeData.value.map(d=>d.name), datasets: [{ label:'人数', data: degreeData.value.map(d=>d.value), backgroundColor: colors1 }] },
    options: { responsive: true, plugins: { legend: { display: false } } }
  });

  if (clazzChart) clazzChart.destroy();
  const cCtx = document.getElementById('clazzChart');
  if (cCtx) clazzChart = new Chart(cCtx, {
    type: 'pie',
    data: { labels: clazzData.value.map(d=>d.name), datasets: [{ data: clazzData.value.map(d=>d.value), backgroundColor: colors2 }] },
    options: { responsive: true, plugins: { legend: { position: 'bottom' } } }
  });

  if (genderChart) genderChart.destroy();
  const gCtx = document.getElementById('genderChart');
  if (gCtx) genderChart = new Chart(gCtx, {
    type: 'doughnut',
    data: { labels: genderData.value.map(d=>d.name), datasets: [{ data: genderData.value.map(d=>d.value), backgroundColor: ['#3b82f6','#ec4899'] }] },
    options: { responsive: true, plugins: { legend: { position: 'bottom' } } }
  });
};
</script>

<template>
  <h1>学员信息统计</h1>

  <el-row :gutter="20" style="margin-top:16px">
    <el-col :span="8">
      <el-card><template #header><div class="card-hd"><span>学历分布</span></div></template><canvas id="degreeChart" height="280"></canvas></el-card>
    </el-col>
    <el-col :span="8">
      <el-card><template #header><div class="card-hd"><span>学员性别比例</span></div></template><canvas id="genderChart" height="280"></canvas></el-card>
    </el-col>
    <el-col :span="8">
      <el-card><template #header><div class="card-hd"><span>各班级人数</span></div></template><canvas id="clazzChart" height="280"></canvas></el-card>
    </el-col>
  </el-row>

  <el-card style="margin-top:20px">
    <template #header><div class="card-hd"><span>违纪学员 TOP 10</span></div></template>
    <el-table :data="violationList" border>
      <el-table-column type="index" label="排名" width="60" align="center" />
      <el-table-column prop="name" label="姓名" width="120" align="center" />
      <el-table-column prop="clazzName" label="班级" width="180" align="center" />
      <el-table-column prop="violationCount" label="违纪次数" width="100" align="center">
        <template #default="scope"><el-tag type="danger">{{ scope.row.violationCount }} 次</el-tag></template>
      </el-table-column>
      <el-table-column prop="violationScore" label="扣分" width="80" align="center" />
      <el-table-column label="违纪程度" align="center">
        <template #default="scope">
          <el-progress :percentage="Math.min(scope.row.violationScore * 5, 100)" :color="scope.row.violationScore > 15 ? '#ef4444' : '#f59e0b'" style="width:200px" />
        </template>
      </el-table-column>
    </el-table>
    <el-empty v-if="!violationList.length" description="暂无违纪学员" />
  </el-card>
</template>

<style scoped>
.card-hd { font-weight: 600; color: #1e293b; }
</style>
