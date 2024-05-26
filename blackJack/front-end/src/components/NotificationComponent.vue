<template>
  <div v-if="friendRequests" id="friend-requests">
    <h2>Friend Requests</h2>
    <ul>
      <li v-for="request in friendRequests" :key="request">
        Friend request from {{ request.name }}
        <button @click="acceptFriendRequest(request)">Accept</button>
        <button @click="rejectFriendRequest(request)">Reject</button>
      </li>
    </ul>
  </div>
</template>

<script>
export default {
  name: 'notifications',
  inject: ['notificationService','accountAdaptor'],
  data() {
    return {
      friendRequests: [],
    };
  },

  methods: {
    handleFriendRequest(from) {
      this.friendRequests.push({from});
    },
    async acceptFriendRequest(request) {
      // Handle accepting the friend request
      this.friendRequests = this.friendRequests.filter(r => r !== request);
      // Notify server about acceptance
      await this.notificationService.subscribe('friend-request-accepted',request.name);
      const accountInfoString = sessionStorage.getItem('token_ACC');

      // Parse the JSON string into a JavaScript object to use the info
      const accountInfo = JSON.parse(accountInfoString);
      this.friendRequests =accountInfo.friendRequests
      console.log(accountInfo.id,request.id)
      console.log(`Accepted friend request from ${request.name}`);

      await this.accountAdaptor.asyncFriendRequest(accountInfo.id,request.id)
    },
    async rejectFriendRequest(request) {
      // Handle rejecting the friend request
      console.log(`Rejected friend request from ${request.name}`);
      this.friendRequests = this.friendRequests.filter(r => r !== request);
      // Notify server about rejection
      await this.notificationService.subscribe('friend-request-rejected', request.name);
    }
  },
  beforeUnmount() {
    this.notificationService.unsubscribe('friend-request', this.handleFriendRequest);
  }
};
</script>

<style>
/* Add styles if necessary */
</style>
