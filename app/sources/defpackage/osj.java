package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class osj extends unh implements Function2 {
    public final /* synthetic */ psj h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ aso j;
    public final /* synthetic */ zy k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ Function2 n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osj(psj psjVar, o7l o7lVar, aso asoVar, zy zyVar, boolean z, boolean z2, Function2 function2, int i) {
        super(2);
        this.h = psjVar;
        this.i = o7lVar;
        this.j = asoVar;
        this.k = zyVar;
        this.l = z;
        this.m = z2;
        this.n = function2;
        this.o = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.h.a(this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, this.o | 1);
        return Unit.a;
    }
}
