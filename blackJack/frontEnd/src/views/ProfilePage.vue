<template>
  <div class="profile-page">
    <div class="profile-header">
      <div class="profile-image">
        <img src="https://i.imgur.com/4F4945H.png" alt="Profile image">
      </div>
      <div class="profile-info">
        <p>Casiokir20</p>
        <p>25</p>
        <p>Turkiye</p>
      <p><a href="mailto:ali.ali77@gmail.com">ali77@gmail.com</a></p>
      </div>
    </div>
    <div class="profile-stats">
      <div class="stat">
        <p>Matches won</p>
        <h3>131</h3>
      </div>
      <div class="stat">
        <p>Credits</p>
        <h3>$2750</h3>
      </div>
      <div class="stat">
        <p>Matches loses</p>
        <h3>19</h3>
      </div>
    </div>
    <div class="profile-actions">
    </div>
  </div>
</template>

<script>
export default {
  // eslint-disable-next-line vue/multi-word-component-names
  name: "ProfilePage"
}
</script>

<style scoped>
.profile-page {
  margin: 0 280px;
  border: 2px black solid;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
}

.profile-header {
  display: flex;
  width: 100%;
  max-width: 800px;
  align-items: center;
}

.profile-image {
  margin-right: 20px;
}

.profile-image img {
  width: 100px;
  height: 100px;
  border-radius: 50%;
}

.profile-info {
  flex: 1;
  text-align: left;
}

.profile-info h1 {
  font-size: 24px;
  margin-bottom: 5px;
}

.profile-info p {
  margin-bottom: 5px;
}

.profile-info a {
  color: #000;
  text-decoration: none;
}

.profile-stats {
  display: flex;
  width: 100%;
  max-width: 800px;
  margin-top: 20px;
}

.stat {
  flex: 1;
  text-align: center;
  padding: 1px;
  border: 1px solid #ccc;
}

.stat h1 {
  font-size: 24px;
  margin-bottom: 5px;
}

.profile-actions {
  margin-top: 20px;
}

.profile-actions button {
  padding: 10px 20px;
  background-color: #000;
  color: #fff;
  border: none;
  cursor: pointer;
}

</style>