package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class x79 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ x79(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0068  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.b) {
            case 0:
                ((jn4) obj).getClass();
                return ysw.P0;
            case 1:
                fw3 fw3Var = (fw3) obj;
                if (fw3Var.b() == ew3.DECLARATION) {
                    eh8 eh8VarH = fw3Var.h();
                    eh8VarH.getClass();
                    String str = v6h.a;
                    z = v6h.j.containsKey(w69.f((x9l) eh8VarH));
                }
                return Boolean.valueOf(z);
            case 2:
                return (fw3) obj;
            case 3:
                return (fw3) obj;
            case 4:
                ibw ibwVar = (ibw) obj;
                ibwVar.getClass();
                c7h c7hVar = lyq.b;
                ibwVar.c("java/util/Spliterator", c7hVar, c7hVar);
                jdt jdtVar = jdt.MustUse;
                return Unit.a;
            default:
                evd evdVar = (evd) obj;
                if (evdVar != null) {
                    return Boolean.valueOf(!evdVar.equals(j2x.y));
                }
                k530.l("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
                return null;
        }
    }
}
