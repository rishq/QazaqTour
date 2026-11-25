package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hfz {
    public final long a;
    public final long b;
    public final boolean c;

    public hfz(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final hfz a(hfz hfzVar) {
        return new hfz(z1o.i(this.a, hfzVar.a), Math.max(this.b, hfzVar.b), this.c || hfzVar.c);
    }
}
