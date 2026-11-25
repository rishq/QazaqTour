package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qcx extends al6 implements q9h {
    public boolean A;
    public String B;
    public String C;
    public final uf3 u;
    public final u8h v;
    public final e7i w;
    public final q9h[] x;
    public final xzo y;
    public final b9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qcx(uf3 uf3Var, u8h u8hVar, e7i e7iVar, q9h[] q9hVarArr) {
        super((byte) 6);
        uf3Var.getClass();
        u8hVar.getClass();
        this.u = uf3Var;
        this.v = u8hVar;
        this.w = e7iVar;
        this.x = q9hVarArr;
        this.y = u8hVar.b;
        this.z = u8hVar.a;
        int iOrdinal = e7iVar.ordinal();
        if (q9hVarArr != null) {
            q9h q9hVar = q9hVarArr[iOrdinal];
            if (q9hVar == null && q9hVar == this) {
                return;
            }
            q9hVarArr[iOrdinal] = this;
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void E(int i) {
        if (this.A) {
            G(String.valueOf(i));
        } else {
            this.u.k(i);
        }
    }

    @Override // defpackage.q9h
    public final void F(k9h k9hVar) {
        k9hVar.getClass();
        if (this.B == null || (k9hVar instanceof bah)) {
            v(o9h.a, k9hVar);
        } else {
            khg.E0(k9hVar, this.C);
            throw null;
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void G(String str) {
        str.getClass();
        this.u.p(str);
    }

    @Override // defpackage.al6, defpackage.bl5
    public final void a(emv emvVar) {
        emvVar.getClass();
        e7i e7iVar = this.w;
        if (e7iVar.end != 0) {
            uf3 uf3Var = this.u;
            uf3Var.r();
            uf3Var.e();
            uf3Var.j(e7iVar.end);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final bl5 b(emv emvVar) {
        q9h q9hVar;
        emvVar.getClass();
        u8h u8hVar = this.v;
        e7i e7iVarK = c0f.K(u8hVar, emvVar);
        char c = e7iVarK.begin;
        uf3 uf3Var = this.u;
        if (c != 0) {
            uf3Var.j(c);
            uf3Var.b();
        }
        String str = this.B;
        if (str != null) {
            String strI = this.C;
            if (strI == null) {
                strI = emvVar.i();
            }
            uf3Var.d();
            uf3Var.p(str);
            uf3Var.j(CoreConstants.COLON_CHAR);
            uf3Var.q();
            G(strI);
            this.B = null;
            this.C = null;
        }
        if (this.w == e7iVarK) {
            return this;
        }
        q9h[] q9hVarArr = this.x;
        return (q9hVarArr == null || (q9hVar = q9hVarArr[e7iVarK.ordinal()]) == null) ? new qcx(uf3Var, u8hVar, e7iVarK, q9hVarArr) : q9hVar;
    }

    @Override // defpackage.taa
    public final xzo c() {
        return this.y;
    }

    @Override // defpackage.q9h
    public final u8h d() {
        return this.v;
    }

    @Override // defpackage.bl5
    public final boolean e(emv emvVar) {
        emvVar.getClass();
        return this.z.a;
    }

    @Override // defpackage.al6, defpackage.taa
    public final void f(double d) {
        if (this.A) {
            G(String.valueOf(d));
        } else {
            ((vxg) this.u.c).f(String.valueOf(d));
        }
        if (!this.z.j && Math.abs(d) > Double.MAX_VALUE) {
            throw ut3.K(null, Double.valueOf(d));
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void h(byte b) {
        if (this.A) {
            G(String.valueOf((int) b));
        } else {
            this.u.i(b);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final taa i(emv emvVar) {
        emvVar.getClass();
        boolean zB = rcx.b(emvVar);
        e7i e7iVar = this.w;
        u8h u8hVar = this.v;
        uf3 tk5Var = this.u;
        if (zB) {
            if (!(tk5Var instanceof uk5)) {
                tk5Var = new uk5((vxg) tk5Var.c, this.A);
            }
            return new qcx(tk5Var, u8hVar, e7iVar, null);
        }
        if (rcx.a(emvVar)) {
            if (!(tk5Var instanceof tk5)) {
                tk5Var = new tk5((vxg) tk5Var.c, this.A);
            }
            return new qcx(tk5Var, u8hVar, e7iVar, null);
        }
        if (this.B != null) {
            this.C = emvVar.i();
        }
        return this;
    }

    @Override // defpackage.al6
    public final void l0(emv emvVar, int i) {
        emvVar.getClass();
        int i2 = pcx.a[this.w.ordinal()];
        uf3 uf3Var = this.u;
        boolean z = true;
        if (i2 == 1) {
            if (!uf3Var.b) {
                uf3Var.j(',');
            }
            uf3Var.d();
            return;
        }
        if (i2 == 2) {
            if (uf3Var.b) {
                this.A = true;
                uf3Var.d();
                return;
            }
            if (i % 2 == 0) {
                uf3Var.j(',');
                uf3Var.d();
            } else {
                uf3Var.j(CoreConstants.COLON_CHAR);
                uf3Var.q();
                z = false;
            }
            this.A = z;
            return;
        }
        if (i2 == 3) {
            if (i == 0) {
                this.A = true;
            }
            if (i == 1) {
                uf3Var.j(',');
                uf3Var.q();
                this.A = false;
                return;
            }
            return;
        }
        if (!uf3Var.b) {
            uf3Var.j(',');
        }
        uf3Var.d();
        u8h u8hVar = this.v;
        u8hVar.getClass();
        jq6.M(u8hVar, emvVar);
        G(emvVar.f(i));
        uf3Var.j(CoreConstants.COLON_CHAR);
        uf3Var.q();
    }

    @Override // defpackage.al6, defpackage.taa
    public final void n(emv emvVar, int i) {
        emvVar.getClass();
        G(emvVar.f(i));
    }

    @Override // defpackage.al6, defpackage.bl5
    public final void q(emv emvVar, int i, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        if (obj != null || this.z.e) {
            super.q(emvVar, i, eghVar, obj);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void r(long j) {
        if (this.A) {
            G(String.valueOf(j));
        } else {
            this.u.m(j);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void u() {
        uf3 uf3Var = this.u;
        uf3Var.getClass();
        ((vxg) uf3Var.c).f("null");
    }

    @Override // defpackage.taa
    public final void v(egh eghVar, Object obj) {
        String strR;
        egh eghVarB;
        u8h u8hVar = this.v;
        eghVar.getClass();
        try {
            b9h b9hVar = u8hVar.a;
            if (b9hVar.h) {
                eghVar.serialize(this, obj);
                return;
            }
            boolean z = eghVar instanceof f5;
            if (z) {
                strR = b9hVar.l != in4.NONE ? khg.r(u8hVar, eghVar.getDescriptor()) : null;
            } else {
                int i = fah.a[b9hVar.l.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    al6 al6VarB = eghVar.getDescriptor().b();
                    if (Intrinsics.f(al6VarB, aex.u) || Intrinsics.f(al6VarB, aex.x)) {
                    }
                }
            }
            if (z) {
                f5 f5Var = (f5) eghVar;
                if (obj == null) {
                    throw new IllegalArgumentException(("Value for serializer " + ((f5) eghVar).getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
                }
                eghVarB = f5Var.b(this, obj);
                if (eghVarB == null) {
                    Class<?> cls = obj.getClass();
                    uos uosVar = tos.a;
                    String strA = uosVar.b(cls).A();
                    if (strA == null) {
                        strA = uosVar.b(obj.getClass()).toString();
                    }
                    Pair pairD0 = khg.D0(f5Var.c(), strA);
                    throw new JsonEncodingException((String) pairD0.b, (String) pairD0.c, null, 8);
                }
            } else {
                eghVarB = eghVar;
            }
            if (strR != null) {
                khg.o(u8hVar, eghVar, eghVarB, strR);
                khg.p(eghVarB.getDescriptor().b());
                String strI = eghVarB.getDescriptor().i();
                this.B = strR;
                this.C = strI;
            }
            eghVarB.serialize(this, obj);
        } catch (SerializationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            String strI2 = eghVar.getDescriptor().i();
            StringBuilder sb = new StringBuilder("Serialization ");
            sb.append(StringsKt.T(strI2) ? "" : d6e.B("of '", strI2, "' "));
            sb.append("failed because of ");
            throw new JsonEncodingException(u.p(sb, message == null ? "an exception" : d6e.B("'", message, "' exception"), " in the encoder"), null, e2, 4);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void w(short s) {
        if (this.A) {
            G(String.valueOf((int) s));
        } else {
            this.u.o(s);
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void x(boolean z) {
        if (this.A) {
            G(String.valueOf(z));
        } else {
            ((vxg) this.u.c).f(String.valueOf(z));
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void y(float f) {
        if (this.A) {
            G(String.valueOf(f));
        } else {
            ((vxg) this.u.c).f(String.valueOf(f));
        }
        if (!this.z.j && Math.abs(f) > Float.MAX_VALUE) {
            throw ut3.K(null, Float.valueOf(f));
        }
    }

    @Override // defpackage.al6, defpackage.taa
    public final void z(char c) {
        G(String.valueOf(c));
    }
}
