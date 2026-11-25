package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s84 extends p3 implements c94 {
    public final fgh c;
    public final t84 d;
    public final boolean e;
    public final hlg f;

    public s84(fgh fghVar, t84 t84Var, boolean z) {
        super(r84.b);
        this.c = fghVar;
        this.d = t84Var;
        this.e = z;
        this.f = new hlg(y9a.b);
    }

    @Override // defpackage.p3
    public final p3 L(boolean z) {
        return z == this.e ? this : new s84(this.c, this.d, z);
    }

    @Override // defpackage.p3
    public final boolean equals(Object obj) {
        if (!(obj instanceof s84)) {
            return false;
        }
        s84 s84Var = (s84) obj;
        return Intrinsics.f(this.c, s84Var.c) && this.d == s84Var.d && this.e == s84Var.e;
    }

    @Override // defpackage.fgh
    public final boolean f() {
        return this.e;
    }

    @Override // defpackage.fgh
    public final List getArguments() {
        return y9a.b;
    }

    @Override // defpackage.p3
    public final int hashCode() {
        fgh fghVar = this.c;
        int iHashCode = fghVar != null ? fghVar.hashCode() : 0;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // defpackage.p3
    public final xvh n() {
        return this.f;
    }

    @Override // defpackage.fgh
    public final peh o() {
        return null;
    }

    @Override // defpackage.p3
    public final String toString() {
        return this.d.toString();
    }
}
