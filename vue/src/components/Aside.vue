<template>
  <el-menu :default-openeds="['1', '3']" style="min-height: 100%; overflow-x: hidden"
           background-color="rgb(48,65,86)"
           text-color="#fff"
           active-text-color="#ffd04b"
           :collapse-transition="false"
           :collapse="isCollapse"
            router
           @select="handleSelect">
    <div style ="color:white; height:60px; line-height:60px; text-align: center">
      <img src="../assets/logo.png" style="width: 20px;position: relative; top:5px; margin-right: 5px">
      <b style ="color:white" v-show="logoTextShow">后台管理系统</b>
    </div>

    <div v-for="item in menuItems"  v-if="!item.pid" :key="item.id">
      <div v-if="item.path">
        <el-menu-item :index="item.path">
          <i :class="item.icon"></i>
          <span slot="title">{{ item.name }}</span>
        </el-menu-item>
      </div>

      <div v-else-if="item.children">
        <el-submenu :index="item.id.toString()">

          <template slot="title">
            <i :class="item.icon"></i>
            <span slot="title">{{ item.name }}</span>
          </template>

          <div v-for="subItem in item.children" :key="subItem.id">
            <el-menu-item :index="subItem.path">
              <i :class="subItem.icon"></i>
              <span slot="title">{{ subItem.name }}</span>
            </el-menu-item>
          </div>

        </el-submenu>
      </div>
    </div>


<!--    不完善的动态菜单获取-->
<!--    <el-menu-item index="/">-->
<!--      <i class="el-icon-house"></i>         &lt;!&ndash;删掉template用以显示主页图标 &ndash;&gt;-->
<!--      <span  slot="title">主页</span>-->
<!--    </el-menu-item>-->

<!--    <el-submenu index="2">-->

<!--      <template slot="title">-->
<!--        <i class="el-icon-menu"></i>-->
<!--        <span slot="title">系统管理</span>-->
<!--      </template>-->

<!--      <template>-->
<!--        <ul>-->
<!--          <li v-for="item in menuItems" :key="item.id">-->
<!--            <el-menu-item :index="item.path">-->
<!--              <i :class="item.icon"></i>-->
<!--              <span slot="title">{{ item.title }}</span>-->
<!--            </el-menu-item>-->
<!--          </li>-->
<!--        </ul>-->
<!--      </template>-->

<!--    </el-submenu>-->


<!--    写死的菜单栏-->
<!--    <el-menu-item index="/">-->
<!--        <i class="el-icon-house"></i>         &lt;!&ndash;删掉template用以显示主页图标 &ndash;&gt;-->
<!--        <span  slot="title">主页</span>-->
<!--    </el-menu-item>-->

<!--    <el-submenu index="2">-->

<!--      <template slot="title">-->
<!--        <i class="el-icon-menu"></i>-->
<!--        <span slot="title">系统管理</span>-->
<!--      </template>-->

<!--      <el-menu-item index="/user">-->
<!--        <i class="el-icon-s-custom"></i>-->
<!--        <span slot="title">用户管理</span>-->
<!--      </el-menu-item>-->

<!--      <el-menu-item index="/role">-->
<!--        <i class="el-icon-s-custom"></i>-->
<!--        <span slot="title">角色管理</span>-->
<!--      </el-menu-item>-->

<!--      <el-menu-item index="/file">-->
<!--        <i class="el-icon-document"></i>-->
<!--        <span slot="title">文件管理</span>-->
<!--      </el-menu-item>-->

<!--      <el-menu-item index="/menu">-->
<!--        <i class="el-icon-s-custom"></i>-->
<!--        <span slot="title">菜单管理</span>-->
<!--      </el-menu-item>-->

<!--    </el-submenu>-->

  </el-menu>
</template>

<script>
export default {
  name: "Aside",

  data() {
    return {
        menuItems: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).menus : []
     // menuItems:[]
    }
  },

  props: {
    isCollapse:Boolean,
    logoTextShow:Boolean
  },
  methods:{
    handleSelect(index){
      console.log(index)
      console.log(this.$router.options.routes)
    },

    // load() {
    //   this.request.get("/menu/",{
    //     params:{
    //       name:''
    //     }
    //   })
    //       .then(res =>{
    //         this.menuItems = res.data
    //       })
    // },

  }
}
</script>

<style scoped>

</style>