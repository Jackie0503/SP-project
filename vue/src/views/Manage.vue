<template>
  <el-container style="min-height: 100vh;">
    <el-aside width="sideWidth +'px'" style="background-color: rgb(238, 241, 246); box-shadow: 2px 0 6px rgb(0 21 41 /35%)">
      <Aside :isCollapse="isCollapse" :logoTextShow="logoTextShow" />
    </el-aside>

    <el-container>
      <el-header style=" border-bottom: 1px solid #ccc; ">
        <Header :collapseBtnClass="collapseBtnClass" :collapse="collapse" :user="user"/>
      </el-header>

      <el-main>
         <!-- 当前页面的子路由会在<router-view/>中展示 -->
        <router-view @refreshUser="getUser"/>
      </el-main>


    </el-container>
  </el-container>
</template>



<script>
// @ is an alias to /src
import HelloWorld from '@/components/HelloWorld.vue'
import Aside from "@/components/Aside.vue";
import Header from "@/components/Header.vue";

export default {
  name: 'HomeView',

  data(){
    return{
      collapseBtnClass: 'el-icon-s-fold',
      isCollapse: false,
      sideWidth :200,
      logoTextShow :true,
      user : {},

    }
  },

  components:{
    Aside,
    Header
  },
  created() {
    //从后台获取最新的User
    this.getUser()

  },
  methods:{
    collapse(){ //点击收缩按钮触发
      this.isCollapse = !this.isCollapse
      if(this.isCollapse){
        this.sideWidth = 60
        this.collapseBtnClass = 'el-icon-s-unfold'
        this.logoTextShow =false
      } else {
        this.collapseBtnClass ='el-icon-s-fold'
        this.logoTextShow = true
      }
    },
    getUser() {
      let username = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).username :""
      if(username){  //从后台获取User数据
        this.request.get("/user/username?",{
          params:{
            username: username
          }
        }).then(res => {
          //拿到重新赋值后台的最新User数据
          this.user = res
        })
      }
    },

  }


  // head() {
  //   return {
  //     title: '',
  //     meta: [
  //       {name:'referrer', content: 'no-referrer'}
  //       // 其他 meta 标签
  //     ],
  //     // 其他 head 标签内容
  //   };
  // },


}

</script>

