<template>
  <el-row class="login-page">
    <el-col :span="14" class="bg"></el-col>
    <el-col :span="6" :offset="2" class="form">
      <!-- 注册表单 -->
      <el-form
        ref="registerDataRef"
        size="large"
        autocomplete="off"
        :model="registerData"
        :rules="rules"
      >
        <el-form-item>
          <h1 class="title">注册</h1>
        </el-form-item>
        <!-- 注册输入框 -->
        <el-form-item prop="username">
          <el-input
            :prefix-icon="User"
            placeholder="请输入用户名"
            v-model="registerData.username"
          ></el-input>
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            :prefix-icon="Lock"
            type="password"
            placeholder="请输入密码"
            v-model="registerData.password"
          ></el-input>
        </el-form-item>
        <el-form-item prop="rePassword">
          <el-input
            :prefix-icon="Lock"
            type="password"
            placeholder="请输入再次密码"
            v-model="registerData.rePassword"
          ></el-input>
        </el-form-item>
        <!-- 注册按钮 -->
        <el-form-item>
          <el-button class="button btn" type="primary" auto-insert-space @click="register">
            注册
          </el-button>
        </el-form-item>
        <el-form-item class="flex">
          <el-link type="info" :underline="false" @click="backToLogin();clearRegisterData()">
            ← 返回
          </el-link>
        </el-form-item>
      </el-form>
    </el-col>
  </el-row>
</template>
<script setup>
import { User, Lock } from "@element-plus/icons-vue";
import { ref } from "vue";
import api from '@/api/login.js'
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";

const router = useRouter();
//定义注册数据模型
const registerData = ref({
  username: "",
  password: "",
  rePassword: ""
});
//校验密码函数
const checkPassword = (rule, value, callback) => {
  if (value === "") {
    callback(new Error("请再次输入密码"));
  } else if (value !== registerData.value.password) {
    callback(new Error("两次输入密码不一致!"));
  } else {
    callback();
  }
};
//定义校验规则
const rules = {
  username: [
    { required: true, message: "请输入用户名", trigger: "blur" },
    { min: 3, max: 10, message: "长度在 3 到 10 个字符", trigger: "blur" },
  ],
  password: [
    { required: true, message: "请输入密码", trigger: "blur" },
    { min: 5, max: 15, message: "长度在 5 到 15 个字符", trigger: "blur" },
  ],
  rePassword: [
    { required: true, message: "请再次输入密码", trigger: "blur" },
    { validator: checkPassword, trigger: "blur" },
  ],
};

//注册函数
const register = () =>{
  const registerParams = {
    checkPassword: registerData.value.rePassword,
    password: registerData.value.password,
    username: registerData.value.username
  };
  api.registerApi(registerParams).then(res => {
    console.log('register',res);
    if (res.code === 0){
      ElMessage.success('注册成功，请重新登录');
      router.push('/login');
      return;
    }
    ElMessage.error(res.message || '注册失败');
  }).catch(err => {
      console.error('Error:', err);
      ElMessage.error('注册请求失败');
    });
}
//定义函数，清空数据模型的数据
const clearRegisterData = () => {
    registerData.value = {
      username: "",
      password: "",
      rePassword: "",
    }
}
//跳转登陆界面
const backToLogin = () => {
  router.push('/login');
};
</script>
<style lang="scss" scoped>
/* 样式 */
.login-page {
  height: 100vh;
  background-color: #fff;

  .bg {
    background: 
      url("@/assets/VCG211452513505.jpeg") no-repeat right / cover;
    border-radius: 0 20px 20px 0;
  }

  .form {
    display: flex;
    flex-direction: column;
    justify-content: center;
    user-select: none;

    .title {
      font-size: 24px;
      font-weight: bold;
      color: #333;
    }

    .button {
      width: 100%;
      color: ghostwhite;
    }

    .flex {
      width: 100%;
      display: flex;
      justify-content: space-between;
    }
  }
}


// .btn{
//   position: relative;
//   z-index: 10;
//   transition: color 0.4s;
//   display: inline-flex;
//   align-items: center;
//   padding: 0.8em 1.2em 0.8em 1.05em;
//   z-index: 2;
//   color: ghostwhite;
// }

.btn {
  color: ghostwhite;
  position: relative;
  // font-family: inherit;
  font-weight: 500;
  font-size: 18px;
  letter-spacing: 0.05em;
  border-radius: 0.5em;
  cursor: pointer;
  border: none;
  background: linear-gradient(to right, #8e2de2, #4a00e0);
  overflow: hidden;
  z-index: 2;
}


.btn:before,
.btn:after {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 0;
}

.btn:before {
  content: "";
  background: #000;
  width: 120%;
  left: -10%;
  transform: skew(30deg);
  transition: transform 0.4s cubic-bezier(0.3, 1, 0.8, 1);
  z-index: -1;
}

.btn:hover:before {
  transform: translate3d(100%, 0, 0);
}

.btn:active {
  transform: scale(0.95);
}
</style>