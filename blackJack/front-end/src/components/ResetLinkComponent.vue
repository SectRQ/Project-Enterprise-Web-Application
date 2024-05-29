<template>
  <div class="container-fluid">
    <h2>Password reset</h2>
    <span>{{ passwordMatch }}</span>
    <form @submit.prevent="resetPassword">
      <div class="form-group">
        <input v-model="password" type="password" class="form-control" placeholder="Enter password">
      </div>
      <div class="form-group">
        <input v-model="confirmPassword" type="password" class="form-control" placeholder="confirm password">
        <button type="submit" class="btn btn-primary">Reset password</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: "PasswordResetComponent",
  inject: ["sessionService"],
  data() {
    return {
      password: "",
      confirmPassword: "",
      activationCode: "",
      passwordMatch: "Enter your new password below",
    }
  },
  created() {
    this.activationCode = this.$route.query.token
  },
  methods: {
    async resetPassword() {
      if (this.password !== this.confirmPassword) {
        this.passwordMatch = "Passwords do not match!"
        return;
      }
      const updatePassword = await this.sessionService.updatePassword(this.activationCode, this.password, this.confirmPassword);
      if (updatePassword) {
        this.$router.replace("/login")
      }

    }
  }
}
</script>

<style scoped>
h2 {
  margin-top: 40px;
  text-align: center;
}

a {
  color: white;
}

.btn {
  background-color: #1a713c;
  border: 1px solid black;
  width: 100%;
  margin-top: 10%;
  margin-bottom: 5px;
}

.form-group {
  margin: 30px;
}

.container-fluid {
  text-align: center;
  background-image: url('../assets/cardss.png'), url('../assets/green-casino.jpg');
  background-blend-mode: darken;
  position: fixed;
  top: 50%;
  left: 50%;
  width: 450px;
  height: 450px;
  margin-top: -250px;
  margin-left: -200px;
  padding: 20px;
  border-radius: 20px;
  color: white;
  box-shadow: black 10px 10px 5px;
}

</style>