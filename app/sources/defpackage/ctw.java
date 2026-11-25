package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ctw implements yl5, Iterable, efh {
    public final bkw b;
    public final int c;
    public final yws d;

    public ctw(bkw bkwVar, int i, yce yceVar, yws ywsVar) {
        this.b = bkwVar;
        this.c = i;
        this.d = ywsVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ctw)) {
            return false;
        }
        ctw ctwVar = (ctw) obj;
        return ctwVar.c == this.c && ctwVar.b == this.b && ctwVar.d.equals(this.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.b.hashCode() + (this.c * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new btw(this.b, this.c, null, this.d);
    }
}
