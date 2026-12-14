package com.gildedrose;


class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { super(item); }
    protected void updateQuality() { increaseQuality(item, hasPassedSellByDate(item) ? 2 : 1); }
}