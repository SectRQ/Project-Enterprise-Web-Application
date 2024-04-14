

<template>

  <input type="file" @change="onFileSelected" class="input">
  <button @click="onUpload">Upload</button>

</template>

<script>
import axios from "axios";

export default {
  name: 'ImageTest',
  data() {
    return {
      selectedFile: null
    }
  },
  methods: {
    onFileSelected(event) {
      this.selectedFile = event.target.files[0];
    },
    onUpload() {
    

    }
  }
}


</script>
<style scoped>
.input{
  margin-left: 100px;
  margin-top: 100px;
}
</style>