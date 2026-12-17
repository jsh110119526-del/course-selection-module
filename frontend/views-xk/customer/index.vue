<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
    <el-form-item label="学号" prop="studentNo">
      <el-input v-model="queryParams.studentNo" placeholder="请输入学号" clearable style="width: 200px" @keyup.enter="handleQuery" />
    </el-form-item>
    <el-form-item label="姓名" prop="studentName">
      <el-input v-model="queryParams.studentName" placeholder="请输入姓名" clearable style="width: 200px" @keyup.enter="handleQuery" />
    </el-form-item>
    <el-form-item label="来源" prop="source">
      <el-select v-model="queryParams.source" placeholder="请选择" clearable style="width: 180px">
        <el-option v-for="d in xk_customer_source" :key="d.value" :label="d.label" :value="d.value" />
      </el-select>
    </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="Plus" @click="handleAdd">新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" plain icon="Delete" :disabled="!ids.length" @click="handleDelete()">删除</el-button>
        </el-col>
      </el-row>

      <el-table v-loading="loading" border :data="list" @selection-change="(v: any) => (ids = v.map((i: any) => i.id))">
        <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学号" align="center" prop="studentNo" :show-overflow-tooltip="true" />
      <el-table-column label="姓名" align="center" prop="studentName" :show-overflow-tooltip="true" />
      <el-table-column label="来源" align="center" prop="source">
        <template #default="scope"><dict-tag :options="xk_customer_source" :value="scope.row.source" /></template>
      </el-table-column>
      <el-table-column label="训练状态" align="center" prop="status">
        <template #default="scope"><dict-tag :options="xk_customer_status" :value="scope.row.status" /></template>
      </el-table-column>
      <el-table-column label="报名时间" align="center" prop="signTime" width="170">
        <template #default="scope"><span>{{ (scope.row.signTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
      </el-table-column>
        <el-table-column label="操作" align="center" width="160">
          <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>

            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="110px">
        <el-form-item label="课程ID" prop="courseId">
          <el-input-number v-model="form.courseId" :min="0" controls-position="right" />
        </el-form-item>
        <el-form-item label="学号">
          <el-input v-model="form.studentNo" placeholder="请输入学号" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.studentName" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="训练状态">
          <el-select v-model="form.status" placeholder="请选择">
          <el-option v-for="d in xk_customer_status" :key="d.value" :label="d.label" :value="d.value" />
        </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </template>
    </el-dialog>

  </div>
</template>

<script setup name="customer" lang="ts">
import { customerApi } from '@/api/xk';
import { useDict } from '@/utils/dict';


const { xk_customer_source, xk_customer_status } = useDict('xk_customer_source', 'xk_customer_status');


const list = ref<any[]>([]);
const loading = ref(true);
const ids = ref<any[]>([]);
const total = ref(0);
const title = ref('');
const open = ref(false);
const formRef = ref<any>();

const initForm: any = { courseId: undefined, studentNo: undefined, studentName: undefined, status: undefined };
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, studentNo: undefined, studentName: undefined, source: undefined },
  rules: {
  courseId: [{ required: true, message: '课程ID不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await customerApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => {
  (formRef.value as any)?.resetFields?.();
  queryParams.value = { pageNum: 1, pageSize: 10, studentNo: undefined, studentName: undefined, source: undefined };
  getList();
};
const reset = () => { form.value = { ...initForm }; };
const cancel = () => { open.value = false; reset(); };
const handleAdd = () => { reset(); open.value = true; title.value = '新增选课名单'; };
const handleUpdate = (row: any) => {
  reset();
  Object.assign(form.value, row);
  open.value = true;
  title.value = '修改选课名单';
};
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.id != null) {
        customerApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        customerApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row?: any) => {
  const delIds = row ? [row.id] : ids.value;
  ElMessageBox.confirm('是否确认删除选中的选课名单记录？', '提示', { type: 'warning' }).then(() => {
    customerApi.del(delIds.join(',')).then(() => {
      ElMessage.success('删除成功');
      getList();
    });
  });
};

onMounted(() => { getList(); });
</script>
