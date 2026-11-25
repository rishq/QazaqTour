package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class e1 implements Function0 {
    public final /* synthetic */ byte b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public e1(Function2 function2, ukl uklVar, int i, to6 to6Var, e1i e1iVar) {
        this.b = (byte) 2;
        this.d = function2;
        this.e = uklVar;
        this.c = i;
        this.f = to6Var;
        this.g = e1iVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int size;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 1;
        Continuation continuation = null;
        Object obj = this.g;
        Object obj2 = this.f;
        int i = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                xh xhVar = (xh) obj4;
                b1 b1Var = (b1) obj3;
                s4 s4Var = (s4) obj2;
                cf1 cf1Var = (cf1) obj;
                boolean z = s4Var instanceof xlr;
                if (z) {
                    size = ((xlr) s4Var).p.size();
                } else {
                    size = s4Var instanceof emr ? ((emr) s4Var).p.size() : 0;
                }
                if (z) {
                    if (c8j.Q((xlr) s4Var)) {
                        b2 = 1;
                    }
                } else if (s4Var instanceof emr) {
                    if (c8j.R((emr) s4Var)) {
                        b2 = 1;
                    }
                } else {
                    if (!(s4Var instanceof jlr)) {
                        throw new UnsupportedOperationException("Unsupported message: " + s4Var.getClass());
                    }
                    enr enrVar = (enr) b1Var;
                    if (enrVar.i == elr.ENUM_CLASS) {
                        b2 = 2;
                    } else if (enrVar.j) {
                        b2 = 1;
                    }
                }
                return xhVar.E(b1Var, s4Var, cf1Var, size + b2 + i);
            case 1:
                ln1.f0((to6) obj4, null, null, new deo((e1i) obj, i, continuation, b2), 3);
                ((Function1) obj3).invoke(((qdo) obj2).getDestination());
                return Unit.a;
            default:
                ((Function2) obj4).invoke((ukl) obj3, Integer.valueOf(i));
                ln1.f0((to6) obj2, null, null, new deo((e1i) obj, i, continuation, b3), 3);
                return Unit.a;
        }
    }

    public /* synthetic */ e1(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = i;
    }
}
