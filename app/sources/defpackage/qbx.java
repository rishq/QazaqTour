package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qbx {
    public final h0p a;
    public final to6 b;
    public final SnapshotStateSet c;
    public final uhl d;
    public final hqw e;
    public final uhl f;

    public qbx(yp8 yp8Var, to6 to6Var) {
        yp8Var.getClass();
        to6Var.getClass();
        this.a = yp8Var;
        this.b = to6Var;
        this.c = new SnapshotStateSet();
        xzo xzoVar = yp8Var.d;
        obx obxVar = new obx(xzoVar.c());
        vlf vlfVar = vlf.t;
        this.d = b.d(obxVar, vlfVar);
        this.e = b.b(xzoVar.c());
        this.f = b.d(Boolean.FALSE, vlfVar);
    }

    public final float a() {
        obx obxVar = (obx) ((nqw) this.d).getValue();
        if (obxVar.a != this.a.p()) {
            obxVar = null;
        }
        if (obxVar != null) {
            return ((Number) obxVar.b.e()).floatValue();
        }
        return 0.0f;
    }

    public final void b(int i) {
        int iM = this.a.m() - 1;
        if (iM < 0) {
            iM = 0;
        }
        int iD = ixr.d(i, 0, iM);
        this.e.h(iD);
        ln1.f0(this.b, null, null, new cq7(this, iD, null, (byte) 7), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(long j, yk6 yk6Var) {
        pbx pbxVar;
        hb1 hb1Var;
        if (yk6Var instanceof pbx) {
            pbxVar = (pbx) yk6Var;
            int i = pbxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pbxVar.j = i - Level.ALL_INT;
            } else {
                pbxVar = new pbx(this, yk6Var);
            }
        } else {
            pbxVar = new pbx(this, yk6Var);
        }
        pbx pbxVar2 = pbxVar;
        Object obj = pbxVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pbxVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            int iP = this.a.p();
            uhl uhlVar = this.d;
            obx obxVar = (obx) ((nqw) uhlVar).getValue();
            obx obxVar2 = obxVar.a == iP ? obxVar : null;
            if (obxVar2 != null) {
                hb1Var = obxVar2.b;
            } else {
                obx obxVar3 = new obx(iP);
                ((nqw) uhlVar).setValue(obxVar3);
                hb1Var = obxVar3.b;
            }
            hb1 hb1Var2 = hb1Var;
            Float f = new Float(1.0f);
            j210 j210VarO0 = uq50.o0((int) ((1.0f - ((Number) hb1Var2.e()).floatValue()) * wu9.f(j)), 0, wx9.d, 2);
            pbxVar2.j = 1;
            if (hb1.b(hb1Var2, f, j210VarO0, null, pbxVar2, 12) == vo6Var) {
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
}
