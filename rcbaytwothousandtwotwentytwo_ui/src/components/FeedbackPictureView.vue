<template> 


    <div>
        <div class="row card-container">
            <div class="col feedback-card" v-for="feedback in feedbacks" :key="feedback.feedbackId">
                <div class="feedback-info">
                
                         <div class="feedback-image">
                            <img :src="require('@/assets/a01.png')" alt="Feedback image" class="feedback-img" />
                        </div>

        		<div class="feedback-name"><a :href="'#feedback/' +  feedback.feedbackId"  target="_blank" class="feedback-link">{{ feedback.buyerRemarks }}</a></div>
		  	  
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
        feedbacks: Array,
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

.feedback-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.feedback-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.feedback-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.feedback-info {
    margin-top: 0px;
}

.feedback-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.feedback-details p {
    margin-top: 0px;
    text-align: left;
}

.feedback-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.feedback-image {
	height: 200px;

}

.feedback-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
