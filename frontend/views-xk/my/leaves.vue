<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb8">
      <template #header><span>提交请假</span></template>
      <el-form :inline="true">
        <el-form-item label="课程">
          <el-select v-model="courseId" filterable placeholder="选择课程" style="width: 240px">
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item label="起止">
          <el-date-picker v-model="range" type="datetimerange" value-format="YYYY-MM-DD HH:mm:ss" />
        </el-form-item>
        <el-form-item label="事由">
          <el-input v-model="reason" style="width: 240px" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submit">提交申请</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    <el-card shadow="hover">
      <template #header><span>我的请假记录</span></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="事由" prop="leaveReason" />
        <el-table-column label="开始" width="170" align="center">
          <template #default="scope"><span>{{ (scope.row.startTime || '').slice(0, 16).replace('T', ' ') }}</span></template>
        </el-table-column>
        <el-table-column label="结束" width="170" align="center">
          <template #default="scope"><span>{{ (scope.row.endTime || '').slice(0, 16).replace('T', ' ') }}</span></template>
        </el-table-column>
        <el-table-column label="状态" width="100" align="center">
          <template #default="scope">
            <el-tag :type="['warning','success','danger'][+(scope.row.status || 0)]">{{ ['待审核','通过','驳回'][+(scope.row.status || 0)] }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="回复" prop="reply" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="myLeaves" lang="ts">
import { interactApi, leaveApi, studentApi } from '@/api/xk';
const courses = ref<any[]>([]);
const rows = ref<any[]>([]);
const courseId = ref<any>(null);
const range = ref<any[]>([]);
const reason = ref('');
const loading = ref(true);
const load = async () => {
  const res: any = await leaveApi.list({ pageNum: 1, pageSize: 50 });
  rows.value = res.data?.rows;
  loading.value = false;
};
const submit = () => {
  if (!courseId.value || !reason.value || !range.value?.length) return ElMessage.warning('请完整填写课程、时间和事由');
  interactApi.submitLeave(courseId.value, reason.value, range.value[0], range.value[1]).then(() => {
    ElMessage.success('已提交，等待审核');
    reason.value = '';
    load();
  });
};
onMounted(async () => {
  load();
  const res: any = await studentApi.myCourses();
  courses.value = res.data;
});
</script>
