package com.gildedrose;

public class BackstagePass  extends ShelfItem {
    BackstagePass(Item item) { super(item); }
    protected void updateQuality() {
        if (hasPassedSellByDate(item)) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(item, backstagePassIncrease(item.sellIn));
    }

    private int backstagePassIncrease(int daysToConcert) {
        if (daysToConcert <= BACKSTAGE_TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= BACKSTAGE_DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
    
}
