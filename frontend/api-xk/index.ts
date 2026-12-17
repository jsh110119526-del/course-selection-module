import type { PageResult } from '@/api/types';
import type { AxiosPromise } from '@/utils/api-types';
import request from '@/utils/request';

/* ============ 通用 CRUD 生成器（对应后端标准控制器） ============ */
type Q = Record<string, any>;
type D = Record<string, any>;

function crud(base: string, idField: string) {
  return {
    list: (query?: Q): AxiosPromise<PageResult<any>> => request({ url: `${base}/list`, method: 'get', params: query }),
    listAll: (query?: Q): AxiosPromise<any[]> => request({ url: `${base}/listAll`, method: 'get', params: query }),
    get: (id: string | number): AxiosPromise<any> => request({ url: `${base}/${id}`, method: 'get' }),
    add: (data: D) => request({ url: base, method: 'post', data }),
    edit: (data: D) => request({ url: base, method: 'put', data }),
    del: (ids: string) => request({ url: `${base}/${ids}`, method: 'delete' }),
    export: (base2 = base) => base2
  };
}

/* ============ 基础设置 ============ */
export const semesterApi = crud('/xk/semester', 'semesterId');
export const holidayApi = crud('/xk/holiday', 'holidayId');
export const coursetypeApi = crud('/xk/coursetype', 'courseTypeId');
export const worktypeApi = crud('/xk/worktype', 'workTypeId');
export const semesterWorkTypeApi = crud('/xk/semesterWorkType', 'id');

export const baseApi = {
  setDefault: (semesterId: any) => request({ url: `/xk/base/semester/${semesterId}/default`, method: 'put' }),
  copyConfig: (fromSemesterId: any, toSemesterId: any) =>
    request({ url: '/xk/base/semester/copy', method: 'post', params: { fromSemesterId, toSemesterId } }),
  defaultSemester: (): AxiosPromise<any> => request({ url: '/xk/base/semester/default', method: 'get' }),
  worktypeTree: (params?: Q): AxiosPromise<any[]> => request({ url: '/xk/base/worktype/tree', method: 'get', params }),
  pushToSemester: (semesterId: any, workTypeIds: any[]) =>
    request({ url: '/xk/base/worktype/push', method: 'post', params: { semesterId }, data: workTypeIds }),
  workHourMatrix: (semesterId: any, courseTypeId: any): AxiosPromise<any> =>
    request({ url: '/xk/base/workHour/matrix', method: 'get', params: { semesterId, courseTypeId } }),
  batchSaveWorkHours: (semesterId: any, courseTypeId: any, rows: any[]) =>
    request({ url: '/xk/base/workHour/batch', method: 'post', params: { semesterId, courseTypeId }, data: rows })
};

/* ============ 课程域 ============ */
export const courseApi = crud('/xk/course', 'courseId');
export const cycleApi = crud('/xk/cycle', 'cycleId');
export const groupApi = crud('/xk/group', 'groupId');
export const groupRelationApi = crud('/xk/groupRelation', 'id');
export const coefficientApi = crud('/xk/coefficient', 'id');
export const customerApi = crud('/xk/customer', 'id');
export const dutiesApi = crud('/xk/duties', 'id');
export const dutiesStudentApi = crud('/xk/dutiesStudent', 'id');
export const workCommentApi = crud('/xk/workComment', 'id');

export const opsApi = {
  open: (courseId: any) => request({ url: `/xk/ops/${courseId}/open`, method: 'post' }),
  publish: (courseId: any) => request({ url: `/xk/ops/${courseId}/publish`, method: 'post' }),
  stop: (courseId: any) => request({ url: `/xk/ops/${courseId}/stop`, method: 'post' }),
  importCustomers: (file: File, courseId: any, cycleId?: any, groupId?: any) => {
    const data = new FormData();
    data.append('file', file);
    return request({
      url: '/xk/ops/importCustomers',
      method: 'post',
      params: { courseId, cycleId, groupId },
      data,
      headers: { 'Content-Type': 'multipart/form-data' }
    });
  },
  importCustomersTemplate: () => request({ url: '/xk/ops/importCustomersTemplate', method: 'post', responseType: 'blob' }),
  sign: (courseId: any, userIds: any[]) =>
    request({ url: '/xk/ops/sign', method: 'post', params: { courseId }, data: userIds }),
  batchSaveCycles: (courseId: any, cycles: any[]) =>
    request({ url: `/xk/ops/cycles/${courseId}`, method: 'post', data: cycles }),
  batchSaveCoefficients: (courseId: any, coefficients: any[]) =>
    request({ url: `/xk/ops/coefficients/${courseId}`, method: 'post', data: coefficients }),
  batchSaveGroupRelations: (groupId: any, relations: any[]) =>
    request({ url: `/xk/ops/groupRelations/${groupId}`, method: 'post', data: relations }),
  saveDuties: (courseId: any, workTypeId: any, teacherIds: any[], dutyType = '1') =>
    request({ url: '/xk/ops/duties', method: 'post', params: { courseId, workTypeId, dutyType }, data: teacherIds }),
  assignStudents: (courseId: any, workTypeId: any, teacherId: any, studentIds: any[], groupId?: any) =>
    request({ url: '/xk/ops/dutiesStudents', method: 'post', params: { courseId, workTypeId, teacherId, groupId }, data: studentIds })
};

