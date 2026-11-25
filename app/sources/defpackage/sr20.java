package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sr20 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ trw c;
    public final /* synthetic */ nr20 d;
    public final /* synthetic */ ur20 e;

    public /* synthetic */ sr20(trw trwVar, nr20 nr20Var, ur20 ur20Var, byte b) {
        this.b = b;
        this.c = trwVar;
        this.d = nr20Var;
        this.e = ur20Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ur20 ur20Var = this.e;
        nr20 nr20Var = this.d;
        trw trwVar = this.c;
        switch (b) {
            case 0:
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                nr20Var.q0(ur20Var.b.a, ur20Var.a);
                break;
            default:
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                nr20Var.q0(ur20Var.b.a, ur20Var.a);
                break;
        }
        return Unit.a;
    }
}
