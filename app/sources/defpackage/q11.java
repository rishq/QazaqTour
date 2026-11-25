package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q11 extends yq9 {
    public e21 K;
    public lbo L;
    public nbd M;
    public nbd N;
    public j39 O;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A1(float f, yk6 yk6Var) {
        n11 n11Var;
        bls blsVar;
        if (yk6Var instanceof n11) {
            n11Var = (n11) yk6Var;
            int i = n11Var.k;
            if ((i & Level.ALL_INT) != 0) {
                n11Var.k = i - Level.ALL_INT;
            } else {
                n11Var = new n11(this, yk6Var);
            }
        } else {
            n11Var = new n11(this, yk6Var);
        }
        Object obj = n11Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n11Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.K.f()) {
                e21 e21Var = this.K;
                n11Var.k = 1;
                Object objI = e21Var.i(f, n11Var);
                if (objI != vo6Var) {
                    return objI;
                }
            } else {
                bls blsVar2 = new bls();
                blsVar2.b = f;
                e21 e21Var2 = this.K;
                p11 p11Var = new p11((byte) 0, f, this, blsVar2, null);
                n11Var.h = blsVar2;
                n11Var.k = 2;
                if (e21.b(e21Var2, p11Var, n11Var) != vo6Var) {
                    blsVar = blsVar2;
                }
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(obj);
            return obj;
        }
        if (i2 != 2) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        blsVar = n11Var.h;
        hzg.W(obj);
        return new Float(blsVar.b);
    }

    public final boolean B1() {
        return ln1.y0(this).A == huh.Rtl && this.L == lbo.Horizontal;
    }

    public final void C1(nbd nbdVar) {
        if (nbdVar == null) {
            j210 j210Var = u01.a;
            z9 z9Var = u01.b;
            j39 j39Var = ln1.y0(this).z;
            this.O = j39Var;
            e21 e21Var = this.K;
            nbdVar = new hpw(new x01(e21Var, z9Var, new w01(j39Var, (byte) 0)), j62.b, j210Var);
        }
        this.N = nbdVar;
    }

    @Override // defpackage.n7l
    public final void U0() {
        C1(this.M);
    }

    @Override // defpackage.wt8
    public final void d() {
        m0();
        if (this.o) {
            j39 j39Var = ln1.y0(this).z;
            j39 j39Var2 = this.O;
            if (j39Var2 == null || !j39Var2.equals(j39Var)) {
                this.O = j39Var;
                C1(this.M);
            }
        }
    }

    @Override // defpackage.yq9
    public final Object g1(s36 s36Var, yz0 yz0Var) {
        Object objB = e21.b(this.K, new v8(s36Var, this, null, (byte) 6), yz0Var);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    @Override // defpackage.yq9
    public final boolean x1() {
        return ((nqw) this.K.l).getValue() != null;
    }
}
