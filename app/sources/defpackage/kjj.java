package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class kjj implements Iterable, efh {
    public static final jjj d = new jjj(null);
    public final long b;
    public final long c;

    public kjj(long j, long j2) {
        this.b = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.c = j2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ljj(this.b, this.c);
    }
}
