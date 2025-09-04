
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Users</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalUsers = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalUsers">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add User</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="UserId" type="text" placeholder="Enter UserId" v-model="userToAdd.userId"></base-input>
  <base-input label="Username" type="text" placeholder="Enter Username" v-model="userToAdd.username"></base-input>
  <base-input label="Password" type="text" placeholder="Enter Password" v-model="userToAdd.password"></base-input>
  <base-input label="Email" type="text" placeholder="Enter Email" v-model="userToAdd.email"></base-input>
  <base-input label="ContactNumber" type="text" placeholder="Enter ContactNumber" v-model="userToAdd.contactNumber"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Users</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="users" :row-key="record => record.UserId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="userId" slot-scope="dataIndex">
	              	<router-link  :to="`/user/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <UserPictureView :users="users" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import UserService from "../services/UserService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import UserPictureView from './UserPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const usersColumns = [
  "userId",
  "userId"
]

export default {
  props: {
    users: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    UserPictureView
  },

  data() {
    return {
      modalUsers: false,
        isTableView: false,

      columns: [
        {
          title: 'User Id',
		dataIndex: 'userId',
          visible: true,
          scopedSlots: { customRender: 'userId' },
          sorter: true
          //sorter: (a, b) => a.userId - b.userId,
          //sorter: (a, b) => a.userId.localeCompare(b.userId),
        },
        {
          title: 'Username',
		dataIndex: 'username',
          visible: true,
          scopedSlots: { customRender: 'username' },
          sorter: true
          //sorter: (a, b) => a.username - b.username,
          //sorter: (a, b) => a.username.localeCompare(b.username),
        },
        {
          title: 'Password',
		dataIndex: 'password',
          visible: true,
          scopedSlots: { customRender: 'password' },
          sorter: true
          //sorter: (a, b) => a.password - b.password,
          //sorter: (a, b) => a.password.localeCompare(b.password),
        },
        {
          title: 'Email',
		dataIndex: 'email',
          visible: true,
          scopedSlots: { customRender: 'email' },
          sorter: true
          //sorter: (a, b) => a.email - b.email,
          //sorter: (a, b) => a.email.localeCompare(b.email),
        },
        {
          title: 'Contact Number',
		dataIndex: 'contactNumber',
          visible: true,
          scopedSlots: { customRender: 'contactNumber' },
          sorter: true
          //sorter: (a, b) => a.contactNumber - b.contactNumber,
          //sorter: (a, b) => a.contactNumber.localeCompare(b.contactNumber),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} users`,
			},

			users: [],
			userToAdd: {},

			usersTable: {
				columns: [...usersColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'userId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForUsersChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderUsersTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let usersTableData = [];
			for (let i = 0; i < this.users.length; i++) {
				usersTableData.push({
					id: i,
					userId: this.users[i].userId,
					userId: this.users[i].userId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-users', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToSellerDetail(id) {
	      this.$router.push({ name: 'SellerDetail', params: { sellerId: id.toString() }})
	    },
	    routingToBuyerDetail(id) {
	      this.$router.push({ name: 'BuyerDetail', params: { buyerId: id.toString() }})
	    },
	    routingToProductDetail(id) {
	      this.$router.push({ name: 'ProductDetail', params: { productId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToAuctionDetail(id) {
	      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToCartDetail(id) {
	      this.$router.push({ name: 'CartDetail', params: { cartId: id.toString() }})
	    },
	    routingToCartItemDetail(id) {
	      this.$router.push({ name: 'CartItemDetail', params: { cartItemId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToProductCategoryDetail(id) {
	      this.$router.push({ name: 'ProductCategoryDetail', params: { productCategoryId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToWishlistItemDetail(id) {
	      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalUsers = false;
	
	      const currentDate = new Date().getTime();
	      this.userToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.userToAdd);
	      console.log(jsonData);
	      
	      const res = await UserService.addUser(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderUsersTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.user-link {
	color: #11ba81;
}

</style>
