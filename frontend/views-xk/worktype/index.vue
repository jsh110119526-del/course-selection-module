<template>
  <div class="p-2">
    <el-card shadow="hover">
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5"><el-button type="primary" plain icon="Plus" @click="handleAdd()">新增工种</el-button></el-col>
        <el-col :span="1.5"><el-button type="warning" plain icon="Promotion" @click="pushOpen = true">推送到学期</el-button></el-col>
      </el-row>

      <el-table v-loading="loading" border :data="tree" row-key="workTypeId" default-expand-all>
        <el-table-column label="工种名称" prop="workName" />
        <el-table-column label="排序" prop="sortOrder" width="80" align="center" />
        <el-table-column label="状态" prop="status" width="90" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.status === '0' ? 'success' : 'info'">{{ scope.row.status === '0' ? '启用' : '停用' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220" align="center">
          <template #default="scope">
            <el-button link type="primary" icon="Plus" @click="handleAdd(scope.row)">新增子项</el-button>
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)">修改</el-button>
            <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="title" v-model="open" width="520px" append-to-body>
      <el-form ref="formRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="父工种">
          <el-tree-select
            v-model="form.parentId"
            :data="parentOptions"
            :props="{ label: 'workName', value: 'workTypeId' }"
            check-strictly
            clearable
            placeholder="不选则为根节点"
          />
        </el-form-item>
        <el-form-item label="工种名称" prop="workName">
          <el-input v-model="form.workName" placeholder="请输入工种名称" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sortOrder" :min="0" controls-position="right" />
        </el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio value="0">启用</el-radio>
            <el-radio value="1">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="open = false">取 消</el-button>
      </template>
    </el-dialog>

    <el-dialog title="推送工种到学期" v-model="pushOpen" width="500px" append-to-body>
      <el-form label-width="90px">
        <el-form-item label="目标学期">
          <el-select v-model="pushSemester" filterable>
            <el-option v-for="s in semesters" :key="s.semesterId" :label="s.semesterName" :value="s.semesterId" />
          </el-select>
        </el-form-item>
        <el-form-item label="选择工种">
          <el-tree
            ref="pushTreeRef"
            :data="tree"
            show-checkbox
            node-key="workTypeId"
            :props="{ label: 'workName', children: 'children' }"
            default-expand-all
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button type="primary" @click="doPush">推 送</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="worktype" lang="ts">
import { worktypeApi, semesterApi, baseApi } from '@/api/xk';

const tree = ref<any[]>([]);
const semesters = ref<any[]>([]);
const loading = ref(true);
const title = ref('');
const open = ref(false);
const pushOpen = ref(false);
const pushSemester = ref<any>(null);
const pushTreeRef = ref<any>();
const formRef = ref<any>();

const initForm = { workTypeId: undefined, parentId: undefined, workName: '', sortOrder: 0, status: '0' };
const data = reactive({
  form: { ...initForm },
  rules: { workName: [{ required: true, message: '工种名称不能为空', trigger: 'blur' }] }
});
const { form, rules } = toRefs(data);

const parentOptions = computed(() => {
  const clone = (nodes: any[]): any[] => nodes.map((n) => ({ ...n, children: n.children ? clone(n.children) : undefined }));
  return [{ workTypeId: 0, workName: '根节点', children: clone(tree.value) }];
});

const getTree = async () => {
  loading.value = true;
  const res: any = await baseApi.worktypeTree({ status: undefined });
  tree.value = res.data;
  loading.value = false;
};
const handleAdd = (row?: any) => {
  form.value = { ...initForm, parentId: row ? row.workTypeId : 0 };
  open.value = true;
  title.value = '新增工种';
};
const handleUpdate = (row: any) => {
  form.value = { workTypeId: row.workTypeId, parentId: row.parentId, workName: row.workName, sortOrder: row.sortOrder, status: row.status };
  open.value = true;
  title.value = '修改工种';
};
const submitForm = () => {
  (formRef.value as any)?.validate((valid: boolean) => {
    if (valid) {
      if (form.value.workTypeId != null) {
        worktypeApi.edit(form.value).then(() => { ElMessage.success('修改成功'); open.value = false; getTree(); });
      } else {
        worktypeApi.add(form.value).then(() => { ElMessage.success('新增成功'); open.value = false; getTree(); });
      }
    }
  });
};
const handleDelete = (row: any) => {
  ElMessageBox.confirm(`确认删除工种「${row.workName}」？`, '提示', { type: 'warning' }).then(() => {
    worktypeApi.del(row.workTypeId).then(() => { ElMessage.success('删除成功'); getTree(); });
  });
};
const doPush = () => {
  if (!pushSemester.value) return ElMessage.warning('请选择学期');
  const checked = pushTreeRef.value.getCheckedKeys().filter((k: any) => k !== 0);
  if (!checked.length) return ElMessage.warning('请勾选要推送的工种');
  baseApi.pushToSemester(pushSemester.value, checked).then((res: any) => {
    ElMessage.success(res.msg || '推送完成');
    pushOpen.value = false;
  });
};
onMounted(() => {
  getTree();
  semesterApi.listAll().then((res: any) => { semesters.value = res.data; });
});
</script>
