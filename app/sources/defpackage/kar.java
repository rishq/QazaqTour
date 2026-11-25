package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class kar {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[UpsellTrigger.Behavioral.values().length];
        try {
            iArr[UpsellTrigger.Behavioral.SecondPageView.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.TrailMapScreenshotDetected.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.MultipleDistinctTrailsViewed.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.BackpackingTrailSaved.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.BackpackingTrailDownloaded.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.TrailAddedToSavedTDP.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.SingleTrailViewedMultipleTimes.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.DrivingDirectionsTapped.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.TrailAddedToSaved.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.BackOnlineUpsell.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.PostNavCachedOfflineMap.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        a = iArr;
    }
}
