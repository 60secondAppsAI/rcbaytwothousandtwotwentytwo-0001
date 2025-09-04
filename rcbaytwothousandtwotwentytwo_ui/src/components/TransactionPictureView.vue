<template> 


    <div>
        <div class="row card-container">
            <div class="col transaction-card" v-for="transaction in transactions" :key="transaction.transactionId">
                <div class="transaction-info">
                
                         <div class="transaction-image">
                            <img :src="require('@/assets/a01.png')" alt="Transaction image" class="transaction-img" />
                        </div>

        		<div class="transaction-name"><a :href="'#transaction/' +  transaction.transactionId"  target="_blank" class="transaction-link">{{ transaction.transactionDate }}</a></div>
		  	  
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
        transactions: Array,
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

.transaction-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.transaction-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.transaction-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.transaction-info {
    margin-top: 0px;
}

.transaction-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.transaction-details p {
    margin-top: 0px;
    text-align: left;
}

.transaction-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.transaction-image {
	height: 200px;

}

.transaction-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
