package defpackage;

import com.mapbox.bindgen.Value;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class puh extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public puh(qa30 qa30Var, mk5 mk5Var, gh5 gh5Var) {
        super(2);
        this.h = (byte) 3;
        this.i = qa30Var;
        this.k = mk5Var;
        this.j = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.j;
        Object obj4 = this.k;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                bb20.e((o7l) obj5, (gh5) obj3, (mok) obj4, (rk5) obj, p45.i0(49));
                break;
            case 1:
                ((Number) obj2).intValue();
                s7j.a((Function2) obj5, (uhl) obj3, (String) obj4, (rk5) obj, 385);
                break;
            case 2:
                ((Number) obj2).intValue();
                egj.K((String) obj5, (String) obj3, (Value) obj4, (rk5) obj, 513);
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                qa30 qa30Var = (qa30) obj5;
                byte b2 = 0;
                byte b3 = 1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    a41 a41Var = qa30Var.b;
                    boolean zJ = wceVar.j(qa30Var);
                    Object objO0 = wceVar.o0();
                    Continuation continuation = null;
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new pa30(qa30Var, continuation, b2);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, a41Var, (Function2) objO0);
                    boolean zJ2 = wceVar.j(qa30Var);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new pa30(qa30Var, continuation, b3);
                        wceVar.R0(objO1);
                    }
                    isg.k(wceVar, a41Var, (Function2) objO1);
                    ((mk5) obj4).a(a41Var, (gh5) obj3, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ puh(Object obj, Object obj2, Object obj3, int i, byte b) {
        super(2);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }
}
