<template>
  <div class="p-2">
    <el-card shadow="hover">
      <template #header>
        <div style="display:flex;justify-content:space-between;align-items:center">
          <span>我的消息</span>
          <el-button size="small" type="primary" plain @click="readAll">全部已读</el-button>
        </div>
      </template>
      <el-table v-loading="loading" border :data="rows">
        <el-table-column label="标题" prop="title" width="220" />
        <el-table-column label="内容" prop="content" :show-overflow-tooltip="true" />
        <el-table-column label="发送时间" width="180" align="center">
          <template #default="scope"><span>{{ (scope.row.sendTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup name="myMessages" lang="ts">
import { interactApi } from '@/api/xk';
const rows = ref<any[]>([]);
const loading = ref(true);
const load = async () => {
  const res: any = await interactApi.myMessages();
  rows.value = res.data;
  loading.value = false;
};
const readAll = () => { interactApi.markRead().then(() => { ElMessage.success('已全部标记已读'); }); };
onMounted(load);
</script>
