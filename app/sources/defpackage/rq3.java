package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rq3 extends hbo implements Serializable {
    public final t3e b;
    public final hbo c;

    public rq3(t3e t3eVar, hbo hboVar) {
        t3eVar.getClass();
        this.b = t3eVar;
        this.c = hboVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        t3e t3eVar = this.b;
        return this.c.compare(t3eVar.apply(obj), t3eVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rq3)) {
            return false;
        }
        rq3 rq3Var = (rq3) obj;
        return this.b.equals(rq3Var.b) && this.c.equals(rq3Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c});
    }

    public final String toString() {
        return this.c + ".onResultOf(" + this.b + ")";
    }
}
