package com.gildedrose;

public class NormalItem extends ShelfItem {
    NormalItem(Item item) { super(item); }
    protected void updateQuality() { decreaseQuality(item, hasPassedSellByDate(item) ? 2 : 1); }    
    
}
