package defpackage;

import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l9h {
    public static final cmg a;

    static {
        cn3.q0(adx.a);
        a = isg.j(gdx.a, "kotlinx.serialization.json.JsonUnquotedLiteral");
    }

    public static final hah a(Number number) {
        return new v9h(number, false, null);
    }

    public static final hah b(String str) {
        return str == null ? y9h.INSTANCE : new v9h(str, true, null);
    }

    public static final void c(k9h k9hVar, String str) {
        throw new IllegalArgumentException("Element " + tos.a.b(k9hVar.getClass()) + " is not a " + str);
    }

    public static final Boolean d(hah hahVar) {
        String strK = hahVar.k();
        String[] strArr = fdx.a;
        strK.getClass();
        if (strK.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (strK.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final Integer e(hah hahVar) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(i(hahVar));
        } catch (JsonDecodingException unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    public static final w8h f(k9h k9hVar) {
        k9hVar.getClass();
        w8h w8hVar = k9hVar instanceof w8h ? (w8h) k9hVar : null;
        if (w8hVar != null) {
            return w8hVar;
        }
        c(k9hVar, "JsonArray");
        throw null;
    }

    public static final bah g(k9h k9hVar) {
        k9hVar.getClass();
        bah bahVar = k9hVar instanceof bah ? (bah) k9hVar : null;
        if (bahVar != null) {
            return bahVar;
        }
        c(k9hVar, "JsonObject");
        throw null;
    }

    public static final hah h(k9h k9hVar) {
        k9hVar.getClass();
        hah hahVar = k9hVar instanceof hah ? (hah) k9hVar : null;
        if (hahVar != null) {
            return hahVar;
        }
        c(k9hVar, "JsonPrimitive");
        throw null;
    }

    public static final long i(hah hahVar) {
        bdx bdxVarW = waj.w(u8h.d, hahVar.k());
        String str = bdxVarW.f;
        long jI = bdxVarW.i();
        if (bdxVarW.f() == 10) {
            return jI;
        }
        int i = bdxVarW.b;
        int i2 = i > 0 ? i - 1 : i;
        m3.q(bdxVarW, d6e.B("Expected input to contain a single valid number, but got '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' after it"), i2, null, 4);
        throw null;
    }
}
