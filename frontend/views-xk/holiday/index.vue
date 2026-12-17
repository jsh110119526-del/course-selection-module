<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
    <el-form-item label="假期名称" prop="holidayName">
      <el-input v-model="queryParams.holidayName" placeholder="请输入假期名称" clearable style="width: 200px" @keyup.enter="handleQuery" />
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

      <el-table v-loading="loading" border :data="list" @selection-change="(v: any) => (ids = v.map((i: any) => i.holidayId))">
        <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="假期名称" align="center" prop="holidayName" :show-overflow-tooltip="true" />
      <el-table-column label="开始日期" align="center" prop="startDate" width="110">
        <template #default="scope"><span>{{ (scope.row.startDate || '').slice(0, 10) }}</span></template>
      </el-table-column>
      <el-table-column label="结束日期" align="center" prop="endDate" width="110">
        <template #default="scope"><span>{{ (scope.row.endDate || '').slice(0, 10) }}</span></template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="170">
        <template #default="scope"><span>{{ (scope.row.createTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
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
        <el-form-item label="学期" prop="semesterId">
          <el-select v-model="form.semesterId" placeholder="请选择" filterable>
          <el-option v-for="o in semesterApiOptions" :key="o.semesterId" :label="o.semesterName" :value="o.semesterId" />
        </el-select>
        </el-form-item>
        <el-form-item label="假期名称" prop="holidayName">
          <el-input v-model="form.holidayName" placeholder="请输入假期名称" />
        </el-form-item>
        <el-form-item label="开始日期">
          <el-date-picker v-model="form.startDate" type="date" value-format="YYYY-MM-DD" placeholder="选择开始日期" />
        </el-form-item>
        <el-form-item label="结束日期">
          <el-date-picker v-model="form.endDate" type="date" value-format="YYYY-MM-DD" placeholder="选择结束日期" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </template>
    </el-dialog>

  </div>
</template>

<script setup name="holiday" lang="ts">
import { holidayApi, semesterApi } from '@/api/xk';
import { useDict } from '@/utils/dict';



const semesterApiOptions = ref<any[]>([]);
semesterApi.listAll().then((res: any) => { semesterApiOptions.value = res.data; });

const list = ref<any[]>([]);
const loading = ref(true);
const ids = ref<any[]>([]);
const total = ref(0);
const title = ref('');
const open = ref(false);
const formRef = ref<any>();

const initForm: any = { semesterId: undefined, holidayName: undefined, startDate: undefined, endDate: undefined };
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, holidayName: undefined },
  rules: {
  semesterId: [{ required: true, message: '学期不能为空', trigger: 'blur' }],
  holidayName: [{ required: true, message: '假期名称不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await holidayApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => {
  (formRef.value as any)?.resetFields?.();
  queryParams.value = { pageNum: 1, pageSize: 10, holidayName: undefined };
  getList();
};
const reset = () => { form.value = { ...initForm }; };
const cancel = () => { open.value = false; reset(); };
const handleAdd = () => { reset(); open.value = true; title.value = '新增假期管理'; };
const handleUpdate = (row: any) => {
  reset();
  Object.assign(form.value, row);
  open.value = true;
  title.value = '修改假期管理';
};
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.holidayId != null) {
        holidayApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        holidayApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row?: any) => {
  const delIds = row ? [row.holidayId] : ids.value;
  ElMessageBox.confirm('是否确认删除选中的假期管理记录？', '提示', { type: 'warning' }).then(() => {
    holidayApi.del(delIds.join(',')).then(() => {
      ElMessage.success('删除成功');
      getList();
    });
  });
};

onMounted(() => { getList(); });
</script>
