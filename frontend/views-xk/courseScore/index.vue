<template>
  <div class="p-2">
    <el-card shadow="hover" class="mb8">
      <el-form :inline="true">
        <el-form-item label="课程">
          <el-select v-model="courseId" filterable placeholder="选择课程" style="width: 260px" @change="loadScores">
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Histogram" :disabled="!courseId" @click="doCalc">计算汇总</el-button>
          <el-button type="warning" :disabled="!courseId" @click="standardOpen = true">标准化修正</el-button>
          <el-button type="success" :disabled="!courseId" @click="doLock">锁定</el-button>
          <el-button type="success" plain :disabled="!courseId" @click="doUnlock">解锁</el-button>
          <el-button type="danger" :disabled="!courseId" @click="doPublish">公布成绩</el-button>
          <el-button type="info" plain :disabled="!courseId" @click="importOpen = true">导入总评</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card shadow="hover">
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="学生" prop="studentName" width="140" />
        <el-table-column label="汇总分" prop="totalFraction" width="100" align="center" />
        <el-table-column label="标准化系数" prop="standardCoefficient" width="110" align="center" />
        <el-table-column label="最终成绩" width="140" align="center">
          <template #default="scope">
            <span v-if="scope.row.lockStatus !== '1'">{{ scope.row.finalFraction ?? '-' }}</span>
            <el-input-number v-else v-model="scope.row.finalFraction" :min="0" :max="100" :precision="1" size="small" controls-position="right" disabled />
          </template>
        </el-table-column>
        <el-table-column label="补考" width="150" align="center">
          <template #default="scope">
            <el-input-number v-model="scope.row.makeupFraction" :min="0" :max="100" :precision="1" size="small" controls-position="right" @change="saveMakeup(scope.row)" />
          </template>
        </el-table-column>
        <el-table-column label="缓交" width="80" align="center">
          <template #default="scope">
            <el-switch :model-value="scope.row.isDelayed === '1'" @change="toggleDelayed(scope.row)" />
          </template>
        </el-table-column>
        <el-table-column label="锁定" width="80" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.lockStatus === '1' ? 'success' : 'info'">{{ scope.row.lockStatus === '1' ? '已锁' : '未锁' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="公布" width="80" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.publishStatus === '1' ? 'success' : 'info'">{{ scope.row.publishStatus === '1' ? '已公布' : '未公布' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center">
          <template #default="scope">
            <el-button v-if="scope.row.lockStatus !== '1'" link type="primary" icon="Edit" @click="revise(scope.row)">修订</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog title="标准化系数修正" v-model="standardOpen" width="420px" append-to-body>
      <el-form label-width="110px">
        <el-form-item label="标准化系数">
          <el-input-number v-model="standardCoef" :min="0" :max="2" :step="0.05" :precision="2" controls-position="right" />
          <span style="margin-left: 8px; color: #909399">最终 = 汇总 × 系数</span>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="doStandard">应 用</el-button>
      </template>
    </el-dialog>

    <el-dialog title="导入期末总评（Excel）" v-model="importOpen" width="480px" append-to-body>
      <el-form label-width="90px">
        <el-form-item label="模板">
          <el-button type="primary" icon="Download" @click="downloadTpl">下载模板</el-button>
        </el-form-item>
        <el-form-item label="Excel">
          <input ref="fileRef" type="file" accept=".xlsx,.xls" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" :loading="importing" @click="doImport">导 入</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="courseScore" lang="ts">
import { courseApi, courseScoreApi, scoreOpsApi } from '@/api/xk';

const courses = ref<any[]>([]);
const courseId = ref<any>(null);
const rows = ref<any[]>([]);
const loading = ref(false);
const standardOpen = ref(false);
const standardCoef = ref(1);
const importOpen = ref(false);
const importing = ref(false);
const fileRef = ref<any>();

const loadScores = async () => {
  if (!courseId.value) return;
  loading.value = true;
  try {
    const res: any = await courseScoreApi.listAll({ courseId: courseId.value });
    rows.value = res.data;
  } finally {
    loading.value = false;
  }
};
const doCalc = () => {
  ElMessageBox.confirm('按「明细分×工种系数」重新计算全部汇总成绩（导入行不重算）？', '提示', { type: 'warning' }).then(async () => {
    const res: any = await scoreOpsApi.calc(courseId.value);
    ElMessage.success(res.msg || '计算完成');
    loadScores();
  });
};
const doStandard = async () => {
  const res: any = await scoreOpsApi.standard(courseId.value, standardCoef.value);
  ElMessage.success(res.msg || '修正完成');
  standardOpen.value = false;
  loadScores();
};
const doLock = () => {
  ElMessageBox.confirm('锁定后不可再修订/重算，确认锁定全部成绩？', '提示', { type: 'warning' }).then(async () => {
    const res: any = await scoreOpsApi.lockCourse(courseId.value);
    ElMessage.success(res.msg || '锁定完成');
    loadScores();
  });
};
const doUnlock = async () => {
  const res: any = await scoreOpsApi.unlockCourse(courseId.value);
  ElMessage.success(res.msg || '解锁完成');
  loadScores();
};
const doPublish = () => {
  ElMessageBox.confirm('公布后学生端可见最终成绩，确认公布？', '提示', { type: 'warning' }).then(async () => {
    const res: any = await scoreOpsApi.publish(courseId.value);
    ElMessage.success(res.msg || '公布完成');
    loadScores();
  });
};
const revise = (row: any) => {
  ElMessageBox.prompt('请输入修订后的最终成绩', '成绩修订', { inputValue: String(row.finalFraction ?? '') }).then(({ value }) => {
    scoreOpsApi.revise(row.id, value).then(() => { ElMessage.success('修订成功'); loadScores(); });
  });
};
const saveMakeup = (row: any) => {
  if (row.makeupFraction == null) return;
  scoreOpsApi.makeup(row.id, row.makeupFraction).then(() => ElMessage.success('补考成绩已保存'));
};
const toggleDelayed = (row: any) => {
  scoreOpsApi.delayed(row.id, row.isDelayed !== '1').then(() => { ElMessage.success('已更新'); loadScores(); });
};
const downloadTpl = () => { window.open('/xk/scoreOps/importFinalTemplate'); };
const doImport = async () => {
  const file = fileRef.value?.files?.[0];
  if (!file) return ElMessage.warning('请选择文件');
  importing.value = true;
  try {
    const res: any = await scoreOpsApi.importFinal(file, courseId.value);
    ElMessage.success(res.msg || '导入完成');
    importOpen.value = false;
    loadScores();
  } finally {
    importing.value = false;
  }
};
onMounted(async () => {
  const res: any = await courseApi.listAll();
  courses.value = res.data;
});
</script>
