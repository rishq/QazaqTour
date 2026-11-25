package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d2y implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ float d;

    public /* synthetic */ d2y(String str, float f, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        float f = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                baj.L(str, f, rk5Var, p45.i0(391));
                break;
            default:
                baj.g(str, f, rk5Var, p45.i0(439));
                break;
        }
        return Unit.a;
    }
}
