<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :model="queryParams" :inline="true">
    <el-form-item label="学生姓名" prop="studentName">
      <el-input v-model="queryParams.studentName" placeholder="请输入学生姓名" clearable style="width: 200px" @keyup.enter="handleQuery" />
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
      <el-table-column label="学生姓名" align="center" prop="studentName" :show-overflow-tooltip="true" />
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
        <el-form-item label="课程" prop="courseId">
          <el-select v-model="form.courseId" placeholder="请选择" filterable>
          <el-option v-for="o in courseApiOptions" :key="o.courseId" :label="o.courseName" :value="o.courseId" />
        </el-select>
        </el-form-item>
        <el-form-item label="工种" prop="workTypeId">
          <el-select v-model="form.workTypeId" placeholder="请选择" filterable>
          <el-option v-for="o in worktypeApiOptions" :key="o.workTypeId" :label="o.workName" :value="o.workTypeId" />
        </el-select>
        </el-form-item>
        <el-form-item label="学生用户ID" prop="studentId">
          <el-input-number v-model="form.studentId" :min="0" controls-position="right" />
        </el-form-item>
        <el-form-item label="学生姓名">
          <el-input v-model="form.studentName" placeholder="请输入学生姓名" />
        </el-form-item>
        <el-form-item label="教师用户ID" prop="teacherId">
          <el-input-number v-model="form.teacherId" :min="0" controls-position="right" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </template>
    </el-dialog>

  </div>
</template>

<script setup name="dutiesStudent" lang="ts">
import { dutiesStudentApi, courseApi, worktypeApi } from '@/api/xk';
import { useDict } from '@/utils/dict';



const courseApiOptions = ref<any[]>([]);
courseApi.listAll().then((res: any) => { courseApiOptions.value = res.data; });
const worktypeApiOptions = ref<any[]>([]);
worktypeApi.listAll().then((res: any) => { worktypeApiOptions.value = res.data; });

const list = ref<any[]>([]);
const loading = ref(true);
const ids = ref<any[]>([]);
const total = ref(0);
const title = ref('');
const open = ref(false);
const formRef = ref<any>();

const initForm: any = { courseId: undefined, workTypeId: undefined, studentId: undefined, studentName: undefined, teacherId: undefined };
const data = reactive({
  form: { ...initForm },
  queryParams: { pageNum: 1, pageSize: 10, studentName: undefined },
  rules: {
  courseId: [{ required: true, message: '课程不能为空', trigger: 'blur' }],
  workTypeId: [{ required: true, message: '工种不能为空', trigger: 'blur' }],
  studentId: [{ required: true, message: '学生用户ID不能为空', trigger: 'blur' }],
  teacherId: [{ required: true, message: '教师用户ID不能为空', trigger: 'blur' }]
  }
});
const { queryParams, form, rules } = toRefs(data);

const getList = async () => {
  loading.value = true;
  const res: any = await dutiesStudentApi.list(queryParams.value);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const handleQuery = () => { queryParams.value.pageNum = 1; getList(); };
const resetQuery = () => {
  (formRef.value as any)?.resetFields?.();
  queryParams.value = { pageNum: 1, pageSize: 10, studentName: undefined };
  getList();
};
const reset = () => { form.value = { ...initForm }; };
const cancel = () => { open.value = false; reset(); };
const handleAdd = () => { reset(); open.value = true; title.value = '新增学生安排'; };
const handleUpdate = (row: any) => {
  reset();
  Object.assign(form.value, row);
  open.value = true;
  title.value = '修改学生安排';
};
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.id != null) {
        dutiesStudentApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getList(); });
      } else {
        dutiesStudentApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getList(); });
      }
    }
  });
};
const handleDelete = (row?: any) => {
  const delIds = row ? [row.id] : ids.value;
  ElMessageBox.confirm('是否确认删除选中的学生安排记录？', '提示', { type: 'warning' }).then(() => {
    dutiesStudentApi.del(delIds.join(',')).then(() => {
      ElMessage.success('删除成功');
      getList();
    });
  });
};

onMounted(() => { getList(); });
</script>
