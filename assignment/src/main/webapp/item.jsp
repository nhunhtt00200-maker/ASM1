<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<style>
    .item {
        border-radius: 3rem;
        width: 25rem;
    
    }

    .image {
        margin: 2rem;
        padding: 5rem;
        border: 3px solid rgb(235, 154, 178);
        text-align: center;
        background-color: rgb(255, 242, 215);
        border-radius: 2rem;
    }

    .name {
        background-color: rgb(158, 194, 198);
        color: white;
        text-align: center;
        width: 100%;
        padding: 2rem;
        box-sizing: border-box;
        text-transform: uppercase;
    }

</style>
<div class="item">
    <div class="box">
        <div class="image">
            ${param.image}
        </div>
    </div>
    <div class="name">
        ${param.name}
    </div>
</div>
