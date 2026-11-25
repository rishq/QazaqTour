package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class r1h {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[UpsellTrigger.Behavioral.values().length];
        try {
            iArr[UpsellTrigger.Behavioral.TrailAddedToSavedTDP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.BackpackingTrailSaved.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[UpsellTrigger.Behavioral.BackpackingTrailDownloaded.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[q1h.values().length];
        try {
            iArr2[q1h.Free.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[q1h.OwnsPlus.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
