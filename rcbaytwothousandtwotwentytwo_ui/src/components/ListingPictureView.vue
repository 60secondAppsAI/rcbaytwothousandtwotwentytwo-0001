<template> 


    <div>
        <div class="row card-container">
            <div class="col listing-card" v-for="listing in listings" :key="listing.listingId">
                <div class="listing-info">
                
                         <div class="listing-image">
                            <img :src="require('@/assets/a01.png')" alt="Listing image" class="listing-img" />
                        </div>

        		<div class="listing-name"><a :href="'#listing/' +  listing.listingId"  target="_blank" class="listing-link">{{ listing.creationDate }}</a></div>
		  	        		<div class="listing-detail">{{ listing.endDate }}</div>
	        		<div class="listing-detail">{{ listing.startingBid }}</div>
	  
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
        listings: Array,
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

.listing-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.listing-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.listing-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.listing-info {
    margin-top: 0px;
}

.listing-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.listing-details p {
    margin-top: 0px;
    text-align: left;
}

.listing-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.listing-image {
	height: 200px;

}

.listing-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
