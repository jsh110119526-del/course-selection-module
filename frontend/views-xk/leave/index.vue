<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
    <el-form-item label="学生姓名" prop="studentName">
      <el-input v-model="queryParams.studentName" placeholder="请输入学生姓名" clearable style="width: 200px" @keyup.enter="handleQuery" />
    </el-form-item>
    <el-form-item label="状态" prop="status">
      <el-select v-model="queryParams.status" placeholder="请选择" clearable style="width: 180px">
        <el-option v-for="d in xk_leave_status" :key="d.value" :label="d.label" :value="d.value" />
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

      <el-table v-loading="loading" border :data="list" @selection-change="(v: any) => (ids = v.map((i: any) => i.leaveId))">
        <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学生姓名" align="center" prop="studentName" :show-overflow-tooltip="true" />
      <el-table-column label="请假事由" align="center" prop="leaveReason" :show-overflow-tooltip="true" />
      <el-table-column label="开始时间" align="center" prop="startTime" width="170">
        <template #default="scope"><span>{{ (scope.row.startTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" prop="endTime" width="170">
        <template #default="scope"><span>{{ (scope.row.endTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status">
        <template #default="scope"><dict-tag :options="xk_leave_status" :value="scope.row.status" /></template>
      </el-table-column>
      <el-table-column label="审核回复" align="center" prop="reply" :show-overflow-tooltip="true" />
        <el-table-column label="操作" align="center" width="160">
          <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
          <el-button link type="warning" icon="Checked" @click="handleAudit(scope.row)">审核</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="110px">

      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </template>
    </el-dialog>

  <el-dialog title="请假审核" v-model="auditOpen" width="500px" append-to-body>
    <el-form label-width="80px">
      <el-form-item label="事由">{{ auditRow.leaveReason }}</el-form-item>
      <el-form-item label="时间">{{ auditRow.startTime }} ~ {{ auditRow.endTime }}</el-form-item>
      <el-form-item label="回复">
        <el-input v-model="auditReply" type="textarea" placeholder="审核回复（可选）" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button type="success" @click="doAudit(true)">通 过</el-button>
      <el-button type="danger" @click="doAudit(false)">驳 回</el-button>
    </template>
  </el-dialog>
  </div>
</template>

<script setup name="leave" lang="ts">
import { leaveApi } from '@/api/xk';
import { useDict } from '@/utils/dict';
import { interactApi } from '@/api/xk';

const { xk_leave_status } = useDict('xk_leave_status');


const list = ref<any[]>([]);
const loading = ref(true);
const ids = ref<any[]>([]);
const total = ref(0);
const title = ref('');
const open = ref(false);
const formRef = ref<any>();

const initForm: any = {  };
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, studentName: undefined, status: undefined },
  rules: {

  }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await leaveApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => {
  (formRef.value as any)?.resetFields?.();
  queryParams.value = { pageNum: 1, pageSize: 10, studentName: undefined, status: undefined };
  getList();
};
const reset = () => { form.value = { ...initForm }; };
const cancel = () => { open.value = false; reset(); };
const handleAdd = () => { reset(); open.value = true; title.value = '新增请假管理'; };
const handleUpdate = (row: any) => {
  reset();
  Object.assign(form.value, row);
  open.value = true;
  title.value = '修改请假管理';
};
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.leaveId != null) {
        leaveApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        leaveApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row?: any) => {
  const delIds = row ? [row.leaveId] : ids.value;
  ElMessageBox.confirm('是否确认删除选中的请假管理记录？', '提示', { type: 'warning' }).then(() => {
    leaveApi.del(delIds.join(',')).then(() => {
      ElMessage.success('删除成功');
      getList();
    });
  });
};

const auditOpen = ref(false);
const auditRow = ref<any>({});
const auditReply = ref('');
const handleAudit = (row: any) => { auditRow.value = row; auditReply.value = ''; auditOpen.value = true; };
const doAudit = (pass: boolean) => {
  interactApi.auditLeave(auditRow.value.leaveId, pass, auditReply.value).then(() => {
    ElMessage.success('审核完成');
    auditOpen.value = false;
    getList();
  });
};
onMounted(() => { getList(); });
</script>
