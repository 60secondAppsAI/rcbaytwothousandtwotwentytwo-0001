<template> 


    <div>
        <div class="row card-container">
            <div class="col buyer-card" v-for="buyer in buyers" :key="buyer.buyerId">
                <div class="buyer-info">
                
                         <div class="buyer-image">
                            <img :src="require('@/assets/a01.png')" alt="Buyer image" class="buyer-img" />
                        </div>

        		<div class="buyer-name"><a :href="'#buyer/' +  buyer.buyerId"  target="_blank" class="buyer-link">{{ buyer.shippingAddress }}</a></div>
		  	        		<div class="buyer-detail">{{ buyer.paymentMethod }}</div>
	  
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
        buyers: Array,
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

.buyer-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.buyer-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.buyer-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.buyer-info {
    margin-top: 0px;
}

.buyer-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.buyer-details p {
    margin-top: 0px;
    text-align: left;
}

.buyer-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.buyer-image {
	height: 200px;

}

.buyer-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
