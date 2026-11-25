package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j3w implements l3w {
    public final tjf a;
    public final tfg b;

    public j3w(tjf tjfVar) {
        this(tjfVar, isg.H(new vyv[0]));
    }

    @Override // defpackage.l3w
    public final tfg a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3w)) {
            return false;
        }
        j3w j3wVar = (j3w) obj;
        return Intrinsics.f(this.a, j3wVar.a) && Intrinsics.f(this.b, j3wVar.b);
    }

    @Override // defpackage.l3w
    public final tjf getHeader() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Loading(header=" + this.a + ", destinations=" + this.b + ")";
    }

    public j3w(tjf tjfVar, tfg tfgVar) {
        this.a = tjfVar;
        this.b = tfgVar;
    }
}
