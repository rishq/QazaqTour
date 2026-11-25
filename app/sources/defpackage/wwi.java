package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wwi extends v63 implements zwi {
    public final h8s l;
    public final uwi m;
    public final i1y n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwi(Context context, h8s h8sVar, v78 v78Var, uwi uwiVar, ofy ofyVar, fzx fzxVar) {
        super(ofyVar, fzxVar);
        h8sVar.getClass();
        uwiVar.getClass();
        ofyVar.getClass();
        fzxVar.getClass();
        this.l = h8sVar;
        this.m = uwiVar;
        this.n = i1y.LIVE_SHARE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object D(lvw lvwVar, long j, yk6 yk6Var) {
        vwi vwiVar;
        if (yk6Var instanceof vwi) {
            vwiVar = (vwi) yk6Var;
            int i = vwiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vwiVar.j = i - Level.ALL_INT;
            } else {
                vwiVar = new vwi(this, yk6Var);
            }
        } else {
            vwiVar = new vwi(this, yk6Var);
        }
        vwi vwiVar2 = vwiVar;
        Object obj = vwiVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vwiVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            lvwVar.getClass();
            kvw kvwVar = lvwVar.d;
            zwi.d.getClass();
            String str = s2l.m;
            tfj.b(kvwVar, "NoFile-LiveShareSyncTask", d6e.i(j, "setMapToFollow map remote id: "), null, 12);
            ji1 ji1Var = new ji1((Object) this, j, (Continuation) null, (byte) 11);
            vwiVar2.j = 1;
            if (zwi.e(this, lvwVar, ji1Var, vwiVar2) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    @Override // defpackage.v63
    public final i1y x() {
        return this.n;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        byte b = 19;
        return new qhn(cn3.p0(new lki((Object) this, (Object) lazVar, (Continuation) null, (byte) 8)), new moi(new nwh(this, lazVar, b), (byte) 6), (byte) 0).n(new fm2(this, (byte) 4)).o(new moi(new gzh(this, b), (byte) 7));
    }
}
