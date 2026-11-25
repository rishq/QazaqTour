package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wfp implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ohp c;
    public final /* synthetic */ e4p d;

    public /* synthetic */ wfp(ohp ohpVar, e4p e4pVar) {
        this.c = ohpVar;
        this.d = e4pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        e4p e4pVar = this.d;
        ohp ohpVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wgj.l(ohpVar, e4pVar, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                num.getClass();
                wgj.l(ohpVar, e4pVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wfp(ohp ohpVar, e4p e4pVar, int i) {
        this.c = ohpVar;
        this.d = e4pVar;
    }
}
