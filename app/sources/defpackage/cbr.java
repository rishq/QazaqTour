package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cbr {
    public final id20 a;
    public final id20 b;
    public final int c;
    public final u9i d;
    public final id20 e;
    public final ArrayList f;
    public final ArrayList g;

    public cbr(id20 id20Var, id20 id20Var2, int i, u9i u9iVar, id20 id20Var3, ArrayList arrayList, ArrayList arrayList2) {
        this.a = id20Var;
        this.b = id20Var2;
        this.c = i;
        this.d = u9iVar;
        this.e = id20Var3;
        this.f = arrayList;
        this.g = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbr)) {
            return false;
        }
        cbr cbrVar = (cbr) obj;
        return this.a.equals(cbrVar.a) && this.b.equals(cbrVar.b) && this.c == cbrVar.c && this.d.equals(cbrVar.d) && this.e.equals(cbrVar.e) && this.f.equals(cbrVar.f) && this.g.equals(cbrVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + jwo.c(this.f, (this.e.hashCode() + ((this.d.hashCode() + d6e.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LookaheadResidualData(mean=");
        sb.append(this.a);
        sb.append(", stdDev=");
        sb.append(this.b);
        sb.append(", count=");
        sb.append(this.c);
        sb.append(", bestFit=");
        sb.append(this.d);
        sb.append(", strength=");
        sb.append(this.e);
        sb.append(", cycleHasRealisticSpeed=");
        sb.append(this.f);
        sb.append(", measurementNoise=");
        return jwo.k(")", sb, this.g);
    }
}
