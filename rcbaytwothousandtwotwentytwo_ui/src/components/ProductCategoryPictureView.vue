<template> 


    <div>
        <div class="row card-container">
            <div class="col productCategory-card" v-for="productCategory in productCategorys" :key="productCategory.productCategoryId">
                <div class="productCategory-info">
                
                         <div class="productCategory-image">
                            <img :src="require('@/assets/a01.png')" alt="ProductCategory image" class="productCategory-img" />
                        </div>

  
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
        productCategorys: Array,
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

.productCategory-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.productCategory-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.productCategory-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.productCategory-info {
    margin-top: 0px;
}

.productCategory-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.productCategory-details p {
    margin-top: 0px;
    text-align: left;
}

.productCategory-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.productCategory-image {
	height: 200px;

}

.productCategory-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
