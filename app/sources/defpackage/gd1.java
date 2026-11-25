package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gd1 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ pp00 i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ o7l k;
    public final /* synthetic */ ipa l;
    public final /* synthetic */ w1b m;
    public final /* synthetic */ int n;
    public final /* synthetic */ y3e o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd1(pp00 pp00Var, Function1 function1, o7l o7lVar, ipa ipaVar, w1b w1bVar, y3e y3eVar, int i, byte b) {
        super(2);
        this.h = b;
        this.i = pp00Var;
        this.j = function1;
        this.k = o7lVar;
        this.l = ipaVar;
        this.m = w1bVar;
        this.o = y3eVar;
        this.n = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.n;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                gh5 gh5Var = (gh5) this.o;
                j740.e(this.i, this.j, this.k, this.l, this.m, gh5Var, (rk5) obj, p45.i0(i | 1));
                break;
            default:
                ((Number) obj2).intValue();
                j740.h(this.i, this.j, this.k, this.l, this.m, this.o, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
