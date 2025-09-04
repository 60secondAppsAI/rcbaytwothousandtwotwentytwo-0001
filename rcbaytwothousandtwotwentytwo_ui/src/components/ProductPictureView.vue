<template> 


    <div>
        <div class="row card-container">
            <div class="col product-card" v-for="product in products" :key="product.productId">
                <div class="product-info">
                
                         <div class="product-image">
                            <img :src="require('@/assets/a01.png')" alt="Product image" class="product-img" />
                        </div>

        		<div class="product-name"><a :href="'#product/' +  product.productId"  target="_blank" class="product-link">{{ product.productName }}</a></div>
		  	        		<div class="product-detail">{{ product.description }}</div>
	        		<div class="product-detail">{{ product.price }}</div>
	        		<div class="product-detail">{{ product.stock }}</div>
	  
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
        products: Array,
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

.product-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.product-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.product-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.product-info {
    margin-top: 0px;
}

.product-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.product-details p {
    margin-top: 0px;
    text-align: left;
}

.product-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.product-image {
	height: 200px;

}

.product-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
