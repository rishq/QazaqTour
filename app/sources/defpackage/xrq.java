package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xrq extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ yrq i;
    public final /* synthetic */ bsq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xrq(byte b, yrq yrqVar, bsq bsqVar) {
        super(1);
        this.h = b;
        this.i = yrqVar;
        this.j = bsqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        yrq yrqVar = this.i;
        bsq bsqVar = this.j;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) yrqVar.d).getValue()) != null) {
                    bsqVar.s.add(yrqVar.a);
                }
                return new wrq((byte) 0, yrqVar, bsqVar);
            case 1:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) yrqVar.e).getValue()) != null) {
                    bsqVar.t.add(yrqVar.b);
                }
                return new wrq((byte) 1, yrqVar, bsqVar);
            default:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) yrqVar.f).getValue()) != null || ((Function1) ((nqw) yrqVar.g).getValue()) != null || ((Function1) ((nqw) yrqVar.h).getValue()) != null) {
                    bsqVar.r.add(yrqVar.c);
                }
                return new wrq((byte) 2, yrqVar, bsqVar);
        }
    }
}
