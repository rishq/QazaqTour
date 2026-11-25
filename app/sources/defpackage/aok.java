package defpackage;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aok implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gh5 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ aok(gh5 gh5Var, uhl uhlVar, byte b) {
        this.b = b;
        this.c = gh5Var;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        uhl uhlVar = this.d;
        gh5 gh5Var = this.c;
        switch (b) {
            case 0:
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(hhx.Measure, new gh5(true, -1955264515, new ux(gh5Var, (byte) 22))))).S(b96.a(b96Var.a, 0, 0, 0, Integer.MAX_VALUE, 3));
                znk znkVar = (znk) CollectionsKt.U(fhxVar.j(hhx.Placement, new gh5(true, 1858490990, new ux(gh5Var, (byte) 23))));
                long j = b96Var.a;
                jdq jdqVarS2 = znkVar.S(j);
                return ook.w0(fhxVar, jdqVarS2.b, b96.g(j), new voi((Object) jdqVarS, (Object) jdqVarS2, (Object) uhlVar, (byte) 9));
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new kmt(uhlVar, (byte) 19);
                        wceVar.R0(objO0);
                    }
                    gh5Var.invoke((Function0) objO0, wceVar, 6);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
        }
    }
}
