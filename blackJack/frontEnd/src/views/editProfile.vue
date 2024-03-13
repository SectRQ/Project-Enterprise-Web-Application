<template>
  <div class="edit-profile">

    <div class="image-upload">
      <img :src="image" alt="Image">
      <input type="file" id="image-upload" ref="imageUpload" style="display: none;">
      <div class="overlay" @click="openFileDialog">
        <p>Klik hier om een afbeelding te uploaden</p>
      </div>
    </div>
    
    
    <form>
      <div class="form-group">
        <label for="name">Naam:</label>
        <input type="text" id="name" v-model="name">
      </div>
      <div class="form-group">
        <label for="age">Leeftijd:</label>
        <input type="text" id="age" v-model="age">
      </div>
      <div class="form-group">
        <label for="country">Land:</label>
        <input type="text" id="country" v-model="country">
      </div>
      <div class="form-group">
        <label for="email">E-mail:</label>
        <input type="email" id="email" v-model="email">
      </div>
      <div class="button-group">
        <button class="annuleren" @click.prevent="cancelEdit">Cancel</button>
        <button class=" opslaan" @click.prevent="saveProfile">Save</button>
      </div>
    </form>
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
.edit-profile {
  display: flex;
  flex-flow: row nowrap;
  justify-content: space-evenly;

  border: 2px solid black;
  padding: 20px;
  /*max-width: 400px;*/
  margin: 0 280px ;
}

/*image upload */

.image-upload {
  border: 1px solid #ccc;
  padding: 20px;
  width: 400px;
  height: 300px;
  position: relative;
}

.image-upload img {
  width: 100%;
  height: 100%;
  object-fit: contain;
}

.image-upload .overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(0, 0, 0, 0.5);
  color: #fff;
  text-align: center;
  cursor: pointer;
}

.image-upload .overlay p {
  margin-top: 50%;
  transform: translateY(-50%);
}

/* form */

.form-group {
  margin-bottom: 15px;
}

label {
  display: block;
  margin-bottom: 5px;
}

input[type="text"],
input[type="email"] {
  width: 100%;
  padding: 8px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.button-group {
  margin-top: 20px;
}

button {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  background-color: #007bff;
  color: #fff;
}

button:hover {
  background-color: #0056b3;
}

</style>