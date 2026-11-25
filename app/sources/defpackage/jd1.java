package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jd1 extends unh implements Function2 {
    public final /* synthetic */ y05 h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ o7l j;
    public final /* synthetic */ ipa k;
    public final /* synthetic */ w1b l;
    public final /* synthetic */ String m;
    public final /* synthetic */ gh5 n;
    public final /* synthetic */ int o;
    public final /* synthetic */ byte p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jd1(y05 y05Var, boolean z, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, int i, int i2) {
        super(2);
        this.h = y05Var;
        this.i = z;
        this.j = o7lVar;
        this.k = ipaVar;
        this.l = w1bVar;
        this.m = str;
        this.n = gh5Var;
        this.o = i;
        this.p = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        j740.b(this.h, this.i, this.j, this.k, this.l, this.m, this.n, (rk5) obj, p45.i0(this.o | 1), this.p);
        return Unit.a;
    }
}
