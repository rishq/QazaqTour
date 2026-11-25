package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h120 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[r020.b.values().length];
        try {
            iArr[r020.b.Trail.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[r020.b.Map.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[r020.b.Recording.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[x120.values().length];
        try {
            iArr2[x120.Map.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[x120.Trail.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[x120.Recording.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr2;
    }
}
