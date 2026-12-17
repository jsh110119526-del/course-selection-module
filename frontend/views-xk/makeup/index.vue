<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-form :inline="true">
        <el-form-item label="课程">
          <el-select v-model="courseId" filterable placeholder="选择课程" style="width: 260px" @change="loadScores">
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" :disabled="!courseId" @click="loadScores">查询</el-button>
        </el-form-item>
      </el-form>

      <el-alert title="补考成绩独立记录，不覆盖正考成绩；最终成绩低于 60 的行建议标记补考。" type="info" :closable="false" class="mb8" />

      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="学生" prop="studentName" width="140" />
        <el-table-column label="汇总分" prop="totalFraction" width="100" align="center" />
        <el-table-column label="最终成绩" prop="finalFraction" width="100" align="center">
          <template #default="scope">
            <span :style="{ color: scope.row.finalFraction < 60 ? '#f56c6c' : '' }">{{ scope.row.finalFraction ?? '-' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="补考成绩" width="200" align="center">
          <template #default="scope">
            <el-input-number v-model="scope.row.makeupFraction" :min="0" :max="100" :precision="1" controls-position="right" />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="save(scope.row)">保存</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="makeup" lang="ts">
import { courseApi, courseScoreApi, scoreOpsApi } from '@/api/xk';

const courses = ref<any[]>([]);
const courseId = ref<any>(null);
const rows = ref<any[]>([]);
const loading = ref(false);

const loadScores = async () => {
  if (!courseId.value) return;
  loading.value = true;
  try {
    const res: any = await courseScoreApi.listAll({ courseId: courseId.value });
    rows.value = res.data.sort((a: any, b: any) => (a.finalFraction ?? 999) - (b.finalFraction ?? 999));
  } finally {
    loading.value = false;
  }
};
const save = (row: any) => {
  scoreOpsApi.makeup(row.id, row.makeupFraction).then(() => ElMessage.success('补考成绩已保存'));
};
onMounted(async () => {
  const res: any = await courseApi.listAll();
  courses.value = res.data;
});
</script>
