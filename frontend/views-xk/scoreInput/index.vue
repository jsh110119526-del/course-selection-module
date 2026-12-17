<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb8">
      <el-form :inline="true">
        <el-form-item label="课程">
          <el-select v-model="courseId" filterable placeholder="选择课程" style="width: 260px" @change="loadWorkTypes">
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item label="工种">
          <el-select v-model="workTypeId" filterable placeholder="选择工种" style="width: 200px" @change="loadStudents">
            <el-option v-for="w in workTypes" :key="w.workTypeId" :label="w.workName" :value="w.workTypeId" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" :disabled="!courseId || !workTypeId" @click="loadStudents">查询我的学生</el-button>
          <el-button type="success" :disabled="!rows.length" @click="save">保存成绩</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="hover">
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>明细分录入（当前登录教师名下学生）</span>
          <el-button v-if="courseId" size="small" :type="locked ? 'warning' : 'danger'" @click="toggleLock">
            {{ locked ? '解锁录入' : '锁定录入（截止）' }}
          </el-button>
        </div>
      </template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="学生" prop="studentName" width="140" />
        <el-table-column label="成绩（0-100）" width="200">
          <template #default="scope">
            <el-input-number v-model="scope.row.fraction" :min="0" :max="100" :precision="1" controls-position="right" :disabled="scope.row.isReadonly" />
          </template>
        </el-table-column>
        <el-table-column label="评语">
          <template #default="scope">
            <el-input v-model="scope.row.comment" placeholder="教师评语" :disabled="scope.row.isReadonly" />
          </template>
        </el-table-column>
        <el-table-column label="状态" width="100" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.isReadonly ? 'info' : 'success'">{{ scope.row.isReadonly ? '已锁定' : '可录入' }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="scoreInput" lang="ts">
import { courseApi, worktypeApi, scoreOpsApi } from '@/api/xk';

const courses = ref<any[]>([]);
const workTypes = ref<any[]>([]);
const courseId = ref<any>(null);
const workTypeId = ref<any>(null);
const rows = ref<any[]>([]);
const loading = ref(false);
const locked = ref(false);

const loadWorkTypes = async () => {
  workTypeId.value = null;
  rows.value = [];
  const res: any = await worktypeApi.listAll({ status: '0' });
  workTypes.value = res.data;
};
const loadStudents = async () => {
  if (!courseId.value || !workTypeId.value) return;
  loading.value = true;
  try {
    const res: any = await scoreOpsApi.teacherStudents(courseId.value, workTypeId.value);
    rows.value = res.data;
    locked.value = rows.value.length > 0 && rows.value.every((r: any) => r.isReadonly);
  } finally {
    loading.value = false;
  }
};
const save = async () => {
  const details = rows.value.filter((r: any) => r.fraction != null || r.comment).map((r: any) => ({
    studentId: r.studentId, fraction: r.fraction, comment: r.comment
  }));
  const res: any = await scoreOpsApi.saveDetails(courseId.value, workTypeId.value, details);
  ElMessage.success(res.msg || '保存成功');
  loadStudents();
};
const toggleLock = () => {
  ElMessageBox.confirm(locked.value ? '解锁后教师可修改明细分' : '锁定后教师不可再修改，确认锁定？', '提示', { type: 'warning' }).then(async () => {
    const res: any = await scoreOpsApi.lockDetails(courseId.value, !locked.value);
    ElMessage.success(res.msg || '操作成功');
    loadStudents();
  });
};
onMounted(async () => {
  const res: any = await courseApi.listAll({ status: '0' });
  courses.value = res.data;
});
</script>
