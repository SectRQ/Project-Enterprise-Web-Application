<template>
  <div class="container-fluid">
    <h2>Sign up</h2>
    <form>
      <div class="form-group">
        <label for="exampleInputEmail1">DISPLAY NAME</label>
        <input type="name" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter name">
      </div>
      <div class="form-group">
        <label for="exampleInputEmail1">EMAIL</label>
        <input type="email" class="form-control" id="exampleInputEmail1" aria-describedby="emailHelp" placeholder="Enter email">
      </div>
      <div class="form-group">
        <label for="exampleInputPassword1">PASSWORD</label>
        <input type="password" class="form-control" id="exampleInputPassword1" placeholder="Password">
      </div>
      <div class="form-group">
        <label for="exampleInputPassword1">CONFIRM PASSWORD</label>
        <input type="password" class="form-control" id="exampleInputPassword1" placeholder="Confirm password">
      </div>
      <div class="second-container">
        <button type="submit" class="btn btn-primary">Register</button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: "LoginComponent"
}
</script>

<style scoped>
h2{
  margin-top: 20px;
  text-align: center;
}

.btn{
  background-color: #1a713c;
  border: 1px solid black;
  width: 35%;
  margin-top: 5%;
  margin-bottom: 5px;
}
.form-group{
  margin: 30px;
}
.container-fluid{
  text-align: center;
  background-image: url('../assets/cardss.png') ,url('../assets/green-casino.jpg');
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
    height: 65vh;
    border-radius: 0;
  }
}
</style>