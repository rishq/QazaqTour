package defpackage;

import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qf8 implements nvg {
    public final xf8 a;
    public final ofy b;

    public qf8(xf8 xf8Var, ofy ofyVar) {
        xf8Var.getClass();
        ofyVar.getClass();
        this.a = xf8Var;
        this.b = ofyVar;
    }

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) throws InterruptedException {
        mvgVar.getClass();
        w1s w1sVar = (w1s) mvgVar;
        n6t n6tVar = w1sVar.e;
        kbt kbtVarB = w1sVar.b(n6tVar);
        String str = n6tVar.a.i;
        for (wf8 wf8Var : this.a.d) {
            String str2 = wf8Var.a;
            int i = wf8Var.b;
            long j = wf8Var.c;
            if (StringsKt.L(str, str2, true)) {
                ofy ofyVar = this.b;
                tfj.i(ofyVar.a(), "DebugNetworkOverrideInterceptor", d6e.B(str, " matches ", str2), null, 12);
                if (wf8Var.e) {
                    tfj.i(ofyVar.a(), "DebugNetworkOverrideInterceptor", str2 + " - delaying response by " + j + "ms", null, 12);
                    Thread.sleep(j);
                }
                if (!wf8Var.d) {
                    break;
                }
                tfj.i(ofyVar.a(), "DebugNetworkOverrideInterceptor", str2 + " - returning " + i, null, 12);
                jbt jbtVarC = kbtVarB.c();
                jbtVarC.c = i;
                jbtVarC.d = "Debug local override error";
                return jbtVarC.a();
            }
        }
        return kbtVarB;
    }
}
