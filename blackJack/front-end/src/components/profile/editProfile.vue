<template>
  <div>
    <navBar></navBar>
    <div class="profile-page">
      <div class="profile-container">
        <div class="profile-houder ">
        <div class="image-upload">
          <input type="file" id="image-upload" ref="imageUpload" style="display: none;" @change="onFileChange">
          <label for="image-upload" class="overlay">
            <img v-if="image" :src="image" alt="Profile image" class="profile-image">
            <img v-else src="../../assets/image_4.png" alt="Placeholder" class="profile-image">
            <span class="upload-text ">Klik hier om afbeelding te uploaden</span>
          </label>
        </div>

          <div class="input-labels">
            <span class="name label">Name: </span>
            <span class="leeftijd label">Age: </span>
            <span class="land label">Country: </span>
            <span class="Email label">Email: </span>
          </div>
        <div class="profile-information">
          <input type="text" class="text-input" placeholder="Ali99">
          <input type="number" class="text-input" placeholder="45">
          <input type="text" class="text-input" placeholder="Country">
          <input type="email" class="text-input" placeholder="ali9@gmail.com">
        </div>
        </div>
        <div class="white"></div>
        <div class="profile-actions groen">
          <button class="action-button cancel-button">Cancel</button>
          <button class="action-button save-button">Save</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import navBar from "@/components/NavBar.vue";

export default {
  components: { navBar },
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
  padding: 20px;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background-image: url("../../assets/achtergrond.jpg");
  background-repeat: repeat;
  background-size: 0px;
}

.profile-container {
  width: 100%;
  max-width: 960px;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
  padding: 20px;
}

.profile-houder{
  display: flex;
  flex-flow: row nowrap;
  justify-content: space-evenly;

}

.label{
  display: flex;
  flex-direction: column;
  align-items: stretch;
  align-content: stretch;
  flex-wrap: nowrap;
  margin: 25px;

}

.profile-actions{
  display: flex;
  flex-flow: row nowrap;
}

.overlay {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
  cursor: pointer;
}

.profile-image {
  border-radius: 50%;
  width: 210px;
  height: 210px;
  border: 4px solid white;
  margin-bottom: 10px;

}

.upload-text {
  color: #4CAF50;
  text-align: center;
  margin-top: 10px;
}

.profile-information {
  display: flex;
  flex-direction: column;
  width: 25%;
}

.text-input {
  margin: 3px 0;
  padding: 10px;
  border-radius: 5px;
  border: 1px solid #ccc;
}

.profile-actions {
  display: flex;
  margin-top: 30px;
  justify-content: space-evenly;

}

.action-button {
  padding: 10px 30px;
  border-radius: 5px;
  border: none;
  font-size: 1.1em;
  cursor: pointer;
  transition: background-color 0.3s;
}

.cancel-button {
  background-color: #f44336;
  color: white;
}

.save-button {
  background-color: green;
  color: white;
}

.cancel-button:hover,
.save-button:hover {
  opacity: 0.8;
}
.groen{
  /*background-color: #4CAF50;*/
}
.white{
  background: white;
}

@media (max-width: 768px) {
  .profile-container {
    width: 90%;
  }

  .overlay {
    flex-direction: row;
    justify-content: space-around;
    align-items: flex-start;

  }

  .profile-actions {
    flex-direction: column;
  }

  .action-button {
    width: 100%;
    margin-bottom: 10px;
  }
}
</style>
