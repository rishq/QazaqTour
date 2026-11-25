package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kzo extends unh implements Function1 {
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ lzo i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzo(Function1 function1, lzo lzoVar, int i, int i2, int i3) {
        super(1);
        this.h = function1;
        this.i = lzoVar;
        this.j = i;
        this.k = i2;
        this.l = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((j39) obj).getClass();
        lzo lzoVar = this.i;
        Integer numValueOf = Integer.valueOf(lzoVar.a.d.c());
        Function1 function1 = this.h;
        int iIntValue = ((Number) function1.invoke(numValueOf)).intValue();
        yp8 yp8Var = lzoVar.a;
        float fD = yp8Var.d.d();
        float fAbs = (Math.abs(fD) * (((Number) function1.invoke(Integer.valueOf(yp8Var.d.c() + ((int) Math.signum(fD))))).intValue() - iIntValue)) + iIntValue;
        int i = this.j - 1;
        if (i < 0) {
            i = 0;
        }
        return new mug(((long) ((int) ((this.k + this.l) * ixr.c(fAbs, 0.0f, i)))) << 32);
    }
}
