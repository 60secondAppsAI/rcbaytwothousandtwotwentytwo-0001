<template> 


    <div>
        <div class="row card-container">
            <div class="col seller-card" v-for="seller in sellers" :key="seller.sellerId">
                <div class="seller-info">
                
                         <div class="seller-image">
                            <img :src="require('@/assets/a01.png')" alt="Seller image" class="seller-img" />
                        </div>

        		<div class="seller-name"><a :href="'#seller/' +  seller.sellerId"  target="_blank" class="seller-link">{{ seller.storeName }}</a></div>
		  	        		<div class="seller-detail">{{ seller.rating }}</div>
	  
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
        sellers: Array,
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

.seller-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.seller-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.seller-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.seller-info {
    margin-top: 0px;
}

.seller-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.seller-details p {
    margin-top: 0px;
    text-align: left;
}

.seller-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.seller-image {
	height: 200px;

}

.seller-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
