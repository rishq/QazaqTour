package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s0n implements y84 {
    public final c410 b;
    public Function0 c;
    public final s0n d;
    public final t310 e;
    public final xvh f;

    public s0n(c410 c410Var, Function0 function0, s0n s0nVar, t310 t310Var) {
        c410Var.getClass();
        this.b = c410Var;
        this.c = function0;
        this.d = s0nVar;
        this.e = t310Var;
        this.f = myh.a(f2i.PUBLICATION, new a6h(this, (byte) 20));
    }

    @Override // defpackage.y210
    public final do4 C() {
        return null;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return false;
    }

    @Override // defpackage.y210
    public final Collection c() {
        Collection collection = (List) this.f.getValue();
        if (collection == null) {
            collection = y9a.b;
        }
        return collection;
    }

    @Override // defpackage.y210
    public final zkh d() {
        vmh vmhVarB = this.b.b();
        vmhVarB.getClass();
        return z7j.I(vmhVarB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!s0n.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        s0n s0nVar = (s0n) obj;
        s0n s0nVar2 = this.d;
        if (s0nVar2 != null) {
            this = s0nVar2;
        }
        s0n s0nVar3 = s0nVar.d;
        if (s0nVar3 != null) {
            obj = s0nVar3;
        }
        return this == obj;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return y9a.b;
    }

    public final int hashCode() {
        s0n s0nVar = this.d;
        return s0nVar != null ? s0nVar.hashCode() : super.hashCode();
    }

    @Override // defpackage.y84
    public final c410 n() {
        return this.b;
    }

    public final String toString() {
        return "CapturedType(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ s0n(c410 c410Var, g79 g79Var, t310 t310Var, int i) {
        this(c410Var, (i & 2) != 0 ? null : g79Var, (s0n) null, (i & 8) != 0 ? null : t310Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s0n(c410 c410Var, ArrayList arrayList) {
        this(c410Var, new g79(arrayList, (byte) 1), (t310) null, 8);
        c410Var.getClass();
    }
}
