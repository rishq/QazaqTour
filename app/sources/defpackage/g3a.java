package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g3a implements sjw {
    public static final g3a c = new g3a(30, 300);
    public static final g3a d = new g3a(100, 1000);
    public final byte a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public g3a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sjw
    public final int a(int i) {
        int i2;
        if (i <= 10) {
            i2 = this.a;
        } else {
            i -= 9;
            i2 = this.b;
        }
        return i * i2;
    }

    @Override // defpackage.sjw
    public final int b(int i) {
        short s = this.b;
        return i <= s ? gmk.a(((double) i) / ((double) this.a)) : gmk.a((((double) i) / ((double) s)) + 9.0d);
    }
}
