package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ukj extends unh implements Function2 {
    public final /* synthetic */ elj h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;
    public final /* synthetic */ zh6 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ukj(elj eljVar, o7l o7lVar, boolean z, int i, s1t s1tVar, zh6 zh6Var, h82 h82Var, int i2, int i3, int i4) {
        super(2);
        this.h = eljVar;
        this.i = o7lVar;
        this.j = z;
        this.k = i;
        this.l = zh6Var;
        this.m = i2;
        this.n = i3;
        this.o = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        e78.b(this.h, this.i, this.j, this.k, this.l, (rk5) obj, p45.i0(this.m | 1), p45.i0(this.n), this.o);
        return Unit.a;
    }
}
