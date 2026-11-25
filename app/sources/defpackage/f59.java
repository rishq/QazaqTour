package defpackage;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f59 implements Function0 {
    public final /* synthetic */ byte b;
    public final g59 c;

    public /* synthetic */ f59(g59 g59Var, byte b) {
        this.b = b;
        this.c = g59Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        g59 g59Var = this.c;
        switch (b) {
            case 0:
                return xa20.d(g59Var.s());
            default:
                u2p u2pVarS = g59Var.s();
                t49 t49Var = g59Var.b;
                if (!(u2pVarS instanceof e3s) || !Intrinsics.f(xa20.h(t49Var), u2pVarS) || (!t49Var.b.c() && t49Var.I().b() != ew3.FAKE_OVERRIDE)) {
                    return (Type) t49Var.v().a().get(g59Var.c);
                }
                cfh cfhVarB = t49Var.B();
                ieh iehVar = cfhVarB instanceof ieh ? (ieh) cfhVarB : null;
                if (iehVar != null) {
                    return vbh.E(iehVar);
                }
                ktg.o(u2pVarS, "Cannot determine receiver Java type of inherited declaration: ");
                return null;
        }
    }
}
