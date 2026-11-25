package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class apj extends unh implements Function2 {
    public final /* synthetic */ npj h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ aso j;
    public final /* synthetic */ zy k;
    public final /* synthetic */ long l;
    public final /* synthetic */ c4e m;
    public final /* synthetic */ d4e n;
    public final /* synthetic */ int o;
    public final /* synthetic */ byte p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public apj(npj npjVar, o7l o7lVar, aso asoVar, zy zyVar, long j, c4e c4eVar, d4e d4eVar, int i, int i2) {
        super(2);
        this.h = npjVar;
        this.i = o7lVar;
        this.j = asoVar;
        this.k = zyVar;
        this.l = j;
        this.m = c4eVar;
        this.n = d4eVar;
        this.o = i;
        this.p = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.h.a(this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, this.o | 1, this.p);
        return Unit.a;
    }
}
