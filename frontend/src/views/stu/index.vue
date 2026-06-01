<script setup>
import { ref, onMounted } from 'vue';
import { queryPageApi, addApi, queryByIdApi, updateApi, deleteByIdsApi, violationApi } from '@/api/student';
import { queryAllApi as queryAllClazzApi } from '@/api/clazz';
import { ElMessage, ElMessageBox } from 'element-plus';

onMounted(() => {
  search();
  queryClazzes();
});

// 班级列表
const clazzes = ref([]);
const queryClazzes = async () => {
  const result = await queryAllClazzApi();
  if (result.code) clazzes.value = result.data;
};

// 学历
const degrees = ref([
  { name: '初中', value: 1 }, { name: '高中', value: 2 }, { name: '大专', value: 3 },
  { name: '本科', value: 4 }, { name: '硕士', value: 5 }, { name: '博士', value: 6 }
]);

// 搜索
const searchForm = ref({ name: '', degree: '', clazzId: '' });
const search = async () => {
  const result = await queryPageApi(searchForm.value.name, searchForm.value.degree, searchForm.value.clazzId, currentPage.value, pageSize.value);
  if (result.code) {
    stuList.value = result.data.rows;
    total.value = result.data.total;
  }
};
const clear = () => { searchForm.value = { name: '', degree: '', clazzId: '' }; search(); };

const stuList = ref([]);
const currentPage = ref(1); const pageSize = ref(10); const total = ref(0);
const handleSizeChange = () => search();
const handleCurrentChange = () => search();

// 新增/编辑
const dialogVisible = ref(false);
const dialogTitle = ref('');
const student = ref({ name: '', no: '', gender: '', phone: '', idCard: '', isCollege: '', address: '', degree: '', graduationDate: '', clazzId: '' });
const formRef = ref();

const addStu = () => {
  dialogTitle.value = '新增学员';
  student.value = { name: '', no: '', gender: '', phone: '', idCard: '', isCollege: '', address: '', degree: '', graduationDate: '', clazzId: '' };
  dialogVisible.value = true;
  if (formRef.value) formRef.value.resetFields();
};

const edit = async (id) => {
  dialogTitle.value = '修改学员';
  const result = await queryByIdApi(id);
  if (result.code) { student.value = result.data; dialogVisible.value = true; if (formRef.value) formRef.value.resetFields(); }
};

const save = async () => {
  if (!formRef.value) return;
  formRef.value.validate(async (valid) => {
    if (valid) {
      let result;
      if (student.value.id) { result = await updateApi(student.value); }
      else { result = await addApi(student.value); }
      if (result.code) { ElMessage.success('保存成功'); dialogVisible.value = false; search(); }
      else ElMessage.error(result.msg);
    }
  });
};

// 删除
const selectedIds = ref([]);
const handleSelectionChange = (selection) => { selectedIds.value = selection.map(i => i.id); };

const deleteByIds = () => {
  if (!selectedIds.value.length) { ElMessage.info('请选择要删除的学员'); return; }
  ElMessageBox.confirm('确认删除?', '提示', { confirmButtonText: '确认', cancelButtonText: '取消', type: 'warning' })
    .then(async () => {
      const result = await deleteByIdsApi(selectedIds.value.join(','));
      if (result.code) { ElMessage.success('删除成功'); search(); }
      else ElMessage.error(result.msg);
    }).catch(() => ElMessage.info('已取消'));
};

// 违纪处理
const violationVisible = ref(false);
const violationForm = ref({ id: '', name: '', score: 5 });
const handleViolation = (row) => {
  violationForm.value = { id: row.id, name: row.name, score: 5 };
  violationVisible.value = true;
};
const submitViolation = async () => {
  const result = await violationApi(violationForm.value.id, violationForm.value.score);
  if (result.code) { ElMessage.success('违纪处理完成'); violationVisible.value = false; search(); }
  else ElMessage.error(result.msg);
};

const rules = ref({
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  no: [{ required: true, message: '请输入学号', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }],
  idCard: [{ required: true, message: '请输入身份证号', trigger: 'blur' }],
  clazzId: [{ required: true, message: '请选择班级', trigger: 'change' }]
});
</script>

