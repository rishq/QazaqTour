package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ocx extends ut3 implements tuq {
    public final u8h c;
    public final e7i d;
    public final m3 e;
    public final xzo f;
    public int g;
    public pq8 h;
    public final b9h i;
    public final n9h j;

    public ocx(u8h u8hVar, e7i e7iVar, m3 m3Var, emv emvVar, pq8 pq8Var) {
        e7iVar.getClass();
        emvVar.getClass();
        this.c = u8hVar;
        this.d = e7iVar;
        this.e = m3Var;
        this.f = u8hVar.b;
        this.g = -1;
        this.h = pq8Var;
        b9h b9hVar = u8hVar.a;
        this.i = b9hVar;
        this.j = b9hVar.e ? null : new n9h(emvVar);
    }

    @Override // defpackage.ut3, defpackage.zk5
    public final Object A(emv emvVar, int i, egh eghVar, Object obj) {
        eah eahVar = this.e.c;
        emvVar.getClass();
        eghVar.getClass();
        boolean z = this.d == e7i.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = eahVar.d;
            int i2 = eahVar.e;
            if (iArr[i2] == -2) {
                eahVar.c[i2] = jy9.y;
            }
        }
        Object objF = f(eghVar);
        if (z) {
            int[] iArr2 = eahVar.d;
            int i3 = eahVar.e;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                eahVar.e = i4;
                if (i4 == eahVar.c.length) {
                    eahVar.b();
                }
            }
            Object[] objArr = eahVar.c;
            int i5 = eahVar.e;
            objArr[i5] = eahVar.b ? objF : evg.l;
            eahVar.d[i5] = -2;
        }
        return objF;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final String B() {
        boolean z = this.i.c;
        m3 m3Var = this.e;
        return z ? m3Var.m() : m3Var.j();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int C(emv emvVar) {
        emvVar.getClass();
        return jq6.E(emvVar, this.c, B(), " at path ".concat(this.e.c.a()));
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean D() {
        n9h n9hVar = this.j;
        return ((n9hVar != null ? n9hVar.b : false) || this.e.B(true)) ? false : true;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final byte F() {
        m3 m3Var = this.e;
        long jI = m3Var.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        m3.q(m3Var, "Failed to parse byte for input '" + jI + CoreConstants.SINGLE_QUOTE_CHAR, 0, null, 6);
        throw null;
    }

    @Override // defpackage.ut3, defpackage.zk5
    public final void a(emv emvVar) {
        emvVar.getClass();
        if (emvVar.e() == 0 && jq6.H(this.c, emvVar)) {
            while (y(emvVar) != -1) {
            }
        }
        m3 m3Var = this.e;
        if (m3Var.A()) {
            ut3.y0(m3Var, "");
            throw null;
        }
        m3Var.h(this.d.end);
        eah eahVar = m3Var.c;
        int i = eahVar.e;
        int[] iArr = eahVar.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            eahVar.e = i;
        }
        if (i != -1) {
            eahVar.e = i - 1;
        }
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final zk5 b(emv emvVar) {
        emvVar.getClass();
        u8h u8hVar = this.c;
        e7i e7iVarK = c0f.K(u8hVar, emvVar);
        m3 m3Var = this.e;
        eah eahVar = m3Var.c;
        int i = eahVar.e + 1;
        eahVar.e = i;
        short s = eahVar.a;
        if (i >= s) {
            keh.l0(s);
            throw null;
        }
        if (i == eahVar.c.length) {
            eahVar.b();
        }
        eahVar.c[i] = emvVar;
        m3Var.h(e7iVarK.begin);
        if (m3Var.v() == 4) {
            m3.q(m3Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i2 = ncx.a[e7iVarK.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return new ocx(u8hVar, e7iVarK, m3Var, emvVar, this.h);
        }
        return (this.d == e7iVarK && u8hVar.a.e) ? this : new ocx(u8hVar, e7iVarK, m3Var, emvVar, this.h);
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.f;
    }

    @Override // defpackage.h9h
    public final u8h d() {
        return this.c;
    }

    @Override // defpackage.xh8
    public final Object f(egh eghVar) {
        String strK;
        u8h u8hVar = this.c;
        eghVar.getClass();
        m3 m3Var = this.e;
        eah eahVar = m3Var.c;
        try {
            if ((eghVar instanceof f5) && !u8hVar.a.h) {
                String strR = khg.r(u8hVar, ((f5) eghVar).getDescriptor());
                String strU = m3Var.u(strR, this.i.c);
                if (strU != null) {
                    egh eghVarA = ((f5) eghVar).a(this, strU);
                    if (!(eghVarA instanceof egh)) {
                        eghVarA = null;
                    }
                    if (eghVarA == null) {
                        Pair pairD0 = khg.D0(((f5) eghVar).c(), strU);
                        m3.q(m3Var, (String) pairD0.b, 0, (String) pairD0.c, 2);
                        throw null;
                    }
                    pq8 pq8Var = new pq8((byte) 3);
                    pq8Var.b = strR;
                    this.h = pq8Var;
                    return eghVarA.deserialize(this);
                }
                if (u8hVar.a.h) {
                    return ((f5) eghVar).deserialize(this);
                }
                String strR2 = khg.r(u8hVar, ((f5) eghVar).getDescriptor());
                k9h k9hVarH = h();
                String strI = ((f5) eghVar).getDescriptor().i();
                if (!(k9hVarH instanceof bah)) {
                    StringBuilder sb = new StringBuilder("Expected ");
                    uos uosVar = tos.a;
                    sb.append(uosVar.b(bah.class).A());
                    sb.append(", but had ");
                    sb.append(uosVar.b(k9hVarH.getClass()).A());
                    sb.append(" as the serialized body of ");
                    sb.append(strI);
                    String string = sb.toString();
                    throw new JsonDecodingException(ut3.p0(-1, string, eahVar.a(), null, u8hVar.a.m ? ut3.C0(-1, k9hVarH.toString()).toString() : null), string);
                }
                bah bahVar = (bah) k9hVarH;
                k9h k9hVar = (k9h) bahVar.get(strR2);
                if (k9hVar != null) {
                    hah hahVarH = l9h.h(k9hVar);
                    strK = hahVarH instanceof y9h ? null : hahVarH.k();
                }
                egh eghVarA2 = ((f5) eghVar).a(this, strK);
                if (!(eghVarA2 instanceof egh)) {
                    eghVarA2 = null;
                }
                if (eghVarA2 != null) {
                    return ga20.k(u8hVar, strR2, bahVar, eghVarA2);
                }
                Pair pairD1 = khg.D0(((f5) eghVar).c(), strK);
                String str = (String) pairD1.b;
                throw new JsonDecodingException(ut3.p0(-1, str, eahVar.a(), (String) pairD1.c, u8hVar.a.m ? ut3.C0(-1, bahVar.toString()).toString() : null), str);
            }
            return eghVar.deserialize(this);
        } catch (MissingFieldException e) {
            String message = e.getMessage();
            message.getClass();
            if (StringsKt.L(message, "at path", false)) {
                throw e;
            }
            throw v5g.V(e, e.getMessage() + " at path: " + eahVar.a());
        } catch (SerializationException e2) {
            throw e2;
        } catch (Exception e3) {
            String strA = eahVar.a();
            String message2 = e3.getMessage();
            String strP = u.p(new StringBuilder("Deserialization failed because of "), message2 == null ? "an exception" : d6e.B("'", message2, "' exception"), " in the decoder");
            throw new JsonDecodingException(ut3.p0(-1, strP, strA, null, u8hVar.a.m ? ut3.C0(-1, m3Var.s()).toString() : null), strP, e3);
        }
    }

    @Override // defpackage.h9h
    public final k9h h() {
        return new uah(this.c.a, this.e).a();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final int k() {
        m3 m3Var = this.e;
        long jI = m3Var.i();
        int i = (int) jI;
        if (jI == i) {
            return i;
        }
        m3.q(m3Var, "Failed to parse int for input '" + jI + CoreConstants.SINGLE_QUOTE_CHAR, 0, null, 6);
        throw null;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final xh8 m(emv emvVar) {
        emvVar.getClass();
        return rcx.b(emvVar) ? new i9h(this.e, this.c) : this;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final long o() {
        return this.e.i();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final short p() {
        m3 m3Var = this.e;
        long jI = m3Var.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        m3.q(m3Var, "Failed to parse short for input '" + jI + CoreConstants.SINGLE_QUOTE_CHAR, 0, null, 6);
        throw null;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final float q() {
        m3 m3Var = this.e;
        String strL = m3Var.l();
        try {
            float f = Float.parseFloat(strL);
            if (this.c.a.j || Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            m3.q(m3Var, ut3.D0(null, Float.valueOf(f)), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final double s() {
        m3 m3Var = this.e;
        String strL = m3Var.l();
        try {
            double d = Double.parseDouble(strL);
            if (this.c.a.j || Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            m3.q(m3Var, ut3.D0(null, Double.valueOf(d)), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.tuq
    public final String t() {
        pq8 pq8Var = this.h;
        if (pq8Var != null) {
            return pq8Var.b;
        }
        return null;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean v() {
        boolean z;
        boolean z2;
        m3 m3Var = this.e;
        int iY = m3Var.y();
        if (iY == m3Var.s().length()) {
            m3.q(m3Var, "EOF", 0, null, 6);
            throw null;
        }
        if (m3Var.s().charAt(iY) == '\"') {
            iY++;
            z = true;
        } else {
            z = false;
        }
        int iX = m3Var.x(iY);
        if (iX >= m3Var.s().length() || iX == -1) {
            m3.q(m3Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iX + 1;
        int iCharAt = m3Var.s().charAt(iX) | ' ';
        if (iCharAt == 102) {
            m3Var.d(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                m3.q(m3Var, "Expected valid boolean literal prefix, but had '" + m3Var.l() + CoreConstants.SINGLE_QUOTE_CHAR, 0, null, 6);
                throw null;
            }
            m3Var.d(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (m3Var.b == m3Var.s().length()) {
            m3.q(m3Var, "EOF", 0, null, 6);
            throw null;
        }
        if (m3Var.s().charAt(m3Var.b) == '\"') {
            m3Var.b++;
            return z2;
        }
        m3.q(m3Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final char w() {
        m3 m3Var = this.e;
        String strL = m3Var.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        m3.q(m3Var, fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        int iD;
        boolean z;
        char c;
        String strW;
        m3 m3Var = this.e;
        eah eahVar = m3Var.c;
        emvVar.getClass();
        int[] iArr = ncx.a;
        e7i e7iVar = this.d;
        int i = iArr[e7iVar.ordinal()];
        char c2 = CoreConstants.COLON_CHAR;
        boolean zA = false;
        boolean z2 = true;
        int iB = -1;
        if (i == 2) {
            int i2 = this.g;
            boolean z3 = i2 % 2 != 0;
            if (!z3) {
                m3Var.h(CoreConstants.COLON_CHAR);
            } else if (i2 != -1) {
                zA = m3Var.A();
            }
            if (m3Var.c()) {
                if (z3) {
                    int i3 = this.g;
                    int i4 = m3Var.b;
                    if (i3 == -1) {
                        if (zA) {
                            m3.q(m3Var, "Unexpected leading comma", i4, null, 4);
                            throw null;
                        }
                    } else if (!zA) {
                        m3.q(m3Var, "Expected comma after the key-value pair", i4, null, 4);
                        throw null;
                    }
                }
                iB = this.g + 1;
                this.g = iB;
            } else {
                iD = -1;
                if (zA) {
                    ut3.y0(m3Var, "object");
                    throw null;
                }
                iB = iD;
            }
        } else if (i != 4) {
            boolean zA2 = m3Var.A();
            if (m3Var.c()) {
                int i5 = this.g;
                if (i5 != -1 && !zA2) {
                    m3.q(m3Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                iB = i5 + 1;
                this.g = iB;
            } else if (zA2) {
                ut3.y0(m3Var, "array");
                throw null;
            }
        } else {
            boolean zA3 = m3Var.A();
            while (true) {
                boolean zC = m3Var.c();
                n9h n9hVar = this.j;
                if (zC) {
                    b9h b9hVar = this.i;
                    boolean z4 = b9hVar.c;
                    String strM = z4 ? m3Var.m() : m3Var.e();
                    m3Var.h(c2);
                    u8h u8hVar = this.c;
                    iD = jq6.D(emvVar, u8hVar, strM);
                    int i6 = iB;
                    if (iD != -3) {
                        if (b9hVar.g) {
                            boolean zJ = emvVar.j(iD);
                            emv emvVarH = emvVar.h(iD);
                            if (!zJ || emvVarH.c() || !m3Var.B(z2)) {
                                if (Intrinsics.f(emvVarH.b(), kmv.u) && ((!emvVarH.c() || !m3Var.B(false)) && (strW = m3Var.w(z4)) != null)) {
                                    int iD2 = jq6.D(emvVarH, u8hVar, strW);
                                    boolean z5 = !u8hVar.a.e && emvVarH.c();
                                    if (iD2 == -3 && (zJ || z5)) {
                                        m3Var.j();
                                    }
                                }
                            }
                            zA3 = m3Var.A();
                            z = false;
                        }
                        if (n9hVar != null) {
                            n9hVar.a(iD);
                        }
                        iB = iD;
                    } else {
                        zA3 = false;
                        z = true;
                    }
                    if (z) {
                        if (!jq6.H(u8hVar, emvVar)) {
                            pq8 pq8Var = this.h;
                            if (pq8Var == null || !Intrinsics.f(pq8Var.b, strM)) {
                                int i7 = eahVar.e;
                                int[] iArr2 = eahVar.d;
                                if (iArr2[i7] == -2) {
                                    iArr2[i7] = i6;
                                    i7--;
                                    eahVar.e = i7;
                                }
                                if (i7 != i6) {
                                    eahVar.e = i7 + i6;
                                }
                                m3Var.p(StringsKt.V(m3Var.z(0, m3Var.b), strM, 0, 6), fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Encountered an unknown key '", strM), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                                throw null;
                            }
                            pq8Var.b = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bV = m3Var.v();
                        if (bV == 8 || bV == 6) {
                            while (true) {
                                byte bV2 = m3Var.v();
                                if (bV2 != 1) {
                                    c = 6;
                                    if (bV2 == 8 || bV2 == 6) {
                                        arrayList.add(Byte.valueOf(bV2));
                                    } else if (bV2 == 9) {
                                        if (((Number) CollectionsKt.d0(arrayList)).byteValue() != 8) {
                                            m3.q(m3Var, "found ] instead of }", 0, null, 6);
                                            throw null;
                                        }
                                        oz4.C(arrayList);
                                    } else if (bV2 == 7) {
                                        if (((Number) CollectionsKt.d0(arrayList)).byteValue() != 6) {
                                            m3.q(m3Var, "found } instead of ]", 0, null, 6);
                                            throw null;
                                        }
                                        oz4.C(arrayList);
                                    } else if (bV2 == 10) {
                                        m3.q(m3Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    m3Var.f();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z4) {
                                    m3Var.l();
                                } else {
                                    m3Var.e();
                                }
                            }
                        } else {
                            m3Var.l();
                            c = 6;
                        }
                        zA3 = m3Var.A();
                    }
                    c2 = CoreConstants.COLON_CHAR;
                    z2 = true;
                    iB = -1;
                } else {
                    if (zA3) {
                        ut3.y0(m3Var, "object");
                        throw null;
                    }
                    iB = n9hVar != null ? n9hVar.b() : -1;
                }
            }
        }
        if (e7iVar != e7i.MAP) {
            eahVar.d[eahVar.e] = iB;
        }
        return iB;
    }
}
