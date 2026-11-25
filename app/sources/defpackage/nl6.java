package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes4.dex */
public final class nl6 implements Function2 {
    public final ClassLoader b;
    public final a410 c;
    public final Function0 d;
    public final els e;

    public nl6(ClassLoader classLoader, a410 a410Var, Function0 function0, els elsVar) {
        this.b = classLoader;
        this.c = a410Var;
        this.d = function0;
        this.e = elsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        p3 p3VarP;
        e01 e01Var;
        int iIntValue = ((Number) obj).intValue();
        qkh qkhVar = (qkh) obj2;
        qkhVar.getClass();
        if (qkhVar.equals(qkh.c)) {
            KTypeProjection.c.getClass();
            return KTypeProjection.d;
        }
        nkh nkhVar = qkhVar.b;
        if (nkhVar != null) {
            byte b = 1;
            if (this.d == null) {
                e01Var = null;
            } else {
                e01Var = new e01(new e6(this.e, (byte) 10), iIntValue, b);
            }
            p3VarP = wv7.P(nkhVar, this.b, this.c, true, e01Var);
        } else {
            p3VarP = null;
        }
        skh skhVar = qkhVar.a;
        return new KTypeProjection(p3VarP, skhVar != null ? wv7.R(skhVar) : null);
    }
}
