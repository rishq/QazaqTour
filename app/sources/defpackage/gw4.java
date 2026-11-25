package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gw4 extends bl20 {
    public final pxm c;
    public final sm3 d;
    public final eh4 e;
    public boolean f;

    public gw4(pxm pxmVar) {
        this.c = pxmVar;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.d = sm3VarI;
        this.e = j740.S(sm3VarI);
    }

    public final void B6(String str, String str2) {
        ln1.f0(a930.G(this), null, null, new p1((Object) this, (Object) str, (Object) str2, (Continuation) null, (byte) 23), 3);
    }

    public final ycd C6() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(String str, String str2, yk6 yk6Var) {
        fw4 fw4Var;
        Object dw4Var;
        if (yk6Var instanceof fw4) {
            fw4Var = (fw4) yk6Var;
            int i = fw4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                fw4Var.k = i - Level.ALL_INT;
            } else {
                fw4Var = new fw4(this, yk6Var);
            }
        } else {
            fw4Var = new fw4(this, yk6Var);
        }
        Object objJ = fw4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = fw4Var.k;
        if (i2 == 0) {
            hzg.W(objJ);
            fw4Var.h = str;
            fw4Var.k = 1;
            objJ = this.c.j(str, str2, fw4Var);
            if (objJ == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = fw4Var.h;
            hzg.W(objJ);
        }
        khf khfVar = (khf) objJ;
        if (khfVar != null) {
            if (khfVar instanceof jhf) {
                jhf jhfVar = (jhf) khfVar;
                dw4Var = new cw4(jhfVar.a, jhfVar.b);
            } else if (khfVar instanceof ihf) {
                dw4Var = new dw4(str);
            }
            this.d.mo44trySendJP2dKIU(dw4Var);
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
