<template>
  <div>
    <!-- Navbar toevoegen -->
    <NavBar />

    <!-- Rest van de inhoud van de pagina -->
    <div class="password-change-container">
      <h2>Wachtwoord Wijzigen</h2>
      <form @submit.prevent="updatePassword">
        <div class="form-group">
          <label for="currentPassword">HUIDIG WACHTWOORD</label>
          <div class="password-input-wrapper">
            <input
                v-model="currentPassword"
                :type="showCurrentPassword ? 'text' : 'password'"
                class="form-control"
                id="currentPassword"
                placeholder="Voer huidig wachtwoord in"
            />
            <button type="button" @click="toggleCurrentPasswordVisibility">
              <span v-if="showCurrentPassword">👁️</span>
              <span v-else>🙈</span>
            </button>
          </div>
        </div>
        <div class="form-group">
          <label for="newPassword">NIEUW WACHTWOORD</label>
          <div class="password-input-wrapper">
            <input
                v-model="newPassword"
                :type="showNewPassword ? 'text' : 'password'"
                class="form-control"
                id="newPassword"
                placeholder="Voer nieuw wachtwoord in"
            />
            <button type="button" @click="toggleNewPasswordVisibility">
              <span v-if="showNewPassword">👁️</span>
              <span v-else>🙈</span>
            </button>
          </div>
        </div>
        <div class="form-group">
          <label for="confirmPassword">BEVESTIG WACHTWOORD</label>
          <div class="password-input-wrapper">
            <input
                v-model="confirmPassword"
                :type="showConfirmPassword ? 'text' : 'password'"
                class="form-control"
                id="confirmPassword"
                placeholder="Bevestig nieuw wachtwoord"
            />
            <button type="button" @click="toggleConfirmPasswordVisibility">
              <span v-if="showConfirmPassword">👁️</span>
              <span v-else>🙈</span>
            </button>
          </div>
        </div>
        <p class="password-requirements"></p>
        Het wachtwoord dient minimaal 8 tekens lang te zijn en moet voldoen aan:
        <ul>
          <li>Minimaal 1 hoofdletter (A-Z)</li>
          <li>Minimaal 1 kleine letter (a-z)</li>
          <li>Minimaal 1 cijfer (0-9)</li>
          <li>Minimaal 1 vreemd teken (@#$%^&*)</li>
        </ul>
        <button type="submit" class="btn btn-primary">Opslaan</button>
      </form>
    </div>
  </div>
</template>

<script>
import NavBar from "@/components/NavBar.vue";

export default {
  name: "WachtwoordWijzigen",
  inject: ["sessionService"],
  components: {
    NavBar,
  },
  data() {
    return {
      currentPassword: "",
      newPassword: "",
      confirmPassword: "",
      showCurrentPassword: false,
      showNewPassword: false,
      showConfirmPassword: false,
    };
  },
  methods: {
    toggleCurrentPasswordVisibility() {
      this.showCurrentPassword = !this.showCurrentPassword;
    },
    toggleNewPasswordVisibility() {
      this.showNewPassword = !this.showNewPassword;
    },
    toggleConfirmPasswordVisibility() {
      this.showConfirmPassword = !this.showConfirmPassword;
    },
    validatePassword(password) {
      const minLength = /.{8,}/;
      const hasUppercase = /[A-Z]/;
      const hasLowercase = /[a-z]/;
      const hasDigit = /\d/;
      const hasSpecialChar = /[@#$%^&*]/;

      if (!minLength.test(password)) {
        return "Het wachtwoord moet minimaal 8 tekens lang zijn.";
      }
      if (!hasUppercase.test(password)) {
        return "Het wachtwoord moet minimaal één hoofdletter (A-Z) bevatten.";
      }
      if (!hasLowercase.test(password)) {
        return "Het wachtwoord moet minimaal één kleine letter (a-z) bevatten.";
      }
      if (!hasDigit.test(password)) {
        return "Het wachtwoord moet minimaal één cijfer (0-9) bevatten.";
      }
      if (!hasSpecialChar.test(password)) {
        return "Het wachtwoord moet minimaal één speciaal teken (@#$%^&*) bevatten.";
      }

      return null;
    },
    async updatePassword() {
      const validationError = this.validatePassword(this.newPassword);
      if (validationError) {
        alert(validationError);
        return;
      }

      if (this.newPassword !== this.confirmPassword) {
        alert("Nieuw wachtwoord en bevestiging komen niet overeen!");
        return;
      }

      const jsonAccount = window.sessionStorage.getItem(
          this.sessionService.BROWSER_STORAGE_ITEM_NAME + "_ACC"
      );
      let userId = null;

      if (jsonAccount) {
        const parsedUser = JSON.parse(jsonAccount);
        this.sessionService._user = parsedUser;
        userId = parsedUser.id;
      }

      if (!userId) {
        alert("Gebruiker niet gevonden. Log opnieuw in.");
        return;
      }

      try {
        console.log("Bezig met wachtwoord wijzigen...");

        const result = await this.sessionService.changePassword(
            userId,
            this.currentPassword,
            this.newPassword,
            this.confirmPassword
        );

        if (result) {
          alert("Wachtwoord succesvol bijgewerkt!");
          this.$router.push("/profile");
        } else {
          alert("Er is een fout opgetreden bij het wijzigen van het wachtwoord.");
        }
      } catch (error) {
        console.error("Fout bij het wijzigen van het wachtwoord:", error);
        alert(error.message || "Er is een onbekende fout opgetreden.");
      }
    },
  },
};
</script>

<style scoped>
.password-change-container {
  max-width: 400px;
  margin: 100px auto;
  padding: 20px;
  border-radius: 15px;
  background-position: center, center;
  background-repeat: no-repeat, no-repeat;
  background-size: cover, cover;
  color: white;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.3);
}

h2 {
  text-align: center;
  font-family: "Arial", sans-serif;
  font-size: 1.8em;
  margin-bottom: 20px;
  color: white;
}

.form-group {
  margin-bottom: 15px;
}

label {
  display: block;
  font-weight: bold;
  color: #e4e4e4;
}

.form-control {
  width: 100%;
  padding: 10px;
  border: 1px solid #ccc;
  border-radius: 5px;
  margin-top: 5px;
}

.password-input-wrapper {
  display: flex;
  align-items: center;
  position: relative;
}

.password-input-wrapper button {
  position: absolute;
  right: 10px;
  background: none;
  border: none;
  cursor: pointer;
  font-size: 1.2em;
  color: #e4e4e4;
}

.password-input-wrapper button:hover {
  color: white;
}

.password-requirements {
  font-size: 0.9em;
  color: #e4e4e4;
  margin-bottom: 20px;
}

.btn-primary {
  width: 100%;
  padding: 10px;
  border: none;
  border-radius: 5px;
  background-color: #007bff;
  color: white;
  cursor: pointer;
}

.btn-primary:hover {
  background-color: #0056b3;
}
</style>
