package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kd1 extends unh implements Function2 {
    public final /* synthetic */ zhl h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ ipa j;
    public final /* synthetic */ w1b k;
    public final /* synthetic */ String l;
    public final /* synthetic */ gh5 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public kd1(zhl zhlVar, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, int i, int i2) {
        super(2);
        this.h = zhlVar;
        this.i = o7lVar;
        this.j = ipaVar;
        this.k = w1bVar;
        this.l = str;
        this.m = gh5Var;
        this.n = i;
        this.o = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        j740.d(this.h, this.i, this.j, this.k, this.l, this.m, (rk5) obj, p45.i0(this.n | 1), this.o);
        return Unit.a;
    }
}
