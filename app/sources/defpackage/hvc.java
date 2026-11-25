package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hvc implements x6c {
    @Override // defpackage.x6c
    public final v6c a() {
        return v6c.BOTH;
    }

    @Override // defpackage.x6c
    public final w6c b(cw3 cw3Var, cw3 cw3Var2, x9l x9lVar) {
        cw3Var.getClass();
        cw3Var2.getClass();
        if (!(cw3Var2 instanceof ekr) || !(cw3Var instanceof ekr)) {
            return w6c.UNKNOWN;
        }
        ekr ekrVar = (ekr) cw3Var2;
        ekr ekrVar2 = (ekr) cw3Var;
        if (!Intrinsics.f(ekrVar.getName(), ekrVar2.getName())) {
            return w6c.UNKNOWN;
        }
        if (dl5.I(ekrVar) && dl5.I(ekrVar2)) {
            return w6c.OVERRIDABLE;
        }
        return (dl5.I(ekrVar) || dl5.I(ekrVar2)) ? w6c.INCOMPATIBLE : w6c.UNKNOWN;
    }
}
