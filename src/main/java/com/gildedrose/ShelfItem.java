package com.gildedrose;


abstract class ShelfItem {
     protected final Item item;
     protected static final int MIN_QUALITY = 0;
    protected static final int MAX_QUALITY = 50;
    protected static final int BACKSTAGE_DOUBLE_INCREASE_DAYS = 10;
    protected static final int BACKSTAGE_TRIPLE_INCREASE_DAYS = 5;
     ShelfItem(Item item) { this.item = item; }
     void endOfDay(){
        if (!item.name.equals("Sulfuras, Hand of Ragnaros")){
            updateQuality();
        item.sellIn = item.sellIn - 1;
        }
        
     }

     protected abstract void updateQuality();

    protected void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected void decreaseQuality(Item item, int amount) {

        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }

     protected boolean hasPassedSellByDate(Item item) {

        return item.sellIn <= 0;
    }
}

class ShelfItems {
    static ShelfItem of(Item item) { 
        if (item.name.equals("Aged Brie")) return new AgedBrie(item);
        if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) return new BackstagePass(item);
        if (item.name.startsWith("Conjured")) return new ConjuredItem(item);
        if (item.name.equals("Sulfuras, Hand of Ragnaros")) return new Sulfuras(item);
            return new NormalItem(item);

    }

}