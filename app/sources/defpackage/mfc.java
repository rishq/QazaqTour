package defpackage;

import java.time.ZonedDateTime;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mfc extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final ffc d;
    public final i550 e;
    public final yuf f;
    public final ov9 g;
    public final ca3 h;
    public final ssr i;
    public final hz0 j;
    public final ofy k;
    public final b9t l;
    public final ifc m;
    public final sm3 n;
    public final eh4 o;

    public mfc(ffc ffcVar, i550 i550Var, yuf yufVar, ov9 ov9Var, ca3 ca3Var, ssr ssrVar, hz0 hz0Var, ofy ofyVar, b9t b9tVar) {
        ifc ifcVar;
        ffcVar.getClass();
        ssrVar.getClass();
        hz0Var.getClass();
        ofyVar.getClass();
        b9tVar.getClass();
        b6x b6xVar = new b6x(ca3Var.a(ffcVar));
        this.c = b6xVar;
        this.d = ffcVar;
        this.e = i550Var;
        this.f = yufVar;
        this.g = ov9Var;
        this.h = ca3Var;
        this.i = ssrVar;
        this.j = hz0Var;
        this.k = ofyVar;
        this.l = b9tVar;
        ifc.Companion.getClass();
        Continuation continuation = null;
        if ((ffcVar instanceof gec) || (ffcVar instanceof afc) || (ffcVar instanceof kec) || (ffcVar instanceof efc)) {
            ifcVar = ifc.Retention;
        } else {
            if (!(ffcVar instanceof oec) && !(ffcVar instanceof sec) && !(ffcVar instanceof wec)) {
                k530.a();
                throw null;
            }
            ifcVar = ifc.FeatureBenefits;
        }
        this.m = ifcVar;
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.n = sm3VarI;
        this.o = j740.S(sm3VarI);
        if (b6xVar.d.b.getValue() instanceof zdc) {
            ln1.f0(a930.G(this), null, null, new jn5((Object) this, continuation, (byte) 21), 3);
        }
    }

    public final void B6(String str) {
        tfj.k(this.k.a(), "FeatureBenefitsViewModel", "Failed to claim native retention discount: ".concat(str), null, null, null, 28);
        G6(new l07((byte) 19));
        ln1.f0(a930.G(this), null, null, new lfc((Object) this, (Object) tdc.a, (Continuation) null, (byte) 0), 3);
    }

    public final void C6(ddc ddcVar) {
        ln1.f0(a930.G(this), null, null, new lfc((Object) this, (Object) new rdc(ddcVar), (Continuation) null, (byte) 0), 3);
    }

    public final nnx D6() {
        Object value = this.c.d.b.getValue();
        aec aecVar = value instanceof aec ? (aec) value : null;
        if (aecVar != null) {
            return aecVar.b.h();
        }
        return null;
    }

    public final void E6() {
        int i = jfc.b[this.m.ordinal()];
        hz0 hz0Var = this.j;
        if (i == 1) {
            nnx nnxVarD6 = D6();
            if (nnxVarD6 != null) {
                hz0Var.b(new y93(sd0.Closed, uhj.I(nnxVarD6)));
            }
        } else if (i != 2) {
            k530.a();
            return;
        } else {
            nnx nnxVarD7 = D6();
            if (nnxVarD7 != null) {
                hz0Var.b(new q64(uhj.I(nnxVarD7)));
            }
        }
        C6(null);
    }

    public final void F6(qdc qdcVar) {
        cq0 cq0Var;
        if (qdcVar instanceof ldc) {
            E6();
            return;
        }
        boolean z = qdcVar instanceof odc;
        hz0 hz0Var = this.j;
        if (z) {
            int i = jfc.b[this.m.ordinal()];
            if (i == 1) {
                nnx nnxVarD6 = D6();
                if (nnxVarD6 == null) {
                    return;
                }
                hz0Var.b(new z93(uhj.I(nnxVarD6)));
                return;
            }
            if (i != 2) {
                k530.a();
                return;
            }
            nnx nnxVarD7 = D6();
            if (nnxVarD7 != null) {
                if (nnxVarD7.equals(mnx.INSTANCE)) {
                    cq0Var = cq0.Plus;
                } else {
                    if (!nnxVarD7.equals(lnx.INSTANCE)) {
                        k530.a();
                        return;
                    }
                    cq0Var = cq0.Peak;
                }
                hz0Var.b(new vct(cq0Var));
                return;
            }
            return;
        }
        byte b = 0;
        Continuation continuation = null;
        if (qdcVar instanceof gdc) {
            String str = ((gdc) qdcVar).a;
            nnx nnxVarD8 = D6();
            if (nnxVarD8 != null) {
                hz0Var.b(new r64(uhj.I(nnxVarD8)));
            }
            ln1.f0(a930.G(this), null, null, new lfc(this, new sdc(str), continuation, b), 3);
            C6(zcc.INSTANCE);
            return;
        }
        if (qdcVar instanceof idc) {
            idc idcVar = (idc) qdcVar;
            if (D6() != null) {
                hz0Var.b(new uct(er0.AcceptDiscount));
            }
            int i2 = jfc.a[idcVar.a.ordinal()];
            if (i2 == 1) {
                ln1.f0(a930.G(this), null, null, new kfc(this, idcVar.b, idcVar.c, idcVar.d, (Continuation) null), 3);
                return;
            }
            if (i2 == 2) {
                j2t j2tVar = idcVar.c;
                ZonedDateTime zonedDateTime = idcVar.d;
                ln1.f0(a930.G(this), null, null, new kfc(this, j2tVar, idcVar.b, zonedDateTime, (Continuation) null), 3);
                return;
            }
            if (i2 != 3) {
                k530.a();
                return;
            } else {
                tfj.k(this.k.a(), "FeatureBenefitsViewModel", "Attempting to claim retention discount for iOS sub", null, null, null, 28);
                ln1.f0(a930.G(this), null, null, new lfc(this, tdc.a, continuation, b), 3);
                return;
            }
        }
        if (qdcVar instanceof hdc) {
            ln1.f0(a930.G(this), null, null, new ea(this, continuation, (byte) 5), 3);
            return;
        }
        if (qdcVar instanceof fdc) {
            C6(occ.INSTANCE);
            return;
        }
        if (qdcVar instanceof jdc) {
            ln1.f0(a930.G(this), null, null, new v6b((Object) this, (Object) ((jdc) qdcVar).a, continuation, (byte) 29), 3);
            return;
        }
        if (qdcVar instanceof kdc) {
            E6();
            return;
        }
        if (qdcVar instanceof mdc) {
            nnx nnxVarD9 = D6();
            if (nnxVarD9 == null) {
                return;
            }
            nnx nnxVarD10 = D6();
            if (nnxVarD10 != null) {
                hz0Var.b(new y93(sd0.ReSubscribed, uhj.I(nnxVarD10)));
            }
            C6(new vcc(nnxVarD9));
            return;
        }
        if (qdcVar instanceof ndc) {
            nnx nnxVarD11 = D6();
            if (nnxVarD11 == null) {
                return;
            }
            nnx nnxVarD12 = D6();
            if (nnxVarD12 != null) {
                hz0Var.b(new y93(sd0.Resume, uhj.I(nnxVarD12)));
            }
            C6(new ycc(nnxVarD11));
            return;
        }
        if (!(qdcVar instanceof pdc)) {
            k530.a();
            return;
        }
        nnx nnxVarD13 = D6();
        if (nnxVarD13 != null) {
            hz0Var.b(new y93(sd0.Upgraded, uhj.I(nnxVarD13)));
        }
        C6(new cdc(lnx.INSTANCE));
    }

    public final void G6(Function2 function2) {
        this.c.I4(new b6a((Object) function2, (Object) this.h, (byte) 23));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (bec) this.c.U4();
    }
}
