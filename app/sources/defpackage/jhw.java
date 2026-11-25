package defpackage;

import androidx.compose.runtime.b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jhw extends dzg {
    public te1 q;
    public long r;
    public long s;
    public boolean t;
    public final uhl u;

    public jhw(te1 te1Var) {
        super((byte) 1);
        this.q = te1Var;
        this.r = -9223372034707292160L;
        this.s = e96.b(0, 0, 0, 0, 15);
        this.u = b.d(null, vlf.t);
    }

    @Override // defpackage.n7l
    public final void U0() {
        this.r = -9223372034707292160L;
        this.t = false;
    }

    @Override // defpackage.n7l
    public final void W0() {
        ((nqw) this.u).setValue(null);
    }

    @Override // defpackage.dzg, defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS;
        hhw hhwVar;
        long jD;
        hhw hhwVar2;
        if (ookVar.H()) {
            this.s = j;
            this.t = true;
            jdqVarS = znkVar.S(j);
        } else {
            jdqVarS = znkVar.S(this.t ? this.s : j);
        }
        jdq jdqVar = jdqVarS;
        char c = ' ';
        long j2 = (((long) jdqVar.c) & 4294967295L) | (((long) jdqVar.b) << 32);
        if (ookVar.H()) {
            this.r = j2;
            c = ' ';
            jD = j2;
            j2 = jD;
        } else {
            long j3 = !uug.a(this.r, -9223372034707292160L) ? this.r : j2;
            uhl uhlVar = this.u;
            hhw hhwVar3 = (hhw) ((nqw) uhlVar).getValue();
            if (hhwVar3 != null) {
                hb1 hb1Var = hhwVar3.a;
                boolean z = (uug.a(j3, ((uug) hb1Var.e()).a) || ((Boolean) ((nqw) hb1Var.d).getValue()).booleanValue()) ? false : true;
                if (!uug.a(j3, ((uug) ((nqw) hb1Var.e).getValue()).a) || z) {
                    hhwVar3.b = ((uug) hb1Var.e()).a;
                    hhwVar2 = hhwVar3;
                    ln1.f0(Q0(), null, null, new ji1((Object) hhwVar2, j3, (Object) this, (Continuation) null, (byte) 25), 3);
                } else {
                    hhwVar2 = hhwVar3;
                }
                hhwVar = hhwVar2;
            } else {
                long j4 = j3;
                hhwVar = new hhw(new hb1(new uug(j4), szr.l, new uug(4294967297L), 8), j4);
            }
            ((nqw) uhlVar).setValue(hhwVar);
            jD = e96.d(j, ((uug) hhwVar.a.e()).a);
        }
        int i = (int) (jD >> c);
        int i2 = (int) (jD & 4294967295L);
        return ook.w0(ookVar, i, i2, new ihw(this, j2, i, i2, ookVar, jdqVar));
    }
}
