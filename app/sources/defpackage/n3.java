package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n3 implements tuq, xh8, zk5 {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final u8h c;
    public final String d;
    public final b9h e;

    public n3(u8h u8hVar, String str) {
        this.c = u8hVar;
        this.d = str;
        this.e = u8hVar.a;
    }

    @Override // defpackage.zk5
    public final Object A(emv emvVar, int i, egh eghVar, Object obj) {
        emvVar.getClass();
        eghVar.getClass();
        this.a.add(U(emvVar, i));
        Object objF = f(eghVar);
        if (!this.b) {
            W();
        }
        this.b = false;
        return objF;
    }

    @Override // defpackage.xh8
    public final String B() {
        return S(W());
    }

    @Override // defpackage.xh8
    public final int C(emv emvVar) {
        emvVar.getClass();
        String str = (String) W();
        str.getClass();
        k9h k9hVarH = H(str);
        String strI = emvVar.i();
        boolean z = k9hVarH instanceof hah;
        u8h u8hVar = this.c;
        if (z) {
            return jq6.E(emvVar, u8hVar, ((hah) k9hVarH).k(), "");
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(hah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarH.getClass()).A());
        String strP = u.p(sb, " as the serialized body of ", strI);
        throw new JsonDecodingException(ut3.p0(-1, strP, Y(str), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), strP);
    }

    @Override // defpackage.xh8
    public boolean D() {
        return !(I() instanceof y9h);
    }

    @Override // defpackage.zk5
    public final boolean E(emv emvVar, int i) {
        emvVar.getClass();
        return J(U(emvVar, i));
    }

    @Override // defpackage.xh8
    public final byte F() {
        return K(W());
    }

    @Override // defpackage.zk5
    public final double G(emv emvVar, int i) {
        emvVar.getClass();
        return M(U(emvVar, i));
    }

    public abstract k9h H(String str);

    public final k9h I() {
        k9h k9hVarH;
        String str = (String) CollectionsKt.f0(this.a);
        return (str == null || (k9hVarH = H(str)) == null) ? V() : k9hVarH;
    }

    public final boolean J(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (k9hVarH instanceof hah) {
            hah hahVar = (hah) k9hVarH;
            try {
                Boolean boolD = l9h.d(hahVar);
                if (boolD != null) {
                    return boolD.booleanValue();
                }
                Z(hahVar, "boolean", str);
                throw null;
            } catch (IllegalArgumentException unused) {
                Z(hahVar, "boolean", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(hah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarH.getClass()).A());
        sb.append(" as the serialized body of boolean");
        String string = sb.toString();
        throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
    }

    public final byte K(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (!(k9hVarH instanceof hah)) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of byte");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        try {
            long jI = l9h.i(hahVar);
            Byte bValueOf = (-128 > jI || jI > 127) ? null : Byte.valueOf((byte) jI);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            Z(hahVar, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(hahVar, "byte", str);
            throw null;
        }
    }

    public final char L(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (k9hVarH instanceof hah) {
            hah hahVar = (hah) k9hVarH;
            try {
                return sdx.I(hahVar.k());
            } catch (IllegalArgumentException unused) {
                Z(hahVar, "char", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(hah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarH.getClass()).A());
        sb.append(" as the serialized body of char");
        String string = sb.toString();
        throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
    }

    public final double M(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        boolean z = k9hVarH instanceof hah;
        u8h u8hVar = this.c;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of double");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        try {
            cmg cmgVar = l9h.a;
            double d = Double.parseDouble(hahVar.k());
            if (u8hVar.a.j || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            String strD0 = ut3.D0(str, Double.valueOf(d));
            throw new JsonDecodingException(ut3.p0(-1, strD0, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", u8hVar.a.m ? ut3.C0(-1, I().toString()).toString() : null), strD0);
        } catch (IllegalArgumentException unused) {
            Z(hahVar, "double", str);
            throw null;
        }
    }

    public final float N(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        boolean z = k9hVarH instanceof hah;
        u8h u8hVar = this.c;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of float");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        try {
            cmg cmgVar = l9h.a;
            float f = Float.parseFloat(hahVar.k());
            if (u8hVar.a.j || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            String strD0 = ut3.D0(str, Float.valueOf(f));
            throw new JsonDecodingException(ut3.p0(-1, strD0, null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", u8hVar.a.m ? ut3.C0(-1, I().toString()).toString() : null), strD0);
        } catch (IllegalArgumentException unused) {
            Z(hahVar, "float", str);
            throw null;
        }
    }

    public final xh8 O(Object obj, emv emvVar) {
        String str = (String) obj;
        str.getClass();
        emvVar.getClass();
        if (!rcx.b(emvVar)) {
            this.a.add(str);
            return this;
        }
        k9h k9hVarH = H(str);
        String strI = emvVar.i();
        boolean z = k9hVarH instanceof hah;
        u8h u8hVar = this.c;
        if (z) {
            return new i9h(waj.w(u8hVar, ((hah) k9hVarH).k()), u8hVar);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(hah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarH.getClass()).A());
        String strP = u.p(sb, " as the serialized body of ", strI);
        throw new JsonDecodingException(ut3.p0(-1, strP, Y(str), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), strP);
    }

    public final int P(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (!(k9hVarH instanceof hah)) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of int");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        try {
            long jI = l9h.i(hahVar);
            Integer numValueOf = (-2147483648L > jI || jI > 2147483647L) ? null : Integer.valueOf((int) jI);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            Z(hahVar, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(hahVar, "int", str);
            throw null;
        }
    }

    public final long Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (k9hVarH instanceof hah) {
            hah hahVar = (hah) k9hVarH;
            try {
                return l9h.i(hahVar);
            } catch (IllegalArgumentException unused) {
                Z(hahVar, "long", str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(hah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarH.getClass()).A());
        sb.append(" as the serialized body of long");
        String string = sb.toString();
        throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
    }

    public final short R(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        if (!(k9hVarH instanceof hah)) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of short");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, this.c.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        try {
            long jI = l9h.i(hahVar);
            Short shValueOf = (-32768 > jI || jI > 32767) ? null : Short.valueOf((short) jI);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            Z(hahVar, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(hahVar, "short", str);
            throw null;
        }
    }

    public final String S(Object obj) {
        String str = (String) obj;
        str.getClass();
        k9h k9hVarH = H(str);
        boolean z = k9hVarH instanceof hah;
        u8h u8hVar = this.c;
        if (!z) {
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(hah.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarH.getClass()).A());
            sb.append(" as the serialized body of string");
            String string = sb.toString();
            throw new JsonDecodingException(ut3.p0(-1, string, Y(str), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
        }
        hah hahVar = (hah) k9hVarH;
        if (!(hahVar instanceof v9h)) {
            String strB = d6e.B("Expected string value for a non-null key '", str, "', got null literal instead");
            throw new JsonDecodingException(ut3.p0(-1, strB, Y(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", u8hVar.a.m ? ut3.C0(-1, I().toString()).toString() : null), strB);
        }
        v9h v9hVar = (v9h) hahVar;
        if (v9hVar.b || u8hVar.a.c) {
            return v9hVar.d;
        }
        String strB2 = d6e.B("String literal for value of key '", str, "' should be quoted");
        throw new JsonDecodingException(ut3.p0(-1, strB2, Y(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", u8hVar.a.m ? ut3.C0(-1, I().toString()).toString() : null), strB2);
    }

    public String T(emv emvVar, int i) {
        emvVar.getClass();
        return emvVar.f(i);
    }

    public final String U(emv emvVar, int i) {
        emvVar.getClass();
        String strT = T(emvVar, i);
        strT.getClass();
        return strT;
    }

    public abstract k9h V();

    public final Object W() {
        ArrayList arrayList = this.a;
        Object objRemove = arrayList.remove(arrayList.size() - 1);
        this.b = true;
        return objRemove;
    }

    public final String X() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : CollectionsKt.b0(arrayList, ".", "$.", null, null, 60);
    }

    public final String Y(String str) {
        str.getClass();
        return X() + CoreConstants.DOT + str;
    }

    public final void Z(hah hahVar, String str, String str2) {
        String str3 = "Failed to parse literal '" + hahVar + "' as " + (c.t(str, IntegerTokenConverter.CONVERTER_KEY, false) ? "an " : "a ").concat(str) + " value";
        throw new JsonDecodingException(ut3.p0(-1, str3, Y(str2), null, this.c.a.m ? ut3.C0(-1, I().toString()).toString() : null), str3);
    }

    @Override // defpackage.zk5
    public void a(emv emvVar) {
        emvVar.getClass();
    }

    @Override // defpackage.xh8
    public zk5 b(emv emvVar) {
        emvVar.getClass();
        k9h k9hVarI = I();
        al6 al6VarB = emvVar.b();
        boolean zF = Intrinsics.f(al6VarB, aex.v);
        u8h u8hVar = this.c;
        if (zF || (al6VarB instanceof wuq)) {
            String strI = emvVar.i();
            if (k9hVarI instanceof w8h) {
                return new pah(u8hVar, (w8h) k9hVarI);
            }
            StringBuilder sb = new StringBuilder("Expected ");
            uos uosVar = tos.a;
            sb.append(uosVar.b(w8h.class).A());
            sb.append(", but had ");
            sb.append(uosVar.b(k9hVarI.getClass()).A());
            String strP = u.p(sb, " as the serialized body of ", strI);
            throw new JsonDecodingException(ut3.p0(-1, strP, X(), null, u8hVar.a.m ? ut3.C0(-1, k9hVarI.toString()).toString() : null), strP);
        }
        boolean zF2 = Intrinsics.f(al6VarB, aex.w);
        u8h u8hVar2 = this.c;
        if (!zF2) {
            String strI2 = emvVar.i();
            if (k9hVarI instanceof bah) {
                return new oah(u8hVar2, (bah) k9hVarI, emvVar, this.d, 16);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            uos uosVar2 = tos.a;
            sb2.append(uosVar2.b(bah.class).A());
            sb2.append(", but had ");
            sb2.append(uosVar2.b(k9hVarI.getClass()).A());
            String strP2 = u.p(sb2, " as the serialized body of ", strI2);
            throw new JsonDecodingException(ut3.p0(-1, strP2, X(), null, u8hVar.a.m ? ut3.C0(-1, k9hVarI.toString()).toString() : null), strP2);
        }
        emv emvVarN = c0f.n(emvVar.h(0), u8hVar2.b);
        al6 al6VarB2 = emvVarN.b();
        if (!(al6VarB2 instanceof e5r) && !Intrinsics.f(al6VarB2, kmv.u)) {
            throw ut3.L(emvVarN);
        }
        String strI3 = emvVar.i();
        if (k9hVarI instanceof bah) {
            return new qah(u8hVar, (bah) k9hVarI, emvVar);
        }
        StringBuilder sb3 = new StringBuilder("Expected ");
        uos uosVar3 = tos.a;
        sb3.append(uosVar3.b(bah.class).A());
        sb3.append(", but had ");
        sb3.append(uosVar3.b(k9hVarI.getClass()).A());
        String strP3 = u.p(sb3, " as the serialized body of ", strI3);
        throw new JsonDecodingException(ut3.p0(-1, strP3, X(), null, u8hVar.a.m ? ut3.C0(-1, k9hVarI.toString()).toString() : null), strP3);
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.c.b;
    }

    @Override // defpackage.h9h
    public final u8h d() {
        return this.c;
    }

    @Override // defpackage.zk5
    public final xh8 e(c5r c5rVar, int i) {
        return O(U(c5rVar, i), c5rVar.h(i));
    }

    @Override // defpackage.xh8
    public final Object f(egh eghVar) {
        String strK;
        u8h u8hVar = this.c;
        eghVar.getClass();
        k9h k9hVarI = I();
        try {
            if ((eghVar instanceof f5) && !u8hVar.a.h) {
                String strR = khg.r(u8hVar, ((f5) eghVar).getDescriptor());
                k9h k9hVarI2 = I();
                String strI = ((f5) eghVar).getDescriptor().i();
                if (!(k9hVarI2 instanceof bah)) {
                    StringBuilder sb = new StringBuilder("Expected ");
                    uos uosVar = tos.a;
                    sb.append(uosVar.b(bah.class).A());
                    sb.append(", but had ");
                    sb.append(uosVar.b(k9hVarI2.getClass()).A());
                    sb.append(" as the serialized body of ");
                    sb.append(strI);
                    String string = sb.toString();
                    throw new JsonDecodingException(ut3.p0(-1, string, X(), null, u8hVar.a.m ? ut3.C0(-1, k9hVarI2.toString()).toString() : null), string);
                }
                bah bahVar = (bah) k9hVarI2;
                k9h k9hVar = (k9h) bahVar.get(strR);
                if (k9hVar != null) {
                    hah hahVarH = l9h.h(k9hVar);
                    strK = hahVarH instanceof y9h ? null : hahVarH.k();
                }
                egh eghVarA = ((f5) eghVar).a(this, strK);
                if (!(eghVarA instanceof egh)) {
                    eghVarA = null;
                }
                if (eghVarA != null) {
                    return ga20.k(u8hVar, strR, bahVar, eghVarA);
                }
                Pair pairD0 = khg.D0(((f5) eghVar).c(), strK);
                String str = (String) pairD0.b;
                throw new JsonDecodingException(ut3.p0(-1, str, X(), (String) pairD0.c, u8hVar.a.m ? ut3.C0(-1, bahVar.toString()).toString() : null), str);
            }
            return eghVar.deserialize(this);
        } catch (MissingFieldException e) {
            String message = e.getMessage();
            message.getClass();
            if (StringsKt.L(message, "at path", false)) {
                throw e;
            }
            throw v5g.V(e, e.getMessage() + " at path: " + X());
        } catch (SerializationException e2) {
            throw e2;
        } catch (Exception e3) {
            String strX = X();
            String message2 = e3.getMessage();
            String strP = u.p(new StringBuilder("Deserialization failed because of "), message2 == null ? "an exception" : d6e.B("'", message2, "' exception"), " in the decoder");
            throw new JsonDecodingException(ut3.p0(-1, strP, strX, null, u8hVar.a.m ? ut3.C0(-1, k9hVarI.toString()).toString() : null), strP, e3);
        }
    }

    @Override // defpackage.zk5
    public final char g(c5r c5rVar, int i) {
        return L(U(c5rVar, i));
    }

    @Override // defpackage.h9h
    public final k9h h() {
        return I();
    }

    @Override // defpackage.zk5
    public final byte i(c5r c5rVar, int i) {
        return K(U(c5rVar, i));
    }

    @Override // defpackage.zk5
    public final String j(emv emvVar, int i) {
        emvVar.getClass();
        return S(U(emvVar, i));
    }

    @Override // defpackage.xh8
    public final int k() {
        return P(W());
    }

    @Override // defpackage.zk5
    public final Object l(emv emvVar, int i, egh eghVar) {
        emvVar.getClass();
        eghVar.getClass();
        this.a.add(U(emvVar, i));
        Object objF = (eghVar.getDescriptor().c() || D()) ? f(eghVar) : null;
        if (!this.b) {
            W();
        }
        this.b = false;
        return objF;
    }

    @Override // defpackage.xh8
    public final xh8 m(emv emvVar) {
        emvVar.getClass();
        if (CollectionsKt.f0(this.a) != null) {
            return O(W(), emvVar);
        }
        return new iah(this.c, V(), this.d).m(emvVar);
    }

    @Override // defpackage.zk5
    public final int n(emv emvVar, int i) {
        emvVar.getClass();
        return P(U(emvVar, i));
    }

    @Override // defpackage.xh8
    public final long o() {
        return Q(W());
    }

    @Override // defpackage.xh8
    public final short p() {
        return R(W());
    }

    @Override // defpackage.xh8
    public final float q() {
        return N(W());
    }

    @Override // defpackage.zk5
    public final long r(emv emvVar, int i) {
        emvVar.getClass();
        return Q(U(emvVar, i));
    }

    @Override // defpackage.xh8
    public final double s() {
        return M(W());
    }

    @Override // defpackage.tuq
    public final String t() {
        return this.d;
    }

    @Override // defpackage.xh8
    public final boolean v() {
        return J(W());
    }

    @Override // defpackage.xh8
    public final char w() {
        return L(W());
    }

    @Override // defpackage.zk5
    public final float x(emv emvVar, int i) {
        emvVar.getClass();
        return N(U(emvVar, i));
    }

    @Override // defpackage.zk5
    public final short z(c5r c5rVar, int i) {
        return R(U(c5rVar, i));
    }
}
