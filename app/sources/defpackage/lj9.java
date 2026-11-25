package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lj9 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj9(Object obj, Object obj2, Object obj3, int i, byte b) {
        super(2);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.i = i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a7  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                wv7.g(obj5, obj4, (Function2) obj3, (rk5) obj, i | 1);
                break;
            case 1:
                ((Number) obj2).intValue();
                ((npj) obj5).c((mpj) obj4, (hpj) obj3, (rk5) obj, i | 1);
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                if ((((Number) obj2).intValue() & 11) == 2) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        p45.e(null, null, null, null, null, null, false, new bpj((List) obj5, (npj) obj4, i, (Function1) obj3), rk5Var, 0);
                    }
                } else {
                    p45.e(null, null, null, null, null, null, false, new bpj((List) obj5, (npj) obj4, i, (Function1) obj3), rk5Var, 0);
                }
                break;
            case 3:
                ((Number) obj2).intValue();
                f6j.c(obj5, obj4, (y3e) obj3, (rk5) obj, i | 1);
                break;
            case 4:
                ((Number) obj2).intValue();
                s7j.b((nth) obj5, (uhl) obj4, (String) obj3, (rk5) obj, i | 1);
                break;
            case 5:
                ((Number) obj2).intValue();
                egj.y((ntw) obj5, (String) obj4, (mxr) obj3, (rk5) obj, i | 1);
                break;
            case 6:
                ((Number) obj2).intValue();
                ghj.r((o7l) obj5, (xxu) obj4, (gh5) obj3, (rk5) obj, i | 1);
                break;
            case 7:
                ((Number) obj2).intValue();
                jq6.l((ehx) obj5, (o7l) obj4, (Function2) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Number) obj2).intValue();
                e9j.z((ntw) obj5, (String) obj4, (cyx) obj3, (rk5) obj, i | 1);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj9(List list, npj npjVar, int i, Function1 function1) {
        super(2);
        this.h = (byte) 2;
        this.j = list;
        this.k = npjVar;
        this.i = i;
        this.l = function1;
    }
}
