<template> 


    <div>
        <div class="row card-container">
            <div class="col cart-card" v-for="cart in carts" :key="cart.cartId">
                <div class="cart-info">
                
                         <div class="cart-image">
                            <img :src="require('@/assets/a01.png')" alt="Cart image" class="cart-img" />
                        </div>

        		<div class="cart-name"><a :href="'#cart/' +  cart.cartId"  target="_blank" class="cart-link">{{ cart.creationDate }}</a></div>
		  	  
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
        carts: Array,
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

.cart-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.cart-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.cart-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.cart-info {
    margin-top: 0px;
}

.cart-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.cart-details p {
    margin-top: 0px;
    text-align: left;
}

.cart-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.cart-image {
	height: 200px;

}

.cart-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
