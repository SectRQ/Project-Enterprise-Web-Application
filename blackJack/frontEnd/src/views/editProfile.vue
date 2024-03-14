<template>
  <div class="profile-page">
    <div class="profile-header">
      <div class="profile-image">
        <img src="../assets/Muhammad_Ali.jpg" alt="Profile image">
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
export default {
  name: "editProfile",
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
    },
  },
}
</script>

<style scoped>
.profile-page {
  display: flex;
  flex-direction: column;
  align-items: center;
  border: 2px black solid;
  border-radius: 15px;
  width: 1200px;
  height: 600px;
  margin: auto;
  gap: 10px;
  justify-content: center;
  background-image: url("../assets/achtergrond.jpg");
  background-repeat: no-repeat;
  background-size: 1200px;
}

.profile-header {
  display: flex;
  width: 1000px;
  align-items: center;
  align-content: stretch;
  justify-content: space-around;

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
  margin-bottom: 10px;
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
</style>