<script setup>
import { ref, onMounted } from 'vue';
import { queryPageApi, queryAllApi, addApi, queryByIdApi, updateApi, deleteByIdApi } from '@/api/clazz';
import { queryAllApi as queryAllEmpApi } from '@/api/emp';
import { ElMessage, ElMessageBox } from 'element-plus';

onMounted(() => {
  search();
  queryTeachers();
});

// 班主任列表
const teachers = ref([]);
const queryTeachers = async () => {
  const result = await queryAllEmpApi();
  if (result.code) teachers.value = result.data;
};

// 学科列表
const subjects = ref([
  { name: 'Java', value: 1 }, { name: '前端', value: 2 },
  { name: '大数据', value: 3 }, { name: 'Python', value: 4 },
  { name: 'Go', value: 5 }, { name: '嵌入式', value: 6 }
]);

// 搜索
const searchForm = ref({ name: '', date: [], begin: '', end: '' });
const search = async () => {
  const result = await queryPageApi(searchForm.value.name, searchForm.value.begin, searchForm.value.end, currentPage.value, pageSize.value);
  if (result.code) {
    clazzList.value = result.data.rows;
    total.value = result.data.total;
  }
};

const clazzList = ref([]);
const currentPage = ref(1);
const pageSize = ref(10);
const total = ref(0);

const clear = () => {
  searchForm.value = { name: '', date: [], begin: '', end: '' };
  search();
};

// 分页
const handleSizeChange = () => search();
const handleCurrentChange = () => search();

// 日期监听
import { watch } from 'vue';
watch(() => searchForm.value.date, (val) => {
  if (val && val.length === 2) {
    searchForm.value.begin = val[0];
    searchForm.value.end = val[1];
  } else {
    searchForm.value.begin = '';
    searchForm.value.end = '';
  }
});

// 新增/编辑
const dialogVisible = ref(false);
const dialogTitle = ref('');
const clazz = ref({ name: '', room: '', masterId: '', subject: '', beginDate: '', endDate: '' });
const formRef = ref();

const addClazz = () => {
  dialogTitle.value = '新增班级';
  clazz.value = { name: '', room: '', masterId: '', subject: '', beginDate: '', endDate: '' };
  dialogVisible.value = true;
  if (formRef.value) formRef.value.resetFields();
};

const edit = async (id) => {
  dialogTitle.value = '修改班级';
  const result = await queryByIdApi(id);
  if (result.code) {
    clazz.value = result.data;
    dialogVisible.value = true;
    if (formRef.value) formRef.value.resetFields();
  }
};

const save = async () => {
  if (!formRef.value) return;
  formRef.value.validate(async (valid) => {
    if (valid) {
      let result;
      if (clazz.value.id) {
        result = await updateApi(clazz.value);
      } else {
        result = await addApi(clazz.value);
      }
      if (result.code) {
        ElMessage.success('保存成功');
        dialogVisible.value = false;
        search();
      } else {
        ElMessage.error(result.msg);
      }
    }
  });
};

const delById = (id) => {
  ElMessageBox.confirm('确认删除该班级吗?', '提示', { confirmButtonText: '确认', cancelButtonText: '取消', type: 'warning' })
    .then(async () => {
      const result = await deleteByIdApi(id);
      if (result.code) { ElMessage.success('删除成功'); search(); }
      else ElMessage.error(result.msg);
    }).catch(() => ElMessage.info('已取消'));
};

const rules = ref({
  name: [{ required: true, message: '请输入班级名称', trigger: 'blur' }],
  room: [{ required: true, message: '请输入教室', trigger: 'blur' }],
  beginDate: [{ required: true, message: '请选择开课时间', trigger: 'change' }],
  endDate: [{ required: true, message: '请选择结课时间', trigger: 'change' }],
  subject: [{ required: true, message: '请选择学科', trigger: 'change' }]
});
</script>

<template>
  <h1>班级管理</h1>

  <div class="container">
    <el-form :inline="true" :model="searchForm">
      <el-form-item label="班级名称">
        <el-input v-model="searchForm.name" placeholder="请输入班级名称" />
      </el-form-item>
      <el-form-item label="开课时间">
        <el-date-picker v-model="searchForm.date" type="daterange" range-separator="到"
          start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="info" @click="clear">清空</el-button>
      </el-form-item>
    </el-form>
  </div>

  <div class="container">
    <el-button type="primary" @click="addClazz">+ 新增班级</el-button>
  </div>

  <div class="container">
    <el-table :data="clazzList" border style="width: 100%">
      <el-table-column prop="name" label="班级名称" width="180" align="center" />
      <el-table-column prop="room" label="教室" width="100" align="center" />
      <el-table-column prop="beginDate" label="开课时间" width="130" align="center" />
      <el-table-column prop="endDate" label="结课时间" width="130" align="center" />
      <el-table-column prop="masterName" label="班主任" width="120" align="center" />
      <el-table-column label="学科" width="100" align="center">
        <template #default="scope">
          <span v-if="scope.row.subject == 1">Java</span>
          <span v-else-if="scope.row.subject == 2">前端</span>
          <span v-else-if="scope.row.subject == 3">大数据</span>
          <span v-else-if="scope.row.subject == 4">Python</span>
          <span v-else-if="scope.row.subject == 5">Go</span>
          <span v-else>嵌入式</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100" align="center">
        <template #default="scope">
          <el-tag :type="scope.row.status === '已开班' ? 'success' : 'info'">{{ scope.row.status }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="updateTime" label="最后操作时间" width="180" align="center" />
      <el-table-column label="操作" align="center">
        <template #default="scope">
          <el-button type="primary" size="small" @click="edit(scope.row.id)"><el-icon><EditPen /></el-icon> 编辑</el-button>
          <el-button type="danger" size="small" @click="delById(scope.row.id)"><el-icon><Delete /></el-icon> 删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>

  <div class="container">
    <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20]" background layout="total, sizes, prev, pager, next, jumper"
      :total="total" @size-change="handleSizeChange" @current-change="handleCurrentChange" />
  </div>

  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600">
    <el-form :model="clazz" :rules="rules" ref="formRef" label-width="80px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="班级名称" prop="name">
            <el-input v-model="clazz.name" placeholder="请输入班级名称" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="教室" prop="room">
            <el-input v-model="clazz.room" placeholder="请输入教室" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="开课时间" prop="beginDate">
            <el-date-picker v-model="clazz.beginDate" type="date" style="width:100%" value-format="YYYY-MM-DD" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="结课时间" prop="endDate">
            <el-date-picker v-model="clazz.endDate" type="date" style="width:100%" value-format="YYYY-MM-DD" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="学科" prop="subject">
            <el-select v-model="clazz.subject" placeholder="请选择" style="width:100%">
              <el-option v-for="s in subjects" :key="s.value" :label="s.name" :value="s.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班主任">
            <el-select v-model="clazz.masterId" placeholder="请选择" style="width:100%">
              <el-option v-for="t in teachers" :key="t.id" :label="t.name" :value="t.id" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="save">保存</el-button>
    </template>
  </el-dialog>
</template>

<style scoped>
.container { margin: 10px 0px; }
</style>
