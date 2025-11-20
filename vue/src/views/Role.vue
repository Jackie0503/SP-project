<template>
  <div>

    <div style="padding-top:10px">
      <el-input style="width:200px" placeholder="请输入名称" suffix-icon="el-icon-search" v-model="name"></el-input>
<!--      <el-input style="width:200px" placeholder="请输入邮箱" suffix-icon="el-icon-message" v-model="email"></el-input>-->
<!--      <el-input style="width:200px" placeholder="请输入地址" suffix-icon="el-icon-position" v-model="address"></el-input>-->
      <el-button class="ml-5" type="primary" @click = "load">搜索</el-button>
      <el-button  type="warning" @click = "reset">重置</el-button>
    </div>

    <div style="margin:10px 0">
      <el-button type="primary" @click="handleAdd">新增<i class="el-icon-circle-plus-outline"></i></el-button>
      <el-button type="danger" @click="delBatch">批量删除<i class="el-icon-remove-outline"></i></el-button>
    </div>
    <el-table :data="tableData" border stripe @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55"></el-table-column>
      <el-table-column prop="id" label="ID" width="80">
      </el-table-column>
      <el-table-column prop="name" label="名称">
      </el-table-column>
      <el-table-column prop="description" label="描述">
      </el-table-column>

      <el-table-column label="操作" width="350" align="center">
        <template slot-scope="scope">
          <el-button type="info" @click="selectMenu(scope.row.id)">菜单分配<i class="el-icon-menu"></i></el-button>
          <el-button type="success" @click="handleEdit(scope.row)">角色信息<i class="el-icon-edit"></i></el-button>
          <el-popconfirm
              class="ml-5"
              confirm-button-text='确定'
              cancel-button-text='我再想想'
              icon="el-icon-info"
              icon-color="red"
              title="您确定删除吗？"
              @confirm="del(scope.row.id)"
          >
            <el-button type="danger" slot="reference">删除<i class="el-icon-remove-outline"></i></el-button>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
    <div style="padding: 10px 0">
      <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page ="pageNum"
          :page-sizes="[2, 5, 10, 20]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total">
      </el-pagination>
    </div>

    <el-dialog title="角色信息" :visible.sync="dialogFormVisible" width="30%" >
      <el-form label-width="80px" size="small">
        <el-form-item label="名称">
          <el-input   v-model="form.name" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="描述">
          <el-input   v-model="form.description" autocomplete="off"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveRoleMenu()">确 定</el-button>
      </div>
    </el-dialog>


    <el-dialog title="菜单分配" :visible.sync="menuDialogVis" width="30%" >
    <el-tree
        ref="tree"
        :data="menuData"
        show-checkbox
        node-key="id"
        :default-expanded-keys="expands"
        :default-checked-keys="checks"
        :props="defaultProps"
        :check-strictly="isCheckStrictly">           <!--一二级菜单严格分离，点二级菜单的时候不会把一级菜单也自动选上: :check-strictly="true"-->
      <!--  @check-change="handleCheckChange"-->
      <span class="custom-tree-node" slot-scope="{ node , data}">
          <span><i :class="data.icon"></i>{{data.name}}</span>
      </span>
    </el-tree>
    <div slot="footer" class="dialog-footer">
      <el-button @click="menuDialogVis = false">取 消</el-button>
      <el-button type="primary" @click="saveRoleMenu()">确 定</el-button>
    </div>
  </el-dialog>


  </div>

</template>

<script>
import {setRoutes} from "@/router";

