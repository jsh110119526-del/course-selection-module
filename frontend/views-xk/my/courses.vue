<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><span>我的课程（分配 + 自选）</span></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="课程名称" prop="courseName" />
        <el-table-column label="性质" width="130" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.courseNature === '1' ? 'primary' : 'warning'">{{ scope.row.courseNature === '1' ? '必修' : '选修' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="学分" prop="credit" width="80" align="center" />
        <el-table-column label="学时" prop="totalHours" width="80" align="center" />
        <el-table-column label="简介" prop="description" :show-overflow-tooltip="true" />
        <el-table-column label="训练状态" width="100" align="center">
          <template #default="scope">
            <el-tag :type="['info','primary','success'][+(scope.row.customer?.status || 0)]">{{ ['待训','在训','已完成'][+(scope.row.customer?.status || 0)] }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="myCourses" lang="ts">
import { studentApi } from '@/api/xk';
const rows = ref<any[]>([]);
const loading = ref(true);
onMounted(async () => {
  const res: any = await studentApi.myCourses();
  rows.value = res.data;
  loading.value = false;
});
</script>
