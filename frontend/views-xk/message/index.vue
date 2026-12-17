<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5"><el-button type="primary" plain icon="Promotion" @click="openSend">发送消息</el-button></el-col>
      </el-row>
      <el-table v-loading="loading" border :data="list">
        <el-table-column label="对象" width="120" align="center">
          <template #default="scope"><dict-tag :options="xk_message_obj_type" :value="scope.row.objType" /></template>
        </el-table-column>
        <el-table-column label="标题" prop="title" />
        <el-table-column label="内容" prop="content" :show-overflow-tooltip="true" />
        <el-table-column label="发送时间" width="170" align="center">
          <template #default="scope"><span>{{ (scope.row.sendTime || '').slice(0, 19).replace('T', ' ') }}</span></template>
        </el-table-column>
        <el-table-column label="操作" width="100" align="center">
          <template #default="scope">
            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>

    <el-dialog title="发送定向消息" v-model="sendOpen" width="560px" append-to-body>
      <el-form label-width="100px">
        <el-form-item label="发送对象">
          <el-radio-group v-model="objType">
            <el-radio value="1">指定学生</el-radio>
            <el-radio value="2">课程全体</el-radio>
            <el-radio value="3">分组</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="objType === '1'" label="学生ID">
          <el-input v-model="userIdsStr" placeholder="用户ID逗号分隔" />
        </el-form-item>
        <el-form-item v-if="objType === '2'" label="课程">
          <el-select v-model="objId" filterable>
            <el-option v-for="c in courses" :key="c.courseId" :label="c.courseName" :value="c.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="objType === '3'" label="分组">
          <el-input v-model="objId" placeholder="分组ID" />
        </el-form-item>
        <el-form-item label="标题">
          <el-input v-model="title" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="content" type="textarea" :rows="4" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" :loading="sending" @click="doSend">发 送</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="message" lang="ts">
import { messageApi, interactApi, courseApi } from '@/api/xk';
import { useDict } from '@/utils/dict';

const { xk_message_obj_type } = useDict('xk_message_obj_type');

const list = ref<any[]>([]);
const courses = ref<any[]>([]);
const loading = ref(true);
const total = ref(0);
const sendOpen = ref(false);
const sending = ref(false);
const objType = ref('2');
const objId = ref<any>(null);
const userIdsStr = ref('');
const title = ref('');
const content = ref('');
const queryParams = reactive({ pageNum: 1, pageSize: 10 });

const getList = async () => {
  loading.value = true;
  const res: any = await messageApi.list(queryParams);
  list.value = res.data?.rows;
  total.value = res.data?.total;
  loading.value = false;
};
const openSend = () => { sendOpen.value = true; };
const doSend = async () => {
  if (!title.value || !content.value) return ElMessage.warning('请填写标题和内容');
  const userIds = objType.value === '1' ? userIdsStr.value.split(/[,，\s]+/).filter(Boolean).map(Number) : undefined;
  sending.value = true;
  try {
    const res: any = await interactApi.send(objType.value, objId.value, userIds, { title: title.value, content: content.value });
    ElMessage.success(res.msg || '发送成功');
    sendOpen.value = false;
    title.value = '';
    content.value = '';
    getList();
  } finally {
    sending.value = false;
  }
};
const handleDelete = (row: any) => {
  ElMessageBox.confirm('确认删除该消息？', '提示', { type: 'warning' }).then(() => {
    messageApi.del(row.messageId).then(() => { ElMessage.success('删除成功'); getList(); });
  });
};
onMounted(() => {
  getList();
  courseApi.listAll().then((res: any) => { courses.value = res.data; });
});
</script>
