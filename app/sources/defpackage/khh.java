package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class khh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x8g c;
    public final /* synthetic */ ufx d;

    public /* synthetic */ khh(x8g x8gVar, ufx ufxVar, int i, byte b) {
        this.b = b;
        this.c = x8gVar;
        this.d = ufxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ufx ufxVar = this.d;
        x8g x8gVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gn1.r(x8gVar, ufxVar, rk5Var, p45.i0(1));
                break;
            default:
                qri.v(x8gVar, ufxVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
