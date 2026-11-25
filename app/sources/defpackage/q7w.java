package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q7w implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ chg c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q7w(chg chgVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = chgVar;
        this.d = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.e;
        o7l o7lVar = this.d;
        chg chgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                chgVar.f(o7lVar, rk5Var, p45.i0(b2 | 1));
                break;
            default:
                chgVar.p(o7lVar, rk5Var, p45.i0(b2 | 1));
                break;
        }
        return Unit.a;
    }
}
