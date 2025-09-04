<template> 


    <div>
        <div class="row card-container">
            <div class="col wishlistItem-card" v-for="wishlistItem in wishlistItems" :key="wishlistItem.wishlistItemId">
                <div class="wishlistItem-info">
                
                         <div class="wishlistItem-image">
                            <img :src="require('@/assets/a01.png')" alt="WishlistItem image" class="wishlistItem-img" />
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
        wishlistItems: Array,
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

.wishlistItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.wishlistItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.wishlistItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.wishlistItem-info {
    margin-top: 0px;
}

.wishlistItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.wishlistItem-details p {
    margin-top: 0px;
    text-align: left;
}

.wishlistItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.wishlistItem-image {
	height: 200px;

}

.wishlistItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
