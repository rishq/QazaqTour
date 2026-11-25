package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class frw implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ im10 c;
    public final /* synthetic */ irw d;
    public final /* synthetic */ int e;

    public /* synthetic */ frw(im10 im10Var, irw irwVar, int i, byte b) {
        this.b = b;
        this.c = im10Var;
        this.d = irwVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                hrw.c(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            default:
                hrw.a(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
        }
        return Unit.a;
    }
}
