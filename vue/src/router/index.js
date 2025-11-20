import Vue from 'vue'
import VueRouter from 'vue-router'
import HomeView from '../views/Manage.vue'

Vue.use(VueRouter)

const routes = [
  // {
  //   path: '/',
  //   name: 'Manage',
  //   component: () => import( '../views/Manage.vue'),  //Homeview
  //   redirect: "/home",
  //   children: [
  //     {
  //       path: 'home', name: "首页",
  //       component: () => import('../views/Home.vue'),
  //     },
  //     {
  //       path: 'user', name: "用户管理",
  //       component: () => import('../views/User.vue'),
  //     },
  //     {
  //       path: 'test', name: "测试页面",
  //       component: () => import('../views/test.vue')
  //     }
  //   ]
  // },

  {
    path: '/about', name: 'about',
    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    component: () => import(/* webpackChunkName: "about" */ '../views/AboutView.vue')
  },
  {
    path:'/login',
    name:'Login',
    component :() => import('../views/Login.vue')
  },
  {
    path:'/register',
    name:'Register',
    component :() => import('../views/Register.vue')
  },
  {
    path:'*',
    name:'404',
    component :() => import('../views/404.vue')
  },
  {
    path:'/person',
    name:'Person',
    component :() => import('../views/Person.vue')
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export const setRoutes = () => {
  const menus = JSON.parse(localStorage.getItem("user")).menus
  if(menus) {
    const manageRoute = {path: '/', name:'Manage', component: () => import( '../views/Manage.vue'), redirect:"/home", children:[] }
    menus.forEach(item => {
      if(item.path){
        let itemMenu = {path: item.path.replace('/', ''), name: item.name, component: () => import('../views/' + item.pagePath + '.vue')}
        manageRoute.children.push(itemMenu)
      }else if (item.children) {
        item.children.forEach(item => {
          if (item.path) {
            let itemMenu = {path: item.path.replace('/', ''), name: item.name, component: () => import('../views/' + item.pagePath + '.vue')}
            manageRoute.children.push(itemMenu)
          }
        })
      }
    })

    const currentRouteName = router.getRoutes().map(v => v.name)
    if(!currentRouteName.includes('Manage'))  {
      router.addRoute(manageRoute)  //动态添加到路由对象中去
    }
    console.log(manageRoute)
  }
}

const user = localStorage.getItem('user');

if (user) {
  setRoutes();
}

router.beforeEach((to, from, next) => {
  localStorage.setItem("currentPathName" ,to.name)    //设置当前路由的名称
  next()
})

export default router