/* ============ 成绩域 ============ */
export const fractionDetailApi = crud('/xk/fractionDetail', 'id');
export const courseScoreApi = crud('/xk/courseScore', 'id');
export const teacherScoreApi = crud('/xk/teacherScore', 'id');

export const scoreOpsApi = {
  teacherStudents: (courseId: any, workTypeId: any): AxiosPromise<any[]> =>
    request({ url: '/xk/scoreOps/teacherStudents', method: 'get', params: { courseId, workTypeId } }),
  saveDetails: (courseId: any, workTypeId: any, details: any[]) =>
    request({ url: '/xk/scoreOps/details', method: 'post', params: { courseId, workTypeId }, data: details }),
  lockDetails: (courseId: any, readonly: boolean) =>
    request({ url: '/xk/scoreOps/lockDetails', method: 'put', params: { courseId, readonly } }),
  calc: (courseId: any) => request({ url: `/xk/scoreOps/calc/${courseId}`, method: 'post' }),
  standard: (courseId: any, coefficient: any) =>
    request({ url: '/xk/scoreOps/standard', method: 'put', params: { courseId, coefficient } }),
  revise: (scoreId: any, finalFraction: any) =>
    request({ url: '/xk/scoreOps/revise', method: 'put', params: { scoreId, finalFraction } }),
  lockCourse: (courseId: any) => request({ url: `/xk/scoreOps/lock/${courseId}`, method: 'post' }),
  unlockCourse: (courseId: any) => request({ url: `/xk/scoreOps/unlock/${courseId}`, method: 'post' }),
  publish: (courseId: any) => request({ url: `/xk/scoreOps/publish/${courseId}`, method: 'post' }),
  deleteByCourse: (courseId: any) => request({ url: `/xk/scoreOps/course/${courseId}`, method: 'delete' }),
  makeup: (scoreId: any, makeupFraction: any) =>
    request({ url: '/xk/scoreOps/makeup', method: 'put', params: { scoreId, makeupFraction } }),
  delayed: (scoreId: any, delayed: boolean) =>
    request({ url: '/xk/scoreOps/delayed', method: 'put', params: { scoreId, delayed } }),
  importFinal: (file: File, courseId: any) => {
    const data = new FormData();
    data.append('file', file);
    return request({
      url: '/xk/scoreOps/importFinal',
      method: 'post',
      params: { courseId },
      data,
      headers: { 'Content-Type': 'multipart/form-data' }
    });
  },
  importFinalTemplate: () => request({ url: '/xk/scoreOps/importFinalTemplate', method: 'post', responseType: 'blob' }),
  courseStat: (courseId: any): AxiosPromise<any> =>
    request({ url: '/xk/scoreOps/stat/course', method: 'get', params: { courseId } }),
  teacherStat: (courseId?: any): AxiosPromise<any[]> =>
    request({ url: '/xk/scoreOps/stat/teacher', method: 'get', params: { courseId } })
};

/* ============ 统计 / 偏差 ============ */
export const deviationApi = crud('/xk/deviation', 'id');

/* ============ 互动域 ============ */
export const messageApi = crud('/xk/message', 'messageId');
export const leaveApi = crud('/xk/leave', 'leaveId');
export const feedbackApi = crud('/xk/feedback', 'feedbackId');

export const interactApi = {
  send: (objType: string, objId: any, userIds: any[] | undefined, data: any) =>
    request({ url: '/xk/interact/message/send', method: 'post', params: { objType, objId, userIds }, data }),
  myMessages: (): AxiosPromise<any[]> => request({ url: '/xk/interact/message/my', method: 'get' }),
  unreadCount: (): AxiosPromise<number> => request({ url: '/xk/interact/message/unread', method: 'get' }),
  markRead: (messageIds?: any[]) => request({ url: '/xk/interact/message/read', method: 'put', data: messageIds }),
  auditLeave: (leaveId: any, pass: boolean, reply?: string) =>
    request({ url: '/xk/interact/leave/audit', method: 'put', params: { leaveId, pass, reply } }),
  submitLeave: (courseId: any, reason: string, startTime: any, endTime: any) =>
    request({ url: '/xk/interact/leave/submit', method: 'post', params: { courseId, reason, startTime, endTime } })
};

/* ============ 学生端 ============ */
export const studentApi = {
  myCourses: (): AxiosPromise<any[]> => request({ url: '/xk/student/my/courses', method: 'get' }),
  electives: (): AxiosPromise<any[]> => request({ url: '/xk/student/electives', method: 'get' }),
  sign: (courseId: any) => request({ url: `/xk/student/sign/${courseId}`, method: 'post' }),
  myScores: (): AxiosPromise<any[]> => request({ url: '/xk/student/my/scores', method: 'get' }),
  submitTeacherScore: (courseId: any, teacherId: any, score: any, content?: string) =>
    request({ url: '/xk/student/teacherScore', method: 'post', params: { courseId, teacherId, score, content } })
};

/* ============ 用户选择器（师生） ============ */
export function listUsers(query?: Q): AxiosPromise<PageResult<any>> {
  return request({ url: '/system/user/list', method: 'get', params: query });
}
