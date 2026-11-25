package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b5p {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[a5p.b.EnumC0000b.values().length];
        try {
            iArr[a5p.b.EnumC0000b.Caution.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[a5p.b.EnumC0000b.Information.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[a5p.b.EnumC0000b.Closure.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[a5p.b.EnumC0000b.Danger.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
