<template>
  <div style=" font-size: 12px; line-height: 60px; display: flex">
    <div style="flex: 1; font-size: 20px">
      <span :class="collapseBtnClass" style="cursor: pointer" @click="collapse"></span>

      <el-breadcrumb separator="/"  style=" display:  inline-block; margin-left: 10px">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>{{currentPathName}}</el-breadcrumb-item>
      </el-breadcrumb>

    </div>
    <el-dropdown style =" display: flex; cursor: pointer">    <!--父级div大小由子级div大小决定，可以用1.display:inline-block或者 flex 2.
                                                                  height:auto-->
      <div style="display:inline-block">
        <img :src="user.avatarUrl"
        alt="" style="width:30px; border-radius: 50%; position:relative; top: 10px; right:5px">
        <span>{{user.nickname}}</span>
        <i class="el-icon-arrow-down" style="margin-left: 5px"></i>
      </div>

      <el-dropdown-menu slot="dropdown" style="width:100px; text-align:center">

        <el-dropdown-item style="font-size:14px; padding: 5px 0">
          <span @click="$router.push('/person')">个人信息</span>   <!-- 使用router-link+to之后字体下面有横线，使用span+click之后正常 ???-->
        </el-dropdown-item>
        <el-dropdown-item style="font-size:14px;padding: 5px 0">
          <span style="text-decoration: none" @click="logout">退出</span>
        </el-dropdown-item>

      </el-dropdown-menu>
    </el-dropdown>
  </div>

</template>

<script>
export default {
  name: "Header",
  props: {
    collapseBtnClass:String,
    collapse:Function,
    user: Object
  },
  watch: {    //监听路由变化
    '$route' : function(){
      this.currentPathName = localStorage.getItem("currentPathName")   //取出route里面设置的当前路由信息
    }
  },
  data(){
    return {
      currentPathName:"",
      //user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {}
    }
  },
  methods:{
    logout(){
      this.$router.push("/login")
      localStorage.removeItem("user")
      this.$message.success("退出成功")
    }
  }
}
</script>

<style scoped>

</style>