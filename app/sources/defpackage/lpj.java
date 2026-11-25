package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lpj extends unh implements Function2 {
    public final /* synthetic */ npj h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ Function0 l;
    public final /* synthetic */ Integer m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;
    public final /* synthetic */ byte s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lpj(npj npjVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Integer num, int i, int i2, int i3, int i4, int i5, int i6) {
        super(2);
        this.h = npjVar;
        this.i = function0;
        this.j = function1;
        this.k = function2;
        this.l = function3;
        this.m = num;
        this.n = i;
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = i5;
        this.s = i6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.h.g(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, (rk5) obj, this.r | 1, this.s);
        return Unit.a;
    }
}
