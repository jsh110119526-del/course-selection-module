<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
        <el-form-item label="学期名称" prop="semesterName">
          <el-input v-model="queryParams.semesterName" placeholder="请输入学期名称" clearable @keyup.enter="handleQuery" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5"><el-button type="primary" plain icon="Plus" @click="handleAdd">新增</el-button></el-col>
        <el-col :span="1.5"><el-button type="warning" plain icon="CopyDocument" @click="copyOpen = true">复制学期配置</el-button></el-col>
      </el-row>

      <el-table v-loading="loading" border :data="list">
        <el-table-column label="学期名称" align="center" prop="semesterName" />
        <el-table-column label="开始日期" align="center" prop="startDate" width="110">
          <template #default="scope"><span>{{ (scope.row.startDate || '').slice(0, 10) }}</span></template>
        </el-table-column>
        <el-table-column label="结束日期" align="center" prop="endDate" width="110">
          <template #default="scope"><span>{{ (scope.row.endDate || '').slice(0, 10) }}</span></template>
        </el-table-column>
        <el-table-column label="默认学期" align="center" prop="isDefault" width="90">
          <template #default="scope">
            <el-tag v-if="scope.row.isDefault === '1'" type="success">默认</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="状态" align="center" prop="status" width="90">
          <template #default="scope">
            <el-tag :type="scope.row.status === '0' ? 'primary' : 'info'">{{ scope.row.status === '0' ? '进行中' : '已归档' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" width="240">
          <template #default="scope">
            <el-button link type="success" icon="Star" :disabled="scope.row.isDefault === '1'" @click="setDefault(scope.row)">设为默认</el-button>
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="title" v-model="open" width="560px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="学期名称" prop="semesterName">
          <el-input v-model="form.semesterName" placeholder="如 2026-2027-1" />
        </el-form-item>
        <el-form-item label="开始日期" prop="startDate">
          <el-date-picker v-model="form.startDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="结束日期" prop="endDate">
          <el-date-picker v-model="form.endDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio value="0">进行中</el-radio>
            <el-radio value="1">已归档</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </template>
    </el-dialog>

    <el-dialog title="复制学期配置（工种+工时）" v-model="copyOpen" width="480px" append-to-body>
      <el-form label-width="100px">
        <el-form-item label="源学期">
          <el-select v-model="copyFrom" filterable>
            <el-option v-for="s in allSemesters" :key="s.semesterId" :label="s.semesterName" :value="s.semesterId" />
          </el-select>
        </el-form-item>
        <el-form-item label="目标学期">
          <el-select v-model="copyTo" filterable>
            <el-option v-for="s in allSemesters" :key="s.semesterId" :label="s.semesterName" :value="s.semesterId" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="doCopy">复 制</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="semester" lang="ts">
import { semesterApi, baseApi } from '@/api/xk';

const list = ref<any[]>([]);
const allSemesters = ref<any[]>([]);
const loading = ref(true);
const total = ref(0);
const title = ref('');
const open = ref(false);
const copyOpen = ref(false);
const copyFrom = ref<any>(null);
const copyTo = ref<any>(null);
const formRef = ref<any>();

const initForm = { semesterId: undefined, semesterName: '', startDate: '', endDate: '', isDefault: '0', status: '0', remark: '' };
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, semesterName: undefined },
  rules: { semesterName: [{ required: true, message: '学期名称不能为空', trigger: 'blur' }] }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await semesterApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => { queryParams.value = { pageNum: 1, pageSize: 10, semesterName: undefined }; getList(); };
const reset = () => { form.value = { ...initForm }; };
const cancel = () => { open.value = false; reset(); };
const handleAdd = () => { reset(); open.value = true; title.value = '新增学期'; };
const handleUpdate = (row: any) => { reset(); Object.assign(form.value, row); open.value = true; title.value = '修改学期'; };
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.semesterId != null) {
        semesterApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        semesterApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确认删除学期「${row.semesterName}」？`, '提示', { type: 'warning' }).then(() => {
    semesterApi.del(row.semesterId).then(() => { ElMessage.success('删除成功'); getList(); });
  });
};
const setDefault = (row: any) => {
  ElMessageBox.confirm(`确认将「${row.semesterName}」设为默认学期？`, '提示', { type: 'warning' }).then(() => {
    baseApi.setDefault(row.semesterId).then(() => { ElMessage.success('设置成功'); getList(); });
  });
};
const doCopy = () => {
  if (!copyFrom.value || !copyTo.value) return ElMessage.warning('请选择源学期和目标学期');
  baseApi.copyConfig(copyFrom.value, copyTo.value).then((res: any) => {
    ElMessage.success(res.msg || '复制完成');
    copyOpen.value = false;
  });
};
onMounted(() => {
  getList();
  semesterApi.listAll().then((res: any) => { allSemesters.value = res.data; });
});
</script>
