package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ l1 c;

    public /* synthetic */ k1(l1 l1Var, byte b) {
        this.b = b;
        this.c = l1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        l1 l1Var = this.c;
        switch (b) {
            case 0:
                kuk kukVarH0 = l1Var.h0();
                j1 j1Var = new j1(this, (byte) 0);
                jua juaVar = t410.a;
                if (oua.f(l1Var)) {
                    return oua.c(mua.UNABLE_TO_SUBSTITUTE_TYPE, l1Var.toString());
                }
                y210 y210VarF = l1Var.f();
                if (y210VarF == null) {
                    t410.a(12);
                    throw null;
                }
                if (kukVarH0 == null) {
                    t410.a(13);
                    throw null;
                }
                List listD = t410.d(y210VarF.getParameters());
                t210.c.getClass();
                return isg.b0(t210.d, y210VarF, listD, false, kukVarH0, j1Var);
            case 1:
                return new qmg(l1Var.h0());
            default:
                return new awh(l1Var);
        }
    }
}
