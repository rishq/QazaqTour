package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m81 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ byte j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m81(byte b, int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = obj4;
        this.i = i;
        this.j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Object obj6 = this.k;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                o81.a((ewq) obj6, (Function0) obj5, (fwq) obj4, (gh5) obj3, (rk5) obj, p45.i0(i | 1), this.j);
                break;
            case 1:
                ((Number) obj2).intValue();
                ((l5k) obj6).a((o7l) obj5, (aso) obj4, (zy) obj3, (rk5) obj, i | 1, this.j);
                break;
            default:
                ((Number) obj2).intValue();
                chj.e((String) obj6, (fkw) obj5, (tth) obj4, (pfx) obj3, (rk5) obj, i | 1, this.j);
                break;
        }
        return Unit.a;
    }
}
