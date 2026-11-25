package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class km4 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ String i;
    public final /* synthetic */ byte j;
    public final /* synthetic */ ntw k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ km4(ntw ntwVar, String str, Object obj, int i, byte b) {
        super(2);
        this.h = b;
        this.k = ntwVar;
        this.i = str;
        this.l = obj;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        byte b2 = this.j;
        Object obj3 = this.l;
        String str = this.i;
        ntw ntwVar = this.k;
        rk5 rk5Var = (rk5) obj;
        ((Number) obj2).intValue();
        switch (b) {
            case 0:
                nie.e((xje) ntwVar, str, (mm4) obj3, rk5Var, b2 | 1);
                break;
            case 1:
                d0f.g(ntwVar, str, (iyc) obj3, rk5Var, b2 | 1);
                break;
            default:
                yqk.l(ntwVar, str, (ybi) obj3, rk5Var, b2 | 1);
                break;
        }
        return Unit.a;
    }
}
