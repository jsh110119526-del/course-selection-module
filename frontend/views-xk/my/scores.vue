<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header><span>我的成绩（已公布）</span></template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="课程名称" prop="courseName" />
        <el-table-column label="汇总分" prop="totalFraction" width="100" align="center" />
        <el-table-column label="最终成绩" prop="finalFraction" width="110" align="center" />
        <el-table-column label="补考成绩" prop="makeupFraction" width="110" align="center" />
        <el-table-column label="发布时间" width="180" align="center">
          <template #default="scope"><span>{{ (scope.row.calcTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="myScores" lang="ts">
import { studentApi } from '@/api/xk';
const rows = ref<any[]>([]);
const loading = ref(true);
onMounted(async () => {
  const res: any = await studentApi.myScores();
  rows.value = res.data;
  loading.value = false;
});
</script>
