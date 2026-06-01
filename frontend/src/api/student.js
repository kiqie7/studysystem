import request from "@/utils/request";

//条件分页查询学员
export const queryPageApi = (name, degree, clazzId, page, pageSize) =>
  request.get(`/students?name=${name || ''}&degree=${degree || ''}&clazzId=${clazzId || ''}&page=${page}&pageSize=${pageSize}`);

//新增学员
export const addApi = (student) => request.post('/students', student);

//根据ID查询
export const queryByIdApi = (id) => request.get(`/students/${id}`);

//修改学员
export const updateApi = (student) => request.put('/students', student);

//批量删除
export const deleteByIdsApi = (ids) => request.delete(`/students/${ids}`);

//违纪处理
export const violationApi = (id, score) => request.put(`/students/violation/${id}/${score}`);
