<template>
  <el-card style="width:500px; margin: auto; ">
    <el-form :data="form" label-width="80px" size="samll" >

      <el-upload
          class="avatar-uploader"
          action="http://localhost:9090/file/upload"
          :show-file-list="false"
          :on-success="handleAvatarSuccess"
          :before-upload="beforeAvatarUpload">

        <img  v-if="form.avatarUrl" :src="form.avatarUrl" class="avatar">
        <i v-else class="el-icon-plus avatar-uploader-icon"></i>

      </el-upload>


      <el-form-item label="用户名" >
        <el-input v-model="form.username" disabled autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="昵称" >
        <el-input v-model="form.nickname" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="邮箱" >
        <el-input v-model="form.email" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="电话" >
        <el-input v-model="form.phone" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="地址" >
        <el-input type="textarea" v-model="form.address" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="save">确 定</el-button>
      </el-form-item>

    </el-form>

  </el-card>

</template>

<script>


export default {
  name: "Person",
  data(){
    return{
      form:{},
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },

  created() {
    this.getUser()

  },
  // mounted() {
  //   console.log(user.username)
  // },
  methods:{
    save(){
      this.request.post("/user",this.form).then(res=> {
        if(res) {
          this.$message.success(("保存成功"))


          //触发父级更新User的方法
          this.$emit("refreshUser");

          //更新浏览器的用户信息
          // this.getUser().then(res=>{
          //   res.token = JSON.parse(localStorage.getItem("user")).token
          //   localStorage.setItem("user",JSON.stringify(res))
          // })

        }else{
          this.$message.error("保存失败")
        }
      })
    },
    async getUser(){
      let res = await this.request.get("/user/username?",{
        params:{
          username:this.user.username
        }
      })
      this.form = res
      return res
    },
    handleAvatarSuccess(res) {                 //头像上传
      this.form.avatarUrl = res
    },
    beforeAvatarUpload(file) {                     //头像上查限制只能是jpg,头像图片大小不能超过2M
      const isJPG = file.type === 'image/jpeg';
      const isLt2M = file.size / 1024 / 1024 < 2;

      if (!isJPG) {
        this.$message.error('上传头像图片只能是 JPG 格式!');
      }
      if (!isLt2M) {
        this.$message.error('上传头像图片大小不能超过 2MB!');
      }
      return isJPG && isLt2M;
    },
    // setUserId(userId) {
    //   localStorage.setItem('username', )
    // }

  }

}
</script>

<style scoped>

.avatar-uploader{
  text-align: center;

}

.avatar-uploader .el-upload{
  border: 1px dashed #d9d9d9;
  width: 158px;
  height: 158px;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
}
.avatar-uploader :hover {
  border-color: #409EFF;
}
.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 158px;
  height: 158px;
  line-height: 158px;
  text-align: center;
}
.avatar {
  width: 158px;
  height: 158px;
  display: block;
}

</style>