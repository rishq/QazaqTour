package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nrq extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ rrq i;
    public final /* synthetic */ bsq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nrq(byte b, rrq rrqVar, bsq bsqVar) {
        super(1);
        this.h = b;
        this.i = rrqVar;
        this.j = bsqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        bsq bsqVar = this.j;
        rrq rrqVar = this.i;
        switch (b) {
            case 0:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) rrqVar.f).getValue()) != null) {
                    bsqVar.s.add(rrqVar.a);
                }
                return new mrq((byte) 0, rrqVar, bsqVar);
            case 1:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) rrqVar.g).getValue()) != null) {
                    bsqVar.t.add(rrqVar.b);
                }
                return new mrq((byte) 1, rrqVar, bsqVar);
            case 2:
                ((gj9) obj).getClass();
                if (((Function1) ((nqw) rrqVar.h).getValue()) != null || ((Function1) ((nqw) rrqVar.i).getValue()) != null || ((Function1) ((nqw) rrqVar.j).getValue()) != null) {
                    bsqVar.r.add(rrqVar.e);
                }
                return new mrq((byte) 2, rrqVar, bsqVar);
            case 3:
                ((gj9) obj).getClass();
                bsqVar.w.add(rrqVar.c);
                return new mrq((byte) 3, rrqVar, bsqVar);
            default:
                ((gj9) obj).getClass();
                bsqVar.x.add(rrqVar.d);
                return new mrq((byte) 4, rrqVar, bsqVar);
        }
    }
}
