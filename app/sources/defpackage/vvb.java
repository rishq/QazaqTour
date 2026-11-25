package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vvb implements wvb {
    public final tfg a;
    public final long b;

    public vvb(long j, tfg tfgVar) {
        this.a = tfgVar;
        this.b = j;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[RETURN] */
    public final int a() {
        Iterator it = this.a.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (v30.b(((l6i) it.next()).a.c.b, this.b)) {
                if (i < 0) {
                    return 0;
                }
                return i;
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vvb)) {
            return false;
        }
        vvb vvbVar = (vvb) obj;
        return this.a.equals(vvbVar.a) && v30.b(this.b, vvbVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "TrailCarousel(trails=" + this.a + ", focusedTrailId=" + v30.d(this.b) + ")";
    }
}
