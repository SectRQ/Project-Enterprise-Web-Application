<template>
  <nav class="navbar navbar-expand-lg">
    <div class="container-fluid">
      <img class="second-icon navbar-toggler" data-bs-toggle="collapse" data-bs-target="#navbarToggleExternalContent" aria-controls="navbarToggleExternalContent" aria-expanded="false" aria-label="Toggle navigation" src="../assets/spade-symbol.png" alt="">
    </div>
    <div class="pos-f-t">
      <div class="sidebar collapse navbar-collapse" id="navbarToggleExternalContent">
        <img class="icon" src="../assets/nav_icon.png" alt="">
        <ul>
          <li>
            <router-link to="/gamelandingpage">
              <i :class="{ 'bi bi-play-fill': true, active: $route.path === '/gamelandingpage' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/profile">
              <i :class="{ 'bi bi-person-fill': true, active: $route.path === '/profile' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/friendList">
              <i :class="{ 'bi bi-people-fill': true, active: $route.path === '/friendList' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/statistics">
              <i :class="{ 'bi bi-bar-chart-fill': true, active: $route.path === '/statistics' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/rules">
              <i :class="{ 'bi bi-question-circle': true, active: $route.path === '/rules' }"></i>
            </router-link>
          </li>
          <li>
            <router-link to="/shop">
              <i :class="{ 'bi bi-shop': true, active: $route.path === '/shop' }"></i>
            </router-link>
          </li>
          <li class="login-holder">
            <router-link to="/login" @click="signingOut">
              <i class="bi bi-box-arrow-right"></i>
            </router-link>
          </li>
          <li>
            <i v-if="hasInvite" @click="showTheModal" class="bi bi-envelope-exclamation-fill"></i>
          </li>
        </ul>
        <div v-if="showModal" class="modal">
          <div class="modal-content">
            <span class="close" @click="hideTheModal">&times;</span>
            <p>You have been invited to join a lobby. Do you want to join?</p>
            <button class="btn btn-primary">Join</button>
            <button class="btn btn-primary">Ignore</button>
          </div>
        </div>
      </div>
    </div>
  </nav>
</template>

<script>
export default {
  name: "NavBar",
  inject: ['sessionService', 'notificationService', 'accountAdaptor'],
  data(){
    return{
      showModal: false,
      hasInvite: false,


    }
  },
  async created(){
    const accountInfoString = sessionStorage.getItem('token_ACC');
    const accountInfo = JSON.parse(accountInfoString);
    const accountId = accountInfo.id;

    const account = await this.accountAdaptor.asyncFindById(accountId)

    console.log('Subscribing to notifications for account:', account.id); // Debug line
    this.notificationService.subscribe(account.id.toString(), this.handleInvite)

  },
  methods:{
    signingOut() {
      this.sessionService.signOut();
      this.$router.push("/login");
    },
    handleInvite(message){
      console.log('Received message: ', message);
      // if (message === 'notify'){
      //   this.hasInvite = true;
      //   console.log('hasInvite set to:', this.hasInvite); // Debugging line
      // }
    },
    showTheModal() {
      this.showModal = true;
    },
    hideTheModal() {
      this.showModal = false;
    }
  }
}
</script>

<style scoped>
.modal {
  display: block;
  position: fixed;
  z-index: 1;
  left: 0;
  top: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5); /* Semi-transparent black overlay */
}
.modal-content {
  background-color: black;
  color: white;
  margin: 15% auto;
  padding: 20px;
  border: 1px solid #888;
  width: 80%;
  border-radius: 5px;
}

.close {
  color: #aaa;
  float: right;
  font-size: 28px;
  font-weight: bold;
}

.close:hover,
.close:focus {
  color: black;
  text-decoration: none;
  cursor: pointer;
}

.bi.active {
  color: white;
}.bi {
  font-size: 30px;
  color: #777777;
}

.sidebar {
  border-right: 1px solid darkgreen;
  background: rgba(0,0,0,0.5);
  position: fixed;
  top: 0;
  bottom: 0;
  left: 0;
  width: 120px;
  overflow: clip;
  z-index: 1;
  border-radius: 100px;
}

.sidebar .bi:hover {
  color: white;
}

li {
  padding: 15px;
}

ul {
  display: flex;
  flex-direction: column;
  padding: 20%;
  list-style-type: none;
}

.login-holder{
  position: absolute; bottom: 0; left: 25%;
  margin-bottom:  30%;
}

.second-icon{
  position: absolute; left: 0; top: 0;
  border: none;
  height: 100px;
  width: 100px;
  z-index: 2;
}
.icon{
  position: absolute; top: 2%; right: 1%;
  height: 120px;
  width: 120px;
  border-bottom: 1px solid darkgreen;
  border-radius: 30%;
}

@media only screen and (max-width: 990px) {
  .sidebar {
    border-radius: 0;
    background: black;
    width: 100px;
  }
  ul{
    margin-top: 150%;
  }
  .icon {
    display: none;
  }
}
</style>
