<template>
  <div class="alert alert-danger" role="alert" v-if="!isPasswordValid">
    {{ this.message }}
  </div>
  <div class="container-fluid">
    <h2>Sign up</h2>

    <form @submit.prevent="signUp">
      <div class="form-group">
        <label for="exampleInputEmail1">DISPLAY NAME</label>
        <input v-model="displayName" type="text" class="form-control" id="name" aria-describedby="emailHelp"
               placeholder="Enter name">
      </div>
      <div class="form-group">
        <label for="exampleInputEmail1">EMAIL</label>
        <input v-model="email" type="email" class="form-control" id="email" aria-describedby="emailHelp"
               placeholder="Enter email">
      </div>
      <div class="form-group">
        <label for="exampleInputPassword1">PASSWORD</label>
        <input v-model="password" type="password" class="form-control" id="password" placeholder="Password">
      </div>

      <div class="form-group">
        <label for="exampleInputPassword1">CONFIRM PASSWORD</label>
        <input v-model="confirmPassword" type="password" class="form-control" id="confirm"
               placeholder="Confirm password">
      </div>
      <div class="second-container">
        <button type="submit" class="btn btn-primary">Register</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: "SignupComponent",
  inject: ['sessionService'],
  data() {
    return {
      displayName: "",
      email: "",
      password: "",
      confirmPassword: "",
      isPasswordValid: true,
      message: "",
    }
  },
  methods: {
    validatePassword(password) {
      // Require at least one lowercase letter, one uppercase letter, and one special character
      const regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*]).+$/;
      return regex.test(password);
    },
    async signUp() {
      if (this.password.length < 8 || !this.validatePassword(this.password)) {
        this.message =
            "Password must be at least 8 characters long and contain at least one lowercase letter," +
            " one uppercase letter and one special character"

        // Set isPasswordValid to false if the password is invalid
        this.isPasswordValid = false;

        // Set isPasswordValid to true after 5 seconds
        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
      // if any validation fails, stop the form submit
      if (!this.isPasswordValid) {
        return;
      }
      if (!this.displayName || !this.email || !this.password || !this.confirmPassword) {
        this.message = "Please fill in the sign-up form"
        this.isPasswordValid = false

        // Set isPasswordValid to true after 5 seconds
        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
      if (this.password !== this.confirmPassword) {
        this.message = "Password and confirm password are not the same"
        this.isPasswordValid = false

        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
      if (this.isPasswordValid){
        const newUser = await this.sessionService.signUp(this.displayName, this.email, this.password, this.confirmPassword);
        if (newUser) {
          // User is successfully signed in
          this.$router.push("/login")
        } else {
          this.message = "Could not authenticate with provided credentials"
          this.isPasswordValid = false
        }
      }
      // if any validation fails, stop the form submit


    },
    setTimeOut() {
      setTimeout(() => {
        this.isPasswordValid = true;
      }, 5000)
    },
    validateActualPassword() {
      if (this.password.length < 8 || !this.validatePassword(this.password)) {
        this.message =
            "Password must be at least 8 characters long and contain at least one lowercase letter," +
            " one uppercase letter and one special character"

        // Set isPasswordValid to false if the password is invalid
        this.isPasswordValid = false;

        // Set isPasswordValid to true after 5 seconds
        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
    },
    validateForms() {
      if (!this.displayName || !this.email || !this.password || !this.confirmPassword) {
        this.message = "Please fill in the sign-up form"
        this.isPasswordValid = false

        // Set isPasswordValid to true after 5 seconds
        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
    },
    validateConfirmIsPassword() {
      if (this.password !== this.confirmPassword) {
        this.message = "Password and confirm password are not the same"
        this.isPasswordValid = false

        this.setTimeOut()
      } else {
        this.isPasswordValid = true; // Set isPasswordValid to true if the password is valid
      }
    }
  }
}
</script>

<style scoped>
.alert-danger {
  margin-top: 20px;
  text-align: center;
  font-size: 30px;
}

h2 {
  margin-top: 20px;
  text-align: center;
}

.btn {
  background-color: #1a713c;
  border: 1px solid black;
  width: 35%;
  margin-top: 5%;
  margin-bottom: 5px;
}

.form-group {
  margin: 30px;
}

.container-fluid {
  z-index: -1;
  text-align: center;
  background-image: url('../assets/cardss.png'), url('../assets/green-casino.jpg');
  background-blend-mode: darken;
  position: fixed;
  top: 50%;
  left: 50%;
  width: 400px;
  height: 570px;
  margin-top: -270px;
  margin-left: -200px;
  padding: 20px;
  border-radius: 20px;
  color: white;
  box-shadow: black 10px 10px 5px;
  font-family: 'Playfair Display', serif;
  font-size: 12px;
}

.second-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

@media only screen and (max-width: 768px) {
  .container-fluid {
    background-size: 400%, auto;
    box-shadow: none;
    padding: 40px;
    width: 100vw;
    top: 15%;
    left: 0;
    margin: 0;
    height: 65vh;
    border-radius: 0;
  }
}
</style>