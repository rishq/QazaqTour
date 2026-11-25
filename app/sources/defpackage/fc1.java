package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fc1 extends unh implements Function2 {
    public final /* synthetic */ pp00 h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ zy k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ gh5 m;
    public final /* synthetic */ int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc1(pp00 pp00Var, o7l o7lVar, Function1 function1, zy zyVar, Function1 function2, gh5 gh5Var, int i) {
        super(2);
        this.h = pp00Var;
        this.i = o7lVar;
        this.j = function1;
        this.k = zyVar;
        this.l = function2;
        this.m = gh5Var;
        this.n = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        oo3.a(this.h, this.i, this.j, this.k, this.l, this.m, (rk5) obj, p45.i0(this.n | 1));
        return Unit.a;
    }
}
