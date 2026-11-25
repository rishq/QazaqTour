package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class hpt {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[m8g.values().length];
        try {
            iArr[m8g.ExtraSmall.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[m8g.Small.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[m8g.Medium.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[m8g.Large.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[m8g.ExtraLarge.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
