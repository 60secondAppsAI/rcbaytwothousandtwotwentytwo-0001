<template> 


    <div>
        <div class="row card-container">
            <div class="col promotion-card" v-for="promotion in promotions" :key="promotion.promotionId">
                <div class="promotion-info">
                
                         <div class="promotion-image">
                            <img :src="require('@/assets/a01.png')" alt="Promotion image" class="promotion-img" />
                        </div>

        		<div class="promotion-name"><a :href="'#promotion/' +  promotion.promotionId"  target="_blank" class="promotion-link">{{ promotion.discountPercentage }}</a></div>
		  	        		<div class="promotion-detail">{{ promotion.startDate }}</div>
	        		<div class="promotion-detail">{{ promotion.endDate }}</div>
	  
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
        promotions: Array,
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

.promotion-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.promotion-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.promotion-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.promotion-info {
    margin-top: 0px;
}

.promotion-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.promotion-details p {
    margin-top: 0px;
    text-align: left;
}

.promotion-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.promotion-image {
	height: 200px;

}

.promotion-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
