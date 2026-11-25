package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class krl extends oul {
    public static final jrl Companion = new jrl();
    public static final xvh[] f;
    public final Long b;
    public final Long c;
    public final v77 d;
    public final qd0 e;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        f = new xvh[]{null, null, myh.a(f2iVar, new guk((byte) 23)), myh.a(f2iVar, new guk((byte) 24))};
    }

    public /* synthetic */ krl(int i, Long l, Long l2, v77 v77Var, qd0 qd0Var) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, irl.a.getDescriptor());
            throw null;
        }
        this.b = l;
        this.c = l2;
        this.d = v77Var;
        this.e = qd0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof krl)) {
            return false;
        }
        krl krlVar = (krl) obj;
        return Intrinsics.f(this.b, krlVar.b) && Intrinsics.f(this.c, krlVar.c) && this.d == krlVar.d && this.e == krlVar.e;
    }

    public final int hashCode() {
        Long l = this.b;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.c;
        return this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("CustomDetailsRoute(mapLocalId=", this.b, ", mapRemoteId=", this.c, ", loadConfig=");
        sbD.append(this.d);
        sbD.append(", entryPoint=");
        sbD.append(this.e);
        sbD.append(")");
        return sbD.toString();
    }

    public krl(Long l, Long l2, v77 v77Var, qd0 qd0Var) {
        v77Var.getClass();
        qd0Var.getClass();
        this.b = l;
        this.c = l2;
        this.d = v77Var;
        this.e = qd0Var;
    }
}
