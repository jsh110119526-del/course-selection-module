<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><span>可报名选修课（报名窗口内）</span></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="课程名称" prop="courseName" />
        <el-table-column label="学分" prop="credit" width="80" align="center" />
        <el-table-column label="学时" prop="totalHours" width="80" align="center" />
        <el-table-column label="名额" width="100" align="center">
          <template #default="scope">{{ scope.row.capacity ?? '不限' }}</template>
        </el-table-column>
        <el-table-column label="报名时间" width="320" align="center">
          <template #default="scope">
            <span>{{ (scope.row.signStartTime || '').slice(0, 16).replace('T', ' ') }} ~ {{ (scope.row.signEndTime || '').slice(0, 16).replace('T', ' ') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="110" align="center">
          <template #default="scope">
            <el-button type="primary" size="small" @click="doSign(scope.row)">报 名</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="electives" lang="ts">
import { studentApi } from '@/api/xk';
const rows = ref<any[]>([]);
const loading = ref(true);
const doSign = (row: any) => {
  ElMessageBox.confirm('确认报名「' + row.courseName + '」？', '提示', { type: 'warning' }).then(() => {
    studentApi.sign(row.courseId).then(() => {
      ElMessage.success('报名成功');
      rows.value = rows.value.filter((r: any) => r.courseId !== row.courseId);
    });
  });
};
onMounted(async () => {
  const res: any = await studentApi.electives();
  rows.value = res.data;
  loading.value = false;
});
</script>
