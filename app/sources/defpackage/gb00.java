package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gb00 {
    public final ke10 a;
    public final b5i b;

    public gb00(ke10 ke10Var, b5i b5iVar) {
        ke10Var.getClass();
        b5iVar.getClass();
        this.a = ke10Var;
        this.b = b5iVar;
    }

    public final Object a(r30 r30Var, long j, hc00 hc00Var) {
        if (r30Var != null) {
            long j2 = r30Var.a;
            if (j2 != j) {
                v78 v78Var = (v78) this.b;
                b40 b40VarT = v78Var.t(j2, false);
                b40.c cVarM29boximpl = b40VarT != null ? b40.c.m29boximpl(b40.c.m30constructorimpl(b40VarT.getLocalId())) : null;
                b40 b40VarT2 = v78Var.t(j, false);
                b40.c cVarM29boximpl2 = b40VarT2 != null ? b40.c.m29boximpl(b40.c.m30constructorimpl(b40VarT2.getLocalId())) : null;
                if (cVarM29boximpl != null && cVarM29boximpl2 != null) {
                    Object objG0 = ((v1k) this.a).g0(cVarM29boximpl.m35unboximpl(), cVarM29boximpl2.m35unboximpl(), j, hc00Var);
                    if (objG0 == vo6.COROUTINE_SUSPENDED) {
                        return objG0;
                    }
                }
            }
        }
        return Unit.a;
    }
}
