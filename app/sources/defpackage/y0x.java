package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y0x extends bl20 implements pyb {
    public final ov9 c;
    public final xib d;
    public final e6x e;
    public final g1s f;
    public final m4w g;
    public final e1s h;

    public y0x(ov9 ov9Var, xib xibVar) {
        this.c = ov9Var;
        this.d = xibVar;
        e6x e6xVarO = al6.O(p0x.a);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.g = m4wVarC;
        this.h = oo3.r(m4wVarC);
        ln1.f0(a930.G(this), null, null, new ea(this, null, (byte) 22), 3);
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
            objA = (r0x) value;
            if (objA instanceof q0x) {
                objA = q0x.a((q0x) objA, null, false, null, false, 13);
            }
        } while (!e6xVar.k(value, objA));
    }

    @Override // defpackage.pyb
    public final void C1(long j) {
        B6();
        ln1.f0(a930.G(this), null, null, new x0x(this, j, null, (byte) 1), 3);
    }

    public final k0x C6(long j) {
        Object value = this.e.getValue();
        Object obj = null;
        q0x q0xVar = value instanceof q0x ? (q0x) value : null;
        for (Object obj2 : q0xVar != null ? q0xVar.a : y9a.b) {
            if (((k0x) obj2).a == j) {
                obj = obj2;
                break;
            }
        }
        return (k0x) obj;
    }

    public final void D6(qf10 qf10Var, long j, boolean z) {
        Object value;
        Object objA;
        k0x k0xVar;
        Object value2;
        r0x r0xVar;
        boolean z2 = qf10Var instanceof pf10;
        e6x e6xVar = this.e;
        if (!z2) {
            if (!Intrinsics.f(qf10Var, of10.a)) {
                k530.a();
                return;
            }
            do {
                value = e6xVar.getValue();
                objA = (r0x) value;
                if (objA instanceof q0x) {
                    objA = q0x.a((q0x) objA, null, false, null, true, 7);
                }
            } while (!e6xVar.k(value, objA));
            B6();
            return;
        }
        k0x k0xVarC6 = C6(j);
        if (k0xVarC6 != null) {
            long j2 = k0xVarC6.a;
            String str = k0xVarC6.b;
            n6p n6pVar = k0xVarC6.c;
            List list = k0xVarC6.d;
            int i = k0xVarC6.f;
            str.getClass();
            list.getClass();
            k0xVar = new k0x(j2, str, n6pVar, list, z, i);
        } else {
            k0xVar = null;
        }
        if (k0xVar != null) {
            lqw lqwVar = new lqw((Object) k0xVar, (byte) 2);
            do {
                value2 = e6xVar.getValue();
                r0xVar = (r0x) value2;
                if (r0xVar instanceof q0x) {
                    r0xVar = (r0x) lqwVar.invoke(r0xVar);
                }
            } while (!e6xVar.k(value2, r0xVar));
        }
    }

    public final void E6() {
        ln1.f0(a930.G(this), null, null, new w0x(this, null, (byte) 1), 3);
    }

    @Override // defpackage.pyb
    public final void P5(long j) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
            objA = (r0x) value;
            if (objA instanceof q0x) {
                q0x q0xVar = (q0x) objA;
                uyb uybVar = q0xVar.c;
                long j2 = uybVar.a;
                n6p n6pVar = uybVar.b;
                cpy cpyVar = uybVar.c;
                cpy cpyVar2 = uybVar.d;
                boolean z = uybVar.e;
                oh3 oh3Var = uybVar.f;
                uyb uybVar2 = uyb.h;
                cpyVar.getClass();
                cpyVar2.getClass();
                oh3Var.getClass();
                objA = q0x.a(q0xVar, null, false, new uyb(j2, n6pVar, cpyVar, cpyVar2, z, oh3Var, true), false, 11);
            }
        } while (!e6xVar.k(value, objA));
        ln1.f0(a930.G(this), null, null, new x0x(this, j, null, (byte) 2), 3);
    }

    @Override // defpackage.pyb
    public final void V0(long j) {
        e6x e6xVar;
        Object value;
        Object objA;
        do {
            e6xVar = this.e;
            value = e6xVar.getValue();
            objA = (r0x) value;
            if (objA instanceof q0x) {
                q0x q0xVar = (q0x) objA;
                uyb uybVar = q0xVar.c;
                long j2 = uybVar.a;
                n6p n6pVar = uybVar.b;
                cpy cpyVar = uybVar.c;
                cpy cpyVar2 = uybVar.d;
                boolean z = uybVar.e;
                oh3 oh3Var = uybVar.f;
                uyb uybVar2 = uyb.h;
                cpyVar.getClass();
                cpyVar2.getClass();
                oh3Var.getClass();
                objA = q0x.a(q0xVar, null, false, new uyb(j2, n6pVar, cpyVar, cpyVar2, z, oh3Var, true), false, 11);
            }
        } while (!e6xVar.k(value, objA));
        ln1.f0(a930.G(this), null, null, new x0x(this, j, null, (byte) 0), 3);
    }

    @Override // defpackage.pyb
    public final void j1(long j) {
        B6();
        ln1.f0(a930.G(this), null, null, new x0x(this, j, null, (byte) 3), 3);
    }

    @Override // defpackage.pyb
    public final void q2() {
    }
}