<template>
  <h1>学员管理</h1>

  <div class="container">
    <el-form :inline="true" :model="searchForm">
      <el-form-item label="姓名">
        <el-input v-model="searchForm.name" placeholder="请输入姓名" />
      </el-form-item>
      <el-form-item label="学历">
        <el-select v-model="searchForm.degree" placeholder="请选择">
          <el-option v-for="d in degrees" :key="d.value" :label="d.name" :value="d.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="班级">
        <el-select v-model="searchForm.clazzId" placeholder="请选择">
          <el-option v-for="c in clazzes" :key="c.id" :label="c.name" :value="c.id" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="search">查询</el-button>
        <el-button type="info" @click="clear">清空</el-button>
      </el-form-item>
    </el-form>
  </div>

  <div class="container">
    <el-button type="primary" @click="addStu">+ 新增学员</el-button>
    <el-button type="danger" @click="deleteByIds">- 批量删除</el-button>
  </div>

  <div class="container">
    <el-table :data="stuList" border style="width: 100%" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column prop="name" label="姓名" width="100" align="center" />
      <el-table-column prop="no" label="学号" width="130" align="center" />
      <el-table-column label="性别" width="80" align="center">
        <template #default="scope">{{ scope.row.gender == 1 ? '男' : '女' }}</template>
      </el-table-column>
      <el-table-column prop="phone" label="手机号" width="130" align="center" />
      <el-table-column label="学历" width="80" align="center">
        <template #default="scope">
          <span v-if="scope.row.degree == 1">初中</span><span v-else-if="scope.row.degree == 2">高中</span>
          <span v-else-if="scope.row.degree == 3">大专</span><span v-else-if="scope.row.degree == 4">本科</span>
          <span v-else-if="scope.row.degree == 5">硕士</span><span v-else>博士</span>
        </template>
      </el-table-column>
      <el-table-column prop="clazzName" label="班级" width="150" align="center" />
      <el-table-column prop="violationCount" label="违纪次数" width="100" align="center" />
      <el-table-column prop="violationScore" label="违纪扣分" width="100" align="center" />
      <el-table-column prop="updateTime" label="最后操作时间" width="180" align="center" />
      <el-table-column label="操作" width="260" align="center">
        <template #default="scope">
          <el-button type="primary" size="small" @click="edit(scope.row.id)"><el-icon><EditPen /></el-icon> 编辑</el-button>
          <el-button type="warning" size="small" @click="handleViolation(scope.row)"><el-icon><WarningFilled /></el-icon> 违纪</el-button>
          <el-button type="danger" size="small" @click="selectedIds=[scope.row.id];deleteByIds()"><el-icon><Delete /></el-icon> 删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>

  <div class="container">
    <el-pagination v-model:current-page="currentPage" v-model:page-size="pageSize"
      :page-sizes="[5, 10, 20]" background layout="total, sizes, prev, pager, next, jumper"
      :total="total" @size-change="handleSizeChange" @current-change="handleCurrentChange" />
  </div>

  <!-- 新增/编辑弹窗 -->
  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="700">
    <el-form :model="student" :rules="rules" ref="formRef" label-width="80px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name"><el-input v-model="student.name" /></el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学号" prop="no"><el-input v-model="student.no" /></el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-select v-model="student.gender" style="width:100%">
              <el-option label="男" :value="1" /><el-option label="女" :value="2" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号" prop="phone"><el-input v-model="student.phone" /></el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="身份证号" prop="idCard"><el-input v-model="student.idCard" /></el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学历">
            <el-select v-model="student.degree" style="width:100%">
              <el-option v-for="d in degrees" :key="d.value" :label="d.name" :value="d.value" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="院校来源">
            <el-radio-group v-model="student.isCollege">
              <el-radio :value="1">是</el-radio><el-radio :value="0">否</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="毕业时间">
            <el-date-picker v-model="student.graduationDate" type="date" style="width:100%" value-format="YYYY-MM-DD" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="班级" prop="clazzId">
            <el-select v-model="student.clazzId" style="width:100%">
              <el-option v-for="c in clazzes" :key="c.id" :label="c.name" :value="c.id" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="地址"><el-input v-model="student.address" /></el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" @click="save">保存</el-button>
    </template>
  </el-dialog>

  <!-- 违纪处理弹窗 -->
  <el-dialog v-model="violationVisible" title="违纪处理" width="400">
    <el-form :model="violationForm" label-width="80px">
      <el-form-item label="学员">{{ violationForm.name }}</el-form-item>
      <el-form-item label="扣分">
        <el-input-number v-model="violationForm.score" :min="1" :max="20" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="violationVisible = false">取消</el-button>
      <el-button type="primary" @click="submitViolation">确认</el-button>
    </template>
  </el-dialog>
</template>

<style scoped>
.container { margin: 10px 0px; }
</style>
