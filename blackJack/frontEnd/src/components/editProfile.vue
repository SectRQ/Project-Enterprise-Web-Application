<template>
  <navBar></navBar>
  <div class="profile-page">
    <div class="profile-header">
<!--      <div class="profile-image">-->
<!--&lt;!&ndash;        <img src="../assets/Muhammad_Ali.jpg" alt="Profile image">&ndash;&gt;-->

<!--        <input  input type="file" >-->
<!--      </div>-->
      <div class="image-upload">
        <input type="file" id="image-upload" ref="imageUpload" style="display: none;" @change="onFileChange">
        <div class="overlay" @click="openFileDialog">
          <img v-if="image" :src="image" alt="Image">
          <img v-else src="../assets/image%204.png" alt="Placeholder Image">
          <p>Klik hier om een afbeelding te uploaden</p>
        </div>
      </div>


      <div class="profile-information">
        <input type="text" class="text-decoration" placeholder="Username">
        <input type="number" class="text-decoration" placeholder="Age">
        <input type="text" class="text-decoration" placeholder="Country">
        <input type="email" class="text-decoration" placeholder="Email">
      </div>
    </div>
    <div class="profile-actions">
      <button class="cancel-button">Cancel</button>
      <button class="save-button">Save</button>
    </div>
  </div>
</template>

<script>
import navBar from "@/components/NavBar.vue";


export default {
  components: {navBar},
  name: "editProfile",
  data() {
    return {
      image: null
    };
  },
  methods: {
    openFileDialog() {
      this.$refs.imageUpload.click();
    },
    onFileChange(e) {
      const file = e.target.files[0];
      if (file) {
        const reader = new FileReader();
        reader.onload = () => {
          this.image = reader.result;
        };
        reader.readAsDataURL(file);
      }
    }
  }
}
</script>

<style scoped>
.profile-page {
  margin: 50px auto;
  display: flex;
  flex-direction: column;
  align-items: center;
  border: 4px black solid;
  border-radius: 15px;
  width: 60%;
  height: 600px;
  /*margin: auto;*/
  gap: 10px;
  justify-content: center;
  background-image: url("../assets/achtergrond.jpg");
  background-repeat: repeat;
  background-size: 1200px;


}

.profile-header {
  display: flex;
  width: 1000px;
  align-items: center;
  align-content: stretch;
  justify-content: space-evenly;

}

.profile-image img {
  width: 300px;
  height: 300px;
  border-radius: 20%;
}

.profile-actions {
  display: flex;
  justify-content: space-between; /* Updated */
  width: 100%;
  margin-top: 100px;
  justify-content: space-evenly;


}

.cancel-button,
.save-button {
  padding: 10px 100px;
  background-color: #000;
  color: #fff;
  border: none;
  cursor: pointer;
  border: 1px black solid;
  border-radius: 5px;
  background: black;
  color: white;
  width: 200px;
  height: 25px;
  display: flex;
  justify-content: center;
  margin-bottom: 10px;
  align-items: center;
  justify-content: center;
}


.profile-information {
  display: flex;
  flex-direction: column;
}

.text-decoration {
  border: 1px black solid;
  border-radius: 5px;
  background: black;
  color: white;
  width: 200px;
  height: 25px;
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
  
}

.profile-stats {
  display: flex;
  width: 100%;
  max-width: 800px;
  margin-top: 20px;
  background: black;
  border: 3px solid black;
  border-radius: 15px;
}

.stat {
  flex: 1;
  text-align: center;
  padding: 1px;
  color: white;
}

.overlay{
  display: flex;
  justify-content: center;
  align-items: center;
  flex-direction: column;
  justify-content: space-evenly;
}


/* Responsiveness */

@media screen and (max-width: 600px) {
  .profile-page{
    height: 640px;
  }

  .profile-header{
    display: flex;
    flex-flow: column nowrap;

  }

  .overlay img{
    width: 150px;
    height: 150px;
    margin-bottom: 20px;
  }

  .profile-actions{
    display: flex;
    flex-flow: column-reverse nowrap;
    align-items: center;
  }

  cancel-button,
  .save-button {
    display: flex;
    flex-flow: column nowrap;
  }
  .stat{
    margin-bottom: 5px;
  }

}

@media screen and (min-width: 601px ) and (max-width: 1270px){

  .profile-header{
    width: 250px;
  }
  .profile-header img{
    width: 200px;
    height: 200px;

  }

  .text-decoration{
    width: 150px;
  }
}

</style>