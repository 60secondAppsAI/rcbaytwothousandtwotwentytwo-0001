<template> 


    <div>
        <div class="row card-container">
            <div class="col category-card" v-for="category in categorys" :key="category.categoryId">
                <div class="category-info">
                
                         <div class="category-image">
                            <img :src="require('@/assets/a01.png')" alt="Category image" class="category-img" />
                        </div>

        		<div class="category-name"><a :href="'#category/' +  category.categoryId"  target="_blank" class="category-link">{{ category.categoryName }}</a></div>
		  	  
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
        categorys: Array,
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

.category-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.category-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.category-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.category-info {
    margin-top: 0px;
}

.category-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.category-details p {
    margin-top: 0px;
    text-align: left;
}

.category-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.category-image {
	height: 200px;

}

.category-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
