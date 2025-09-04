<template> 


    <div>
        <div class="row card-container">
            <div class="col auction-card" v-for="auction in auctions" :key="auction.auctionId">
                <div class="auction-info">
                
                         <div class="auction-image">
                            <img :src="require('@/assets/a01.png')" alt="Auction image" class="auction-img" />
                        </div>

        		<div class="auction-name"><a :href="'#auction/' +  auction.auctionId"  target="_blank" class="auction-link">{{ auction.highestBid }}</a></div>
		  	  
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
        auctions: Array,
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

.auction-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.auction-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.auction-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.auction-info {
    margin-top: 0px;
}

.auction-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.auction-details p {
    margin-top: 0px;
    text-align: left;
}

.auction-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.auction-image {
	height: 200px;

}

.auction-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
