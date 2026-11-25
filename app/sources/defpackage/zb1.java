package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zb1 extends unh implements Function2 {
    public final /* synthetic */ Object h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ zy k;
    public final /* synthetic */ String l;
    public final /* synthetic */ Function1 m;
    public final /* synthetic */ gh5 n;
    public final /* synthetic */ int o;
    public final /* synthetic */ byte p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zb1(Object obj, o7l o7lVar, Function1 function1, zy zyVar, String str, Function1 function2, gh5 gh5Var, int i, int i2) {
        super(2);
        this.h = obj;
        this.i = o7lVar;
        this.j = function1;
        this.k = zyVar;
        this.l = str;
        this.m = function2;
        this.n = gh5Var;
        this.o = i;
        this.p = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        oo3.b(this.h, this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, p45.i0(this.o | 1), this.p);
        return Unit.a;
    }
}
