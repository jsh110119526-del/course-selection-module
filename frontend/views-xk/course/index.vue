<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
        <el-form-item label="课程名称" prop="courseName">
          <el-input v-model="queryParams.courseName" placeholder="请输入课程名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item label="性质" prop="courseNature">
          <el-select v-model="queryParams.courseNature" clearable placeholder="课程性质" style="width: 150px">
            <el-option v-for="d in xk_course_nature" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5"><el-button type="primary" plain icon="Plus" @click="handleAdd">新增</el-button></el-col>
      </el-row>

      <el-table v-loading="loading" border :data="list">
        <el-table-column label="课程编号" prop="courseCode" width="110" align="center" />
        <el-table-column label="课程名称" prop="courseName" :show-overflow-tooltip="true" />
        <el-table-column label="性质" width="130" align="center">
          <template #default="scope"><dict-tag :options="xk_course_nature" :value="scope.row.courseNature" /></template>
        </el-table-column>
        <el-table-column label="学分" prop="credit" width="70" align="center" />
        <el-table-column label="学时" prop="totalHours" width="70" align="center" />
        <el-table-column label="开课" width="80" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.openStatus === '1' ? 'success' : 'info'">{{ scope.row.openStatus === '1' ? '已开课' : '未开课' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="发布" width="80" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.publishStatus === '1' ? 'success' : 'info'">{{ scope.row.publishStatus === '1' ? '已发布' : '未发布' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="330" align="center">
          <template #default="scope">
            <el-button v-if="scope.row.openStatus !== '1'" link type="success" icon="VideoPlay" @click="doOps(scope.row, 'open')">开课</el-button>
            <el-button v-if="scope.row.publishStatus !== '1'" link type="warning" icon="Promotion" @click="doOps(scope.row, 'publish')">发布</el-button>
            <el-button v-else link type="info" icon="VideoPause" @click="doOps(scope.row, 'stop')">停止</el-button>
            <el-button link type="primary" icon="Upload" @click="openImport(scope.row)">分配</el-button>
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="title" v-model="open" width="760px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12"><el-form-item label="学期" prop="semesterId">
            <el-select v-model="form.semesterId" filterable><el-option v-for="s in semesters" :key="s.semesterId" :label="s.semesterName" :value="s.semesterId" /></el-select>
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程类型">
            <el-select v-model="form.courseTypeId" clearable filterable><el-option v-for="t in types" :key="t.courseTypeId" :label="t.typeName" :value="t.courseTypeId" /></el-select>
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程编号"><el-input v-model="form.courseCode" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程名称" prop="courseName"><el-input v-model="form.courseName" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="课程性质" prop="courseNature">
            <el-select v-model="form.courseNature"><el-option v-for="d in xk_course_nature" :key="d.value" :label="d.label" :value="d.value" /></el-select>
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="学分"><el-input-number v-model="form.credit" :min="0" :step="0.5" controls-position="right" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="总学时"><el-input-number v-model="form.totalHours" :min="0" controls-position="right" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="容量上限"><el-input-number v-model="form.capacity" :min="0" controls-position="right" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="报名开始">
            <el-date-picker v-model="form.signStartTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" />
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="报名结束">
            <el-date-picker v-model="form.signEndTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" />
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="报名规则">
            <el-select v-model="form.signOrder"><el-option v-for="d in xk_sign_order" :key="d.value" :label="d.label" :value="d.value" /></el-select>
          </el-form-item></el-col>
          <el-col :span="12"><el-form-item label="分组数"><el-input-number v-model="form.groupCount" :min="0" controls-position="right" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="每组容量"><el-input-number v-model="form.groupCapacity" :min="0" controls-position="right" /></el-form-item></el-col>
          <el-col :span="24"><el-form-item label="允许自选教师">
            <el-switch v-model="form.teacherSelectFlag" active-value="1" inactive-value="0" />
          </el-form-item></el-col>
          <el-col :span="24"><el-form-item label="课程简介">
            <el-input v-model="form.description" type="textarea" :rows="3" />
          </el-form-item></el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="open = false">取 消</el-button>
      </template>
    </el-dialog>

    <el-dialog :title="`批量分配学生 - ${importRow.courseName || ''}`" v-model="importOpen" width="520px" append-to-body>
      <el-form label-width="90px">
        <el-form-item label="下载模板">
          <el-button type="primary" icon="Download" @click="downloadTemplate">分配名单模板</el-button>
        </el-form-item>
        <el-form-item label="Excel">
          <input type="file" ref="fileRef" accept=".xlsx,.xls" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" :loading="importing" @click="doImport">导 入</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="course" lang="ts">
import { courseApi, opsApi, semesterApi, coursetypeApi } from '@/api/xk';
import { useDict } from '@/utils/dict';

const { xk_course_nature, xk_sign_order } = useDict('xk_course_nature', 'xk_sign_order');

const list = ref<any[]>([]);
const semesters = ref<any[]>([]);
const types = ref<any[]>([]);
const loading = ref(true);
const total = ref(0);
const title = ref('');
const open = ref(false);
const importOpen = ref(false);
const importRow = ref<any>({});
const importing = ref(false);
const fileRef = ref<any>();
const formRef = ref<any>();

const initForm: any = {
  courseId: undefined, semesterId: undefined, courseTypeId: undefined, courseCode: '', courseName: '',
  courseNature: '1', credit: undefined, totalHours: undefined, capacity: undefined,
  signStartTime: '', signEndTime: '', signOrder: '1', groupCount: undefined, groupCapacity: undefined,
  teacherSelectFlag: '0', description: '', status: '0'
};
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, courseName: undefined, courseNature: undefined },
  rules: {
    courseName: [{ required: true, message: '课程名称不能为空', trigger: 'blur' }],
    semesterId: [{ required: true, message: '学期不能为空', trigger: 'change' }]
  }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await courseApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => { queryParams.value = { pageNum: 1, pageSize: 10, courseName: undefined, courseNature: undefined }; getList(); };
const handleAdd = () => { form.value = { ...initForm }; open.value = true; title.value = '新增课程'; };
const handleUpdate = (row: any) => { form.value = { ...initForm, ...row }; open.value = true; title.value = '修改课程'; };
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.courseId != null) {
        courseApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        courseApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确认删除课程「${row.courseName}」？`, '提示', { type: 'warning' }).then(() => {
    courseApi.del(row.courseId).then(() => { ElMessage.success('删除成功'); getList(); });
  });
};
const doOps = (row: any, action: 'open' | 'publish' | 'stop') => {
  const text: any = { open: '开课', publish: '发布（学生端可见）', stop: '停止发布' };
  ElMessageBox.confirm(`确认对「${row.courseName}」执行${text[action]}？`, '提示', { type: 'warning' }).then(() => {
    (opsApi as any)[action](row.courseId).then(() => { ElMessage.success('操作成功'); getList(); });
  });
};
const openImport = (row: any) => { importRow.value = row; importOpen.value = true; };
const downloadTemplate = () => { window.open('/xk/ops/importCustomersTemplate'); };
const doImport = async () => {
  const file = fileRef.value?.files?.[0];
  if (!file) return ElMessage.warning('请选择 Excel 文件');
  importing.value = true;
  try {
    const res: any = await opsApi.importCustomers(file, importRow.value.courseId);
    ElMessage.success(res.msg || '导入完成');
    importOpen.value = false;
  } finally {
    importing.value = false;
  }
};
onMounted(() => {
  getList();
  semesterApi.listAll().then((res: any) => { semesters.value = res.data; });
  coursetypeApi.listAll().then((res: any) => { types.value = res.data; });
});
</script>
