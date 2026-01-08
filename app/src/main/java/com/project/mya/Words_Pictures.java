package com.project.mya;

import java.util.ArrayList;

public class Words_Pictures {
    String name;
    Integer add;
    public Words_Pictures(){}
    public Words_Pictures(String n, Integer i){
        this.name=n;
        this.add=i;
    }
    public String getName(){ return name;}
    public Integer getAdd(){ return add;}

    public ArrayList<Words_Pictures> setPics(){
        ArrayList<Words_Pictures> pics=new ArrayList<>();
        pics.add(new Words_Pictures("apple", R.drawable.apple));
        pics.add(new Words_Pictures("banana", R.drawable.banana));
        pics.add(new Words_Pictures("black_pepper", R.drawable.black_papper));
        pics.add(new Words_Pictures("bread", R.drawable.bread));
        pics.add(new Words_Pictures("butter", R.drawable.butter));
        pics.add(new Words_Pictures("cabbage", R.drawable.cabbage));
        pics.add(new Words_Pictures("cake", R.drawable.cake));
        pics.add(new Words_Pictures("carrot", R.drawable.carrot));
        pics.add(new Words_Pictures("cheese", R.drawable.chease));
        pics.add(new Words_Pictures("chicken", R.drawable.chicken));
        pics.add(new Words_Pictures("chips", R.drawable.chips));
        pics.add(new Words_Pictures("chocolate", R.drawable.chocolate));
        pics.add(new Words_Pictures("coffee", R.drawable.coffee));
        pics.add(new Words_Pictures("cookies", R.drawable.cookies));
        pics.add(new Words_Pictures("cucumber", R.drawable.cucumber));
        pics.add(new Words_Pictures("dairy", R.drawable.dairy));
        pics.add(new Words_Pictures("egg", R.drawable.egg));
        pics.add(new Words_Pictures("fish", R.drawable.fish));
        pics.add(new Words_Pictures("flour", R.drawable.flour));
        pics.add(new Words_Pictures("fruits", R.drawable.fruits));
        pics.add(new Words_Pictures("garlic", R.drawable.garlic));
        pics.add(new Words_Pictures("grapes", R.drawable.grapes));
        pics.add(new Words_Pictures("grill", R.drawable.grill));
        pics.add(new Words_Pictures("ice", R.drawable.ice));
        pics.add(new Words_Pictures("ice_cream", R.drawable.ice_cream));
        pics.add(new Words_Pictures("juice", R.drawable.juice));
        pics.add(new Words_Pictures("lemon", R.drawable.lemon));
        pics.add(new Words_Pictures("mango", R.drawable.mango));
        pics.add(new Words_Pictures("meat", R.drawable.meat));
        pics.add(new Words_Pictures("melon", R.drawable.melon));
        pics.add(new Words_Pictures("milk", R.drawable.milk));
        pics.add(new Words_Pictures("mushrooms", R.drawable.mushrooms));
        pics.add(new Words_Pictures("noodles", R.drawable.noodles));
        pics.add(new Words_Pictures("oil", R.drawable.oil));
        pics.add(new Words_Pictures("olives", R.drawable.olives));
        pics.add(new Words_Pictures("onion", R.drawable.onion));
        pics.add(new Words_Pictures("orange", R.drawable.orange));
        pics.add(new Words_Pictures("pareve", R.drawable.parve));
        pics.add(new Words_Pictures("peach", R.drawable.peach));
        pics.add(new Words_Pictures("pepper", R.drawable.pepper));
        pics.add(new Words_Pictures("pie", R.drawable.pie));
        pics.add(new Words_Pictures("pineapple", R.drawable.pineapple));
        pics.add(new Words_Pictures("pizza", R.drawable.pizza));
        pics.add(new Words_Pictures("potato", R.drawable.potato));
        pics.add(new Words_Pictures("rice", R.drawable.rice));
        pics.add(new Words_Pictures("salad", R.drawable.salad));
        pics.add(new Words_Pictures("salt", R.drawable.salt));
        pics.add(new Words_Pictures("sauce", R.drawable.sauce));
        pics.add(new Words_Pictures("soup", R.drawable.soup));
        pics.add(new Words_Pictures("strawberry", R.drawable.strawberry));
        pics.add(new Words_Pictures("sugar", R.drawable.sugar));
        pics.add(new Words_Pictures("tea", R.drawable.tea));
        pics.add(new Words_Pictures("tomato", R.drawable.tomato));
        pics.add(new Words_Pictures("vegetables", R.drawable.vegetables));
        pics.add(new Words_Pictures("water", R.drawable.water));
        pics.add(new Words_Pictures("watermelon", R.drawable.watermelon));
        pics.add(new Words_Pictures("wine", R.drawable.wine));
        return pics;
    }

}
