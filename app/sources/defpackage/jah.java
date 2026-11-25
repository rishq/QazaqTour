package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class jah implements q9h, taa, bl5 {
    public final ArrayList a;
    public final u8h b;
    public final Function1 c;
    public final b9h d;
    public String e;
    public String f;
    public final /* synthetic */ byte g;
    public Object h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jah(u8h u8hVar, Function1 function1, byte b) {
        this(u8hVar, function1, 0);
        this.g = b;
        u8hVar.getClass();
        function1.getClass();
        switch (b) {
            case 1:
                this(u8hVar, function1, 0);
                this.h = new LinkedHashMap();
                break;
            case 2:
                this(u8hVar, function1, 0);
                this.h = new ArrayList();
                break;
            default:
                this.a.add("primitive");
                break;
        }
    }

    @Override // defpackage.bl5
    public final void B(int i, int i2, emv emvVar) {
        emvVar.getClass();
        P(l9h.a(Integer.valueOf(i2)), N(emvVar, i));
    }

    @Override // defpackage.bl5
    public final void D(c5r c5rVar, int i, char c) {
        P(l9h.b(String.valueOf(c)), N(c5rVar, i));
    }

    @Override // defpackage.taa
    public final void E(int i) {
        String str = (String) O();
        str.getClass();
        P(l9h.a(Integer.valueOf(i)), str);
    }

    @Override // defpackage.q9h
    public final void F(k9h k9hVar) {
        k9hVar.getClass();
        if (this.e == null || (k9hVar instanceof bah)) {
            v(o9h.a, k9hVar);
        } else {
            khg.E0(k9hVar, this.f);
            throw null;
        }
    }

    @Override // defpackage.taa
    public final void G(String str) {
        str.getClass();
        String str2 = (String) O();
        str2.getClass();
        P(l9h.b(str), str2);
    }

    @Override // defpackage.bl5
    public final void H(emv emvVar, int i, float f) {
        emvVar.getClass();
        K(N(emvVar, i), f);
    }

    public final void I(emv emvVar, int i, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        this.a.add(N(emvVar, i));
        C(eghVar, obj);
    }

    public final void J(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        P(l9h.a(Double.valueOf(d)), str);
        if (!this.d.j && Math.abs(d) > Double.MAX_VALUE) {
            throw ut3.K(str, Double.valueOf(d));
        }
    }

    public final void K(Object obj, float f) {
        String str = (String) obj;
        str.getClass();
        P(l9h.a(Float.valueOf(f)), str);
        if (!this.d.j && Math.abs(f) > Float.MAX_VALUE) {
            throw ut3.K(str, Float.valueOf(f));
        }
    }

    public final taa L(Object obj, emv emvVar) {
        String str = (String) obj;
        str.getClass();
        emvVar.getClass();
        if (rcx.b(emvVar)) {
            return new o3(this, str);
        }
        if (rcx.a(emvVar)) {
            return new o3(this, str, emvVar);
        }
        this.a.add(str);
        return this;
    }

    public k9h M() {
        switch (this.g) {
            case 0:
                k9h k9hVar = (k9h) this.h;
                if (k9hVar != null) {
                    return k9hVar;
                }
                k530.l("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new bah((LinkedHashMap) this.h);
            default:
                return new w8h((ArrayList) this.h);
        }
    }

    public final String N(emv emvVar, int i) {
        String strValueOf;
        emvVar.getClass();
        byte b = this.g;
        emvVar.getClass();
        switch (b) {
            case 2:
                strValueOf = String.valueOf(i);
                break;
            default:
                u8h u8hVar = this.b;
                u8hVar.getClass();
                jq6.M(u8hVar, emvVar);
                strValueOf = emvVar.f(i);
                break;
        }
        strValueOf.getClass();
        return strValueOf;
    }

    public final Object O() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        return arrayList.remove(arrayList.size() - 1);
    }

    public void P(k9h k9hVar, String str) {
        byte b = this.g;
        str.getClass();
        k9hVar.getClass();
        switch (b) {
            case 0:
                if (str != "primitive") {
                    k530.l("This output can only consume primitives with 'primitive' tag");
                } else if (((k9h) this.h) != null) {
                    k530.l("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                } else {
                    this.h = k9hVar;
                    this.c.invoke(k9hVar);
                }
                break;
            case 1:
                ((LinkedHashMap) this.h).put(str, k9hVar);
                break;
            default:
                ((ArrayList) this.h).add(Integer.parseInt(str), k9hVar);
                break;
        }
    }

    @Override // defpackage.bl5
    public final void a(emv emvVar) {
        emvVar.getClass();
        if (!this.a.isEmpty()) {
            O();
        }
        this.c.invoke(M());
    }

    @Override // defpackage.taa
    public final bl5 b(emv emvVar) {
        jah jahVar;
        emvVar.getClass();
        Function1 w1Var = CollectionsKt.f0(this.a) == null ? this.c : new w1(this, (byte) 1);
        al6 al6VarB = emvVar.b();
        boolean zF = Intrinsics.f(al6VarB, aex.v);
        u8h u8hVar = this.b;
        if (zF || (al6VarB instanceof wuq)) {
            jahVar = new jah(u8hVar, w1Var, (byte) 2);
        } else if (Intrinsics.f(al6VarB, aex.w)) {
            emv emvVarN = c0f.n(emvVar.h(0), u8hVar.b);
            al6 al6VarB2 = emvVarN.b();
            if (!(al6VarB2 instanceof e5r) && !Intrinsics.f(al6VarB2, kmv.u)) {
                throw ut3.L(emvVarN);
            }
            w1Var.getClass();
            rah rahVar = new rah(u8hVar, w1Var, (byte) 1);
            rahVar.j = true;
            jahVar = rahVar;
        } else {
            jahVar = new jah(u8hVar, w1Var, (byte) 1);
        }
        String str = this.e;
        if (str != null) {
            if (jahVar instanceof rah) {
                rah rahVar2 = (rah) jahVar;
                rahVar2.P(l9h.b(str), Action.KEY_ATTRIBUTE);
                String strI = this.f;
                if (strI == null) {
                    strI = emvVar.i();
                }
                rahVar2.P(l9h.b(strI), "value");
            } else {
                String strI2 = this.f;
                if (strI2 == null) {
                    strI2 = emvVar.i();
                }
                jahVar.P(l9h.b(strI2), str);
            }
            this.e = null;
            this.f = null;
        }
        return jahVar;
    }

    @Override // defpackage.taa
    public final xzo c() {
        return this.b.b;
    }

    @Override // defpackage.q9h
    public final u8h d() {
        return this.b;
    }

    @Override // defpackage.bl5
    public final boolean e(emv emvVar) {
        emvVar.getClass();
        return this.d.a;
    }

    @Override // defpackage.taa
    public final void f(double d) {
        J(O(), d);
    }

    @Override // defpackage.bl5
    public final void g(emv emvVar, int i, long j) {
        emvVar.getClass();
        P(l9h.a(Long.valueOf(j)), N(emvVar, i));
    }

    @Override // defpackage.taa
    public final void h(byte b) {
        String str = (String) O();
        str.getClass();
        P(l9h.a(Byte.valueOf(b)), str);
    }

    @Override // defpackage.taa
    public final taa i(emv emvVar) {
        emvVar.getClass();
        if (CollectionsKt.f0(this.a) == null) {
            return new jah(this.b, this.c, (byte) 0).i(emvVar);
        }
        if (this.e != null) {
            this.f = emvVar.i();
        }
        return L(O(), emvVar);
    }

    @Override // defpackage.bl5
    public final void j(emv emvVar, int i, boolean z) {
        emvVar.getClass();
        String strN = N(emvVar, i);
        Boolean boolValueOf = Boolean.valueOf(z);
        cmg cmgVar = l9h.a;
        P(new v9h(boolValueOf, false, null), strN);
    }

    @Override // defpackage.bl5
    public final void k(emv emvVar, int i, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        this.a.add(N(emvVar, i));
        v(eghVar, obj);
    }

    @Override // defpackage.bl5
    public final void l(emv emvVar, int i, double d) {
        emvVar.getClass();
        J(N(emvVar, i), d);
    }

    @Override // defpackage.bl5
    public final void m(c5r c5rVar, int i, byte b) {
        P(l9h.a(Byte.valueOf(b)), N(c5rVar, i));
    }

    @Override // defpackage.taa
    public final void n(emv emvVar, int i) {
        emvVar.getClass();
        String str = (String) O();
        str.getClass();
        P(l9h.b(emvVar.f(i)), str);
    }

    @Override // defpackage.bl5
    public final void o(c5r c5rVar, int i, short s) {
        P(l9h.a(Short.valueOf(s)), N(c5rVar, i));
    }

    @Override // defpackage.bl5
    public final void p(emv emvVar, int i, String str) {
        emvVar.getClass();
        str.getClass();
        P(l9h.b(str), N(emvVar, i));
    }

    @Override // defpackage.bl5
    public void q(emv emvVar, int i, egh eghVar, Object obj) {
        switch (this.g) {
            case 1:
                emvVar.getClass();
                eghVar.getClass();
                if (obj != null || this.d.e) {
                    I(emvVar, i, eghVar, obj);
                }
                break;
            default:
                I(emvVar, i, eghVar, obj);
                break;
        }
    }

    @Override // defpackage.taa
    public final void r(long j) {
        String str = (String) O();
        str.getClass();
        P(l9h.a(Long.valueOf(j)), str);
    }

    @Override // defpackage.bl5
    public final taa s(c5r c5rVar, int i) {
        return L(N(c5rVar, i), c5rVar.h(i));
    }

    @Override // defpackage.taa
    public final void u() {
        String str = (String) CollectionsKt.f0(this.a);
        if (str == null) {
            this.c.invoke(y9h.INSTANCE);
        } else {
            P(y9h.INSTANCE, str);
        }
    }

    @Override // defpackage.taa
    public final void v(egh eghVar, Object obj) {
        String strR;
        egh eghVarB;
        eghVar.getClass();
        try {
            Object objF0 = CollectionsKt.f0(this.a);
            u8h u8hVar = this.b;
            if (objF0 == null) {
                emv emvVarN = c0f.n(eghVar.getDescriptor(), u8hVar.b);
                if ((emvVarN.b() instanceof e5r) || emvVarN.b() == kmv.u) {
                    new jah(u8hVar, this.c, (byte) 0).v(eghVar, obj);
                    return;
                }
            }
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
                this.e = strR;
                this.f = strI;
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

    @Override // defpackage.taa
    public final void w(short s) {
        String str = (String) O();
        str.getClass();
        P(l9h.a(Short.valueOf(s)), str);
    }

    @Override // defpackage.taa
    public final void x(boolean z) {
        String str = (String) O();
        str.getClass();
        Boolean boolValueOf = Boolean.valueOf(z);
        cmg cmgVar = l9h.a;
        P(new v9h(boolValueOf, false, null), str);
    }

    @Override // defpackage.taa
    public final void y(float f) {
        K(O(), f);
    }

    @Override // defpackage.taa
    public final void z(char c) {
        String str = (String) O();
        str.getClass();
        P(l9h.b(String.valueOf(c)), str);
    }

    @Override // defpackage.taa
    public final void A() {
    }

    public jah(u8h u8hVar, Function1 function1, int i) {
        this.a = new ArrayList();
        this.b = u8hVar;
        this.c = function1;
        this.d = u8hVar.a;
    }
}
