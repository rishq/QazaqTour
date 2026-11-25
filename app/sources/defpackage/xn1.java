package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xn1 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ List i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn1(List list, byte b) {
        super(2);
        this.h = b;
        this.i = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        List list = this.i;
        switch (b) {
            case 0:
                try {
                    y8c.c().execute(new s41((Integer) obj2, list, (byte) 6));
                    break;
                } catch (Exception unused) {
                }
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        Function2 function2 = (Function2) list.get(i);
                        int iHashCode = Long.hashCode(wceVar.T);
                        jk5.j0.getClass();
                        p41 p41Var = ik5.c;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(p41Var);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                        function2.invoke(wceVar, 0);
                        wceVar.w(true);
                    }
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }
}
