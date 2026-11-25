package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pfv implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ugv c;
    public final /* synthetic */ gh5 d;
    public final /* synthetic */ rgv e;

    public /* synthetic */ pfv(rgv rgvVar, ugv ugvVar, gh5 gh5Var) {
        this.e = rgvVar;
        this.c = ugvVar;
        this.d = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rgv rgvVar = this.e;
        gh5 gh5Var = this.d;
        ugv ugvVar = this.c;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    eg4.c(rgvVar, szr.K(-284825865, wceVar, new pfv(ugvVar, gh5Var, rgvVar)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    isg.b(vgv.a.a(ugvVar), szr.K(610483127, wceVar2, new i45(gh5Var, rgvVar)), wceVar2, 56);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ pfv(ugv ugvVar, gh5 gh5Var, rgv rgvVar) {
        this.c = ugvVar;
        this.d = gh5Var;
        this.e = rgvVar;
    }
}
