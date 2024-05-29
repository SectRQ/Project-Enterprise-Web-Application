<template>
<div class="container-fluid">
  <h2>Welcome!</h2>
  <form @submit.prevent="signIn">
    <div class="form-group">
      <label for="exampleInputEmail1">EMAIL</label>
      <input v-model="email" type="email" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter email">
    </div>
    <div class="form-group">
      <label for="exampleInputPassword1">PASSWORD</label>
      <input v-model="password" type="password" class="form-control" id="exampleInputPassword1" placeholder="Password">
    </div>
    <span>{{loggedIn}}</span>
    <div class="second-container">
      <router-link to="/sign-up">DON'T HAVE AN ACCOUNT? SIGN UP</router-link>
      <button type="submit" class="btn btn-primary">Login</button>
      <router-link to="/passwordReset"><span>Forgot password?</span></router-link>
    </div>
  </form>
</div>
</template>

<script>
export default {
  name: "LoginComponent",
  inject: ['sessionService'],
  data() {
    return {
      email: "",
      password: "",
      loggedIn: ""
    };
  },
  methods: {
    async signIn() {
      try {
        if (!this.email || !this.password) {
          this.loggedIn = "Please provide both email and password";
          return;
        }

        const user = await this.sessionService.asyncSignIn(this.email, this.password);

        if (user) {
          // User is successfully signed in
          this.$router.push("/gamelandingpage")
        } else {
          // Clear the token if the login fails
          this.loggedIn = "Could not authenticate with provided credentials";
        }
      } catch (error) {
        console.error("Error signing in:", error);
        this.loggedIn = "Sign-in failed";
      }
    },
  }
}
</script>

<style scoped>
h2{
  margin-top: 40px;
  text-align: center;
}
a{
  color: white;
}
.btn{
  background-color: #1a713c;
  border: 1px solid black;
  width: 35%;
  margin-top: 10%;
  margin-bottom: 5px;
}
.form-group{
  margin: 30px;
}
.container-fluid{
  text-align: center;
  background-image: url('../../assets/cardss.png') ,url('../../assets/green-casino.jpg');
  background-blend-mode: darken;
  position: fixed;
  top: 50%;
  left: 50%;
  width: 400px;
  height: 500px;
  margin-top: -270px;
  margin-left: -200px;
  padding: 20px;
  border-radius: 20px;
  color: white;
  box-shadow: black 10px 10px 5px;
  /*font-family: 'Playfair Display', serif;*/
}
.second-container{
  display: flex;
  flex-direction: column;
  align-items: center;
}

@media only screen and (max-width: 768px) {
  .container-fluid{
    background-size: 400%, auto;
    box-shadow: none;
    padding: 40px;
    width: 100vw;
    top: 15%;
    left: 0;
    margin: 0;
    height: 100vh;
    border-radius: 0;
  }
}
</style>
