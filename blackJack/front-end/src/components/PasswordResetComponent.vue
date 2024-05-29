<template>
  <div class="container-fluid">
    <h2>Password reset</h2>
    <span>Enter your email below to receive your reset link</span>
    <form @submit.prevent="sendResetLink()">
      <div class="form-group">
        <input v-model="email" type="email" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp"
               placeholder="Enter email">
        <button type="submit" class="btn btn-primary">Send</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: "PasswordResetComponent",
  inject: ['sessionService'],
  data() {
    return {
      email: "",
    }
  },
  methods: {
    async sendResetLink() {
      await this.sessionService.sendResetLink(this.email)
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
  height: 400px;
  margin-top: -250px;
  margin-left: -200px;
  padding: 20px;
  border-radius: 20px;
  color: white;
  box-shadow: black 10px 10px 5px;
}

</style>