package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vs2 {
    public final otx a;
    public final otx b;
    public final ArrayList c;

    public vs2(otx otxVar, otx otxVar2, ArrayList arrayList) {
        if (otxVar == null) {
            k530.j("Null primarySurfaceEdge");
            throw null;
        }
        this.a = otxVar;
        if (otxVar2 == null) {
            k530.j("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = otxVar2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vs2)) {
            return false;
        }
        vs2 vs2Var = (vs2) obj;
        return this.a.equals(vs2Var.a) && this.b.equals(vs2Var.b) && this.c.equals(vs2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{primarySurfaceEdge=");
        sb.append(this.a);
        sb.append(", secondarySurfaceEdge=");
        sb.append(this.b);
        sb.append(", outConfigs=");
        return jwo.k("}", sb, this.c);
    }
}
