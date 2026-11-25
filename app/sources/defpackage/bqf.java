package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bqf implements sjw {
    public static final bqf b = new bqf(300);
    public static final bqf c = new bqf(500);
    public final short a;

    /* JADX WARN: Multi-variable type inference failed */
    public bqf(int i) {
        this.a = i;
    }

    @Override // defpackage.sjw
    public final int a(int i) {
        return i * this.a;
    }

    @Override // defpackage.sjw
    public final int b(int i) {
        return gmk.a(((double) i) / ((double) this.a));
    }
}
