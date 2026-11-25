package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jz6 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ b4e m;
    public final /* synthetic */ b4e n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz6(Object obj, Object obj2, Object obj3, b4e b4eVar, b4e b4eVar2, int i, byte b) {
        super(2);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = b4eVar;
        this.n = b4eVar2;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.i;
        b4e b4eVar = this.n;
        b4e b4eVar2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                keh.e((pp00) obj5, (o7l) obj4, (u2d) obj3, (Function1) b4eVar2, (gh5) b4eVar, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Number) obj2).intValue();
                ((npj) obj5).f((Function0) obj4, (Function0) obj3, (Function0) b4eVar2, (Function0) b4eVar, (rk5) obj, i | 1);
                break;
        }
        return Unit.a;
    }
}
