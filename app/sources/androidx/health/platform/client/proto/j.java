package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.h88;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.r88;
import defpackage.vhe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends l {
    public static final int BOOLEAN_VAL_FIELD_NUMBER = 5;
    private static final j DEFAULT_INSTANCE;
    public static final int DOUBLE_VAL_FIELD_NUMBER = 2;
    public static final int ENUM_VAL_FIELD_NUMBER = 4;
    public static final int LONG_VAL_FIELD_NUMBER = 1;
    private static volatile dpp PARSER = null;
    public static final int STRING_VAL_FIELD_NUMBER = 3;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        l.n(j.class, jVar);
    }

    public static j p() {
        return DEFAULT_INSTANCE;
    }

    public static r88 q() {
        return (r88) DEFAULT_INSTANCE.c();
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (h88.a[vheVar.ordinal()]) {
            case 1:
                return new j();
            case 2:
                return new r88(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဵ\u0000\u0002ဳ\u0000\u0003ျ\u0000\u0004ျ\u0000\u0005်\u0000", new Object[]{"value_", "valueCase_", "bitField0_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (j.class) {
                    try {
                        oheVar = PARSER;
                        if (oheVar == null) {
                            oheVar = new ohe();
                            PARSER = oheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return oheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final void r() {
        this.valueCase_ = 5;
        this.value_ = Boolean.FALSE;
    }

    public final void s(double d) {
        this.valueCase_ = 2;
        this.value_ = Double.valueOf(d);
    }

    public final void t(String str) {
        this.valueCase_ = 4;
        this.value_ = str;
    }
}