export default {
  name: "Role",
  data(){
    return{
      tableData: [],
      total: 0,
      pageNum : 1,
      pageSize : 10,
      msg:"hello jack",
      name:"",
      form:{},
      menuDialogVis:false,
      dialogFormVisible:false,
      multipleSelection: [],
      menuData:[],
      defaultProps: {
        label: 'name',
      },
      expands:[],
      checks:[],
      id:"",
      isCheckStrictly:false
    }
  },

  created(){
    //请求分页查询数据
    this.load()
  },

  methods: {
    load() {
      this.request.get("/role/page?",{
        params:{
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          name: this.name
        }
      })
          .then(res =>{
            console.log(res)

            this.tableData = res.records
            this.total = res.total
          })
    },
    save(){
      this.request.post("/role/Role0Menu/${this.id}",this.checks).then(res=> {
        if(res) {
          this.$message.success(("用户名下的菜单信息修改成功"))
          this.menuDialogVis = false
          this.load()
        }else{
          this.$message.error("保存失败")
        }
      })
    },
    saveRoleMenu() {
    if (this.$refs.tree) {
      const keys = this.$refs.tree.getCheckedKeys().concat(this.$refs.tree.getHalfCheckedKeys());

      this.request.post(`/role/Role0Menu/${this.id}`, keys).then(()=>{
        const roleName = JSON.parse(localStorage.getItem('user')).role

        this.setUserMenus(roleName)
      }) // 添加await处理

          // .then(() => {
          //   setRoutes();
          //   this.$router.push('/');
          // });
      setRoutes();
      this.$router.push('/');
    } else {
      console.error("树控件未正确初始化");
    }
  },

      setUserMenus(roleName) {
      try {
       this.request.get("/role/flag",{ params: {flag: roleName} } ).then(roleId =>{
         this.request.get("/role/query", { params: { roleId: roleId } }).then(menuIds =>{
           this.request.post("/menu/ids",menuIds).then( menuRes =>{
             this.request.post("/menu/sethierarchical",menuRes).then(hierMenu=>{
               const user = JSON.parse(localStorage.getItem('user'))
               user.menus = hierMenu
               localStorage.setItem('user', JSON.stringify(user))
             })
           })} )
       })
      } catch (error) {
        console.error('获取菜单失败:', error)
        throw error
      }
    },

    handleAdd(){
      this.menuDialogVis = true
      this.form = {}
    },
    handleEdit(row){
      this.form = row
      this.dialogFormVisible = true
      //this.form = JSON.parse(JSON.stringify(row))   //可以解决编辑未确认就改变的问题
      this.form = Object.assign({},row)             //同上，可以解决编辑未确认就改变的问题
    },
    del(id){
      this.request.delete("/role/"+ id).then(res => {
        if(res) {
          this.$message.success(("删除成功"))
          this.load()
        }else{
          this.$message.error("删除失败")
        }

      })
    },
    handleSelectionChange(val){
      console.log(val)
      this.multipleSelection = val
    },
    delBatch(){
      let ids = this.multipleSelection.map(v => v.id)  // [{}, {}, {}] [1,2,3]
      this.request.delete("/role/del/batch",{data:ids}).then(res => {
        if(res) {
          this.$message.success(("批量删除成功"))
          this.load()
        }else{
          this.$message.error("批量删除失败")
        }
      })
    },
    reset(){
      this.name=""
      this.load()
    },
    handleSizeChange(pageSize) {
      console.log(pageSize)
      this.pageSize = pageSize
      this.load()
    },
    handleCurrentChange(pageNum) {
      console.log(pageNum)
      this.pageNum = pageNum
      this.load()
    },
    selectMenu(roleId){

      if (this.$refs.tree) {
        this.$refs.tree.setCheckedKeys([])
      }

      this.menuDialogVis = true

      //请求菜单数据
      this.request.get("/menu/")
          .then(res =>{
            this.menuData = res.data  //menuData是由List<Menu>转成的jason数据  (res.data是List<Menu>)
            //把后台返回的菜单数据处理成 id数组
            this.expands = this.menuData.map(v => v.id)
            this.checks =[]
          })

      this.request.get("/role/query",{
        params:{
          roleId : roleId,
        }
      })
          .then(res=>{
            this.id = roleId
            this.isCheckStrictly = true

            this.$nextTick(() => {
              // 设置精确选中的节点
              this.$refs.tree.setCheckedKeys(res)
              // 等待渲染完成后再恢复关联
              this.$nextTick(() => {
                this.isCheckStrictly = false
              })
            })


          })

    }
  }
}
</script>
// saveRoleMenu(){
//   if (this.$refs.tree) { // 增加非空判断
//     const keys = this.$refs.tree.getCheckedKeys().
//       concat(this.$refs.tree.getHalfCheckedKeys());   //包含选中和半选中的节点,该方法适用于非严格模式（check-strictly=false）的树形结构
// this.request.post(`/role/Role0Menu/`+this.id, keys).then(res =>{
//   if(res){
//     this.$message.success("绑定成功")
//     this.menuDialogVis = false
//     //const  menus =JSON.parse(localStorage.getItem("user")).menus
//
//     this.request.get("/role/query",{
//       params:{
//         roleId : JSON.parse(localStorage.getItem("user")).id
//       }
//     })
//         .then(res=>{
//           this.request.get("/menu/ids",{
//             params:{
//               ids : res
//             }
//           })
//               .then(res=>{
//                 const userString = localStorage.getItem('user');
//                 const user = JSON.parse(userString);
//                 user.menus = res;
//                 const updatedUserString = JSON.stringify(user);
//                 localStorage.setItem('user', updatedUserString);
//               })
//           setRoutes()
//           this.$router.push("/");
//         })
//
//   } else{
//     this.$message.error("系统错误")
//   }
// })


//     this.request.post(`/role/Role0Menu/${this.id}`, keys)
//         .then(res => {
//           if (res) {
//             this.$message.success('绑定成功');
//             this.menuDialogVis = false;
//             this.getUserMenus(JSON.parse(localStorage.getItem('user')).id)
//                   .then(() => {
//                     setRoutes();
//                     this.$router.push('/');
//                   });
//           } else {
//             this.$message.error(res.msg || '系统错误');
//           }
//         }).catch(error => {     console.error('绑定失败:', error);     this.$message.error('请求异常，请重试');   });
//   } else {
//     console.error("树控件未正确初始化");
//   }
// },
// async getUserMenus(roleId) {   try {
//   const roleRes =  await this.request.get('/role/query', {
//     params: { roleId }
//   })
//   const menuRes = await this.request.get('/menu/ids', {
//     params: { ids: roleRes }
//   });
//   const user = JSON.parse(localStorage.getItem('user') || '{}');
//   user.menus = menuRes;
//   localStorage.setItem('user', JSON.stringify(user));
// } catch (error) {
//   throw new Error('获取菜单失败');
// } },


