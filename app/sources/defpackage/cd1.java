package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cd1 extends unh implements Function2 {
    public final /* synthetic */ pp00 h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ o7l j;
    public final /* synthetic */ ipa k;
    public final /* synthetic */ w1b l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ y3e n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd1(pp00 pp00Var, Function1 function1, o7l o7lVar, ipa ipaVar, w1b w1bVar, Function2 function2, y3e y3eVar, int i) {
        super(2);
        this.h = pp00Var;
        this.i = function1;
        this.j = o7lVar;
        this.k = ipaVar;
        this.l = w1bVar;
        this.m = function2;
        this.n = y3eVar;
        this.o = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        j740.a(this.h, this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, p45.i0(this.o | 1));
        return Unit.a;
    }
}
