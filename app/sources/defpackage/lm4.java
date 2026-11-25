package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lm4 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lm4(Object obj, Object obj2, int i, byte b) {
        super(2);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        Object obj3 = this.k;
        Object obj4 = this.j;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                ((mm4) obj4).a((nth) obj3, rk5Var, i | 1);
                break;
            case 1:
                wv7.h(obj4, (Function2) obj3, rk5Var, i | 1);
                break;
            case 2:
                ((iyc) obj4).a((nth) obj3, rk5Var, i | 1);
                break;
            case 3:
                ((ybi) obj4).a((nth) obj3, rk5Var, i | 1);
                break;
            case 4:
                ((mxr) obj4).a((nth) obj3, rk5Var, i | 1);
                break;
            default:
                ((cyx) obj4).a((nth) obj3, rk5Var, i | 1);
                break;
        }
        return Unit.a;
    }
}
