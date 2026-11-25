package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v1 c;

    public /* synthetic */ n1(v1 v1Var, byte b) {
        this.b = b;
        this.c = v1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        wt8 wt8Var;
        byte b = this.b;
        v1 v1Var = this.c;
        switch (b) {
            case 0:
                sig sigVar = (sig) yg8.u(v1Var, tig.a);
                if (!(sigVar instanceof xig)) {
                    jmg.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + sigVar);
                }
                xig xigVar = v1Var.z;
                xig xigVar2 = (xig) sigVar;
                v1Var.z = xigVar2;
                if (xigVar != null && !Intrinsics.f(xigVar2, xigVar) && ((wt8Var = v1Var.B) != null || !v1Var.I)) {
                    if (wt8Var != null) {
                        v1Var.d1(wt8Var);
                    }
                    v1Var.B = null;
                    v1Var.m1();
                }
                return Unit.a;
            default:
                v1Var.x.invoke();
                return Boolean.TRUE;
        }
    }
}
