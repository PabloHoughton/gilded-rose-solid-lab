package com.gildedrose;

public class ConjuredItem  extends ShelfItem {
    ConjuredItem(Item item) { super(item); }
    protected void updateQuality() { decreaseQuality(item, hasPassedSellByDate(item) ? 4 : 2); }
    
}
