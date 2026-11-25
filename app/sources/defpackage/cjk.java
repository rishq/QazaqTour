package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cjk extends unh implements Function2 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cjk(lxr lxrVar, int i) {
        super(2);
        this.j = lxrVar;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        byte b2 = this.i;
        Object obj3 = this.j;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                fti.j((p2x) obj3, rk5Var, 1, b2);
                break;
            default:
                ((lxr) obj3).a(rk5Var, b2 | 1);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cjk(p2x p2xVar, int i, int i2) {
        super(2);
        this.j = p2xVar;
        this.i = i2;
    }
}
