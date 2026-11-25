package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z6i implements sjw {
    public static final z6i c = new z6i(40, 8);
    public static final z6i d = new z6i(30, 5);
    public final byte a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ z6i(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.sjw
    public int a(int i) {
        byte b = this.a;
        return i <= b ? i : ((i - b) * this.b) + b;
    }

    @Override // defpackage.sjw
    public int b(int i) {
        byte b = this.a;
        if (i <= b) {
            return i;
        }
        double d2 = b;
        return gmk.a(((((double) i) - d2) / ((double) this.b)) + d2);
    }
}
