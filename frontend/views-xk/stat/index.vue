<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb8">
      <el-form :inline="true">
        <el-form-item label="课程">
          <el-select v-model="courseId" filterable placeholder="选择课程" style="width: 260px">
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="DataAnalysis" :disabled="!courseId" @click="loadStat">统计</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-row :gutter="12" class="mb8">
      <el-col :span="6"><el-card shadow="hover"><el-statistic title="公布人数" :value="stat.count" /></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><el-statistic title="平均分" :value="stat.avg" :precision="2" /></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><el-statistic title="最高分" :value="stat.max" :precision="1" /></el-card></el-col>
      <el-col :span="6"><el-card shadow="hover"><el-statistic title="最低分" :value="stat.min" :precision="1" /></el-card></el-col>
    </el-row>

    <el-card shadow="hover" class="mb8">
      <template #header><span>各工种明细分均分</span></template>
      <el-table border :data="stat.workTypes || []">
        <el-table-column label="工种ID" prop="workTypeId" width="200" align="center" />
        <el-table-column label="明细条数" prop="cnt" width="120" align="center" />
        <el-table-column label="均分" prop="avgFraction" align="center" />
      </el-table>
    </el-card>

    <el-card shadow="hover">
      <template #header><span>教师维度（明细录入均分）</span></template>
      <el-table border :data="teacherRows">
        <el-table-column label="教师ID" prop="teacherId" width="200" align="center" />
        <el-table-column label="录入条数" prop="cnt" width="120" align="center" />
        <el-table-column label="均分" prop="avgFraction" align="center" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="stat" lang="ts">
import { courseApi, scoreOpsApi } from '@/api/xk';

const courses = ref<any[]>([]);
const courseId = ref<any>(null);
const stat = ref<any>({});
const teacherRows = ref<any[]>([]);

const loadStat = async () => {
  const res: any = await scoreOpsApi.courseStat(courseId.value);
  stat.value = res.data || {};
  const t: any = await scoreOpsApi.teacherStat(courseId.value);
  teacherRows.value = t.data || [];
};
onMounted(async () => {
  const res: any = await courseApi.listAll();
  courses.value = res.data;
});
</script>
