package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class s6n implements Function1 {
    public final /* synthetic */ byte b;
    public final q3y c;

    public /* synthetic */ s6n(q3y q3yVar, byte b) {
        this.b = b;
        this.c = q3yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        q3y q3yVar = this.c;
        switch (b) {
            case 0:
                evd evdVar = (evd) obj;
                evdVar.getClass();
                return new baa((z9l) q3yVar.c, evdVar);
            default:
                t6n t6nVar = (t6n) obj;
                t6nVar.getClass();
                jn4 jn4Var = t6nVar.a;
                List list = t6nVar.b;
                if (jn4Var.c) {
                    qfu.k(jn4Var, "Unresolved local class: ");
                    return null;
                }
                jn4 jn4VarE = jn4Var.e();
                on4 on4VarB = jn4VarE != null ? q3yVar.B(jn4VarE, CollectionsKt.Q(1, list)) : (on4) ((ybj) q3yVar.d).invoke(jn4Var.a);
                boolean zG = jn4Var.g();
                fcj fcjVar = (fcj) q3yVar.b;
                ckl cklVarF = jn4Var.f();
                Integer num = (Integer) CollectionsKt.firstOrNull(list);
                return new u6n(fcjVar, on4VarB, cklVarF, zG, num != null ? num.intValue() : 0);
        }
    }
}
