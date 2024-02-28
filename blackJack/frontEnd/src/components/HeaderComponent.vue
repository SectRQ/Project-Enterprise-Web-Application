<template>
  <header>
    <table>
      <tr>
        <td rowspan="2"><img height="80" src="../assets/ZwartOpWitLogo.png" alt="logo"></td>
        <td width="100%"><h2>{{pageTitle}}</h2></td>
        <td rowspan="2"><img height="80" src="../assets/reading-children.jpeg" alt="reading children"></td>
      </tr>
      <tr>
        <td>
          <span class="left float-left">Welcome {{userName}}, </span>
          <span class="right float-right"> today is: {{today}}</span>
        </td>
      </tr>
      <tr>

      </tr>
    </table>
  </header>
</template>


<script>
export default {
  name: "app-header",
  data() { return {
    pageTitle: "Enlighten yourselves from the books on our shelves!",
    today: new Date().toLocaleString("en-NL",
        { year: 'numeric', month: 'long'}),
    userName: 'visitor'
  } }
}
</script>

<style scoped>
header {
  background-image: url('../assets/bookshelf-long0.png');
  background-position: center;
  background-size: cover;
  color: var(--headerfg);
  padding: 0 0
}

header img {
  margin: 10px;
}

h1, h2, h3, h4, h5 {
  margin: 3px
}
</style>