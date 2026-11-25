package defpackage;

import androidx.datastore.preferences.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p0r extends e {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final p0r DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile fpp PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        p0r p0rVar = new p0r();
        DEFAULT_INSTANCE = p0rVar;
        e.i(p0r.class, p0rVar);
    }

    public static p0r n() {
        return DEFAULT_INSTANCE;
    }

    public static n0r v() {
        return (n0r) ((nhe) DEFAULT_INSTANCE.b(xhe.NEW_BUILDER));
    }

    public final void A(int i) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i);
    }

    public final void B(long j) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j);
    }

    public final void C(String str) {
        this.valueCase_ = 5;
        this.value_ = str;
    }

    public final void D(m0r m0rVar) {
        this.value_ = m0rVar;
        this.valueCase_ = 6;
    }

    @Override // androidx.datastore.preferences.protobuf.e
    public final Object b(xhe xheVar) {
        fpp qheVar;
        switch (h0r.a[xheVar.ordinal()]) {
            case 1:
                return new p0r();
            case 2:
                return new n0r(DEFAULT_INSTANCE);
            case 3:
                return new izr(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", m0r.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                fpp fppVar = PARSER;
                if (fppVar != null) {
                    return fppVar;
                }
                synchronized (p0r.class) {
                    try {
                        qheVar = PARSER;
                        if (qheVar == null) {
                            qheVar = new qhe();
                            PARSER = qheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return qheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final boolean l() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final yr3 m() {
        return this.valueCase_ == 8 ? (yr3) this.value_ : yr3.d;
    }

    public final double o() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public final float p() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int q() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long r() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String s() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final m0r t() {
        return this.valueCase_ == 6 ? (m0r) this.value_ : m0r.n();
    }

    public final o0r u() {
        return o0r.forNumber(this.valueCase_);
    }

    public final void w(boolean z) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z);
    }

    public final void x(yr3 yr3Var) {
        this.valueCase_ = 8;
        this.value_ = yr3Var;
    }

    public final void y(double d) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d);
    }

    public final void z(float f) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f);
    }
}
