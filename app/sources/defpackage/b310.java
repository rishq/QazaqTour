package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class b310 implements Function1 {
    public final /* synthetic */ byte b;
    public final d310 c;

    public /* synthetic */ b310(d310 d310Var, byte b) {
        this.b = b;
        this.c = d310Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        d310 d310Var = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                iu iuVar = d310Var.a;
                jn4 jn4VarU = szr.u((dkl) iuVar.b, iIntValue);
                boolean z = jn4VarU.c;
                b79 b79Var = (b79) iuVar.a;
                if (!z) {
                    return vbh.u(b79Var.b, jn4VarU);
                }
                hn4 hn4Var = b79Var.t;
                Set set = hn4.c;
                return hn4Var.a(jn4VarU, null);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                iu iuVar2 = d310Var.a;
                jn4 jn4VarU2 = szr.u((dkl) iuVar2.b, iIntValue2);
                if (jn4VarU2.c) {
                    return null;
                }
                z9l z9lVar = ((b79) iuVar2.a).b;
                z9lVar.getClass();
                do4 do4VarU = vbh.u(z9lVar, jn4VarU2);
                if (do4VarU instanceof b89) {
                    return (b89) do4VarU;
                }
                return null;
            default:
                pmr pmrVar = (pmr) obj;
                pmrVar.getClass();
                return c8j.X(pmrVar, (p410) d310Var.a.d);
        }
    }
}
