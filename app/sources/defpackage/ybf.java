package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ybf {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[zbf.values().length];
        try {
            iArr[zbf.Cover.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zbf.Main.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zbf.Sections.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zbf.Trails.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[zbf.Recommendations.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
