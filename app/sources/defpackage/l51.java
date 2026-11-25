package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l51 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ byte j;
    public final /* synthetic */ b4e k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ b4e m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l51(b4e b4eVar, Object obj, b4e b4eVar2, int i, int i2, byte b) {
        super(2);
        this.h = b;
        this.k = b4eVar;
        this.l = obj;
        this.m = b4eVar2;
        this.i = i;
        this.j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        b4e b4eVar = this.m;
        Object obj3 = this.l;
        b4e b4eVar2 = this.k;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                dl5.j((Function0) b4eVar2, (vd9) obj3, (gh5) b4eVar, (rk5) obj, p45.i0(i | 1), this.j);
                break;
            default:
                ((Number) obj2).intValue();
                szr.b((Function1) b4eVar2, (o7l) obj3, (Function1) b4eVar, (rk5) obj, p45.i0(i | 1), this.j);
                break;
        }
        return Unit.a;
    }
}
