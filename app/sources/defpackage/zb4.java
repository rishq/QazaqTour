package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zb4 extends znx implements Comparable {
    public long l;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zb4 zb4Var = (zb4) obj;
        if (e(4) != zb4Var.e(4)) {
            return e(4) ? 1 : -1;
        }
        long j = this.h - zb4Var.h;
        if (j == 0) {
            j = this.l - zb4Var.l;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
