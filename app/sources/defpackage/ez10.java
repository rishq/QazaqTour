package defpackage;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ez10 implements a4e {
    public final /* synthetic */ List b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ e020 d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ Function1 j;
    public final /* synthetic */ Function1 k;

    public ez10(List list, boolean z, e020 e020Var, Context context, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6) {
        this.b = list;
        this.c = z;
        this.d = e020Var;
        this.e = context;
        this.f = function1;
        this.g = function2;
        this.h = function3;
        this.i = function4;
        this.j = function5;
        this.k = function6;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        exh exhVar = (exh) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            c220 c220Var = (c220) this.b.get(iIntValue);
            wceVar.F0(-246740171);
            boolean z = this.c;
            e020 e020Var = this.d;
            fz10.g(c220Var, this.e, this.f, this.g, this.h, this.i, this.j, z && e020Var.h, e020Var.k, this.k, wceVar, 0);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
