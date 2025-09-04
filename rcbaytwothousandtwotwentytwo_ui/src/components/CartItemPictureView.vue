<template> 


    <div>
        <div class="row card-container">
            <div class="col cartItem-card" v-for="cartItem in cartItems" :key="cartItem.cartItemId">
                <div class="cartItem-info">
                
                         <div class="cartItem-image">
                            <img :src="require('@/assets/a01.png')" alt="CartItem image" class="cartItem-img" />
                        </div>

        		<div class="cartItem-name"><a :href="'#cartItem/' +  cartItem.cartItemId"  target="_blank" class="cartItem-link">{{ cartItem.quantity }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        cartItems: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.cartItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cartItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cartItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cartItem-info {
    margin-top: 0px;
}

.cartItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cartItem-details p {
    margin-top: 0px;
    text-align: left;
}

.cartItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cartItem-image {
	height: 200px;

}

.cartItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
