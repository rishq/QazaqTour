package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ckw implements yl5, Iterable, efh {
    public final bkw b;
    public final int c;
    public final int d;

    public ckw(bkw bkwVar, int i, int i2) {
        this.b = bkwVar;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ckw)) {
            return false;
        }
        ckw ckwVar = (ckw) obj;
        return ckwVar.c == this.c && ckwVar.d == this.d && ckwVar.b == this.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        bkw bkwVar = this.b;
        if (bkwVar.i != this.d) {
            dkw.e();
        }
        int i = this.c;
        bkwVar.B(i);
        return new a8f(bkwVar, i + 1, bkwVar.b[(i * 5) + 3] + i);
    }
}
