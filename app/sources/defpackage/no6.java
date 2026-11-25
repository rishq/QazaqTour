package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class no6 extends mtk {
    public ftg m;

    @Override // defpackage.mtk, defpackage.xqi
    public final void g() {
        super.g();
        ftg ftgVar = this.m;
        if (ftgVar != null) {
            y1x y1xVar = (y1x) ftgVar.h;
            Continuation continuation = null;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            ftgVar.h = null;
            if (((y1x) ftgVar.g) != null) {
                return;
            }
            ftgVar.g = ln1.f0((mj6) ftgVar.e, null, null, new le3(ftgVar, continuation, (byte) 0), 3);
        }
    }

    @Override // defpackage.mtk, defpackage.xqi
    public final void h() {
        super.h();
        ftg ftgVar = this.m;
        if (ftgVar != null) {
            if (((y1x) ftgVar.h) != null) {
                k530.f("Cancel call cannot happen without a maybeRun");
                return;
            }
            mj6 mj6Var = (mj6) ftgVar.e;
            pi9 pi9Var = pi9.a;
            ftgVar.h = ln1.f0(mj6Var, boj.a.e, null, new l0(ftgVar, null, (byte) 21), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Unit m(yk6 yk6Var) {
        mo6 mo6Var;
        if (yk6Var instanceof mo6) {
            mo6Var = (mo6) yk6Var;
            int i = mo6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                mo6Var.j = i - Level.ALL_INT;
            } else {
                mo6Var = new mo6(this, yk6Var);
            }
        } else {
            mo6Var = new mo6(this, yk6Var);
        }
        Object obj = mo6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mo6Var.j;
        if (i2 == 0 || i2 == 1) {
            hzg.W(obj);
            return Unit.a;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
