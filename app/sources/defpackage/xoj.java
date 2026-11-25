package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xoj extends unh implements Function2 {
    public final /* synthetic */ npj h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ aso j;
    public final /* synthetic */ long k;
    public final /* synthetic */ c4e l;
    public final /* synthetic */ d4e m;
    public final /* synthetic */ gh5 n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xoj(npj npjVar, o7l o7lVar, aso asoVar, long j, c4e c4eVar, d4e d4eVar, gh5 gh5Var, int i) {
        super(2);
        this.h = npjVar;
        this.i = o7lVar;
        this.j = asoVar;
        this.k = j;
        this.l = c4eVar;
        this.m = d4eVar;
        this.n = gh5Var;
        this.o = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.h.b(this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, this.o | 1);
        return Unit.a;
    }
}
