package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pj3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pj3(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                rj3.a((o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                n0i n0iVar = (n0i) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wyg wygVarE = n0iVar.b.a.e(i);
                    ((l0i) wygVarE.c).c.invoke(n0iVar.c, Integer.valueOf(i - wygVarE.a), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 2:
                rzo rzoVar = (rzo) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wyg wygVarE2 = rzoVar.b.b().e(i);
                    ((mzo) wygVarE2.c).b.invoke(wzo.a, Integer.valueOf(i - wygVarE2.a), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                j740.k((tfg) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                uq50.e((z2v) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
