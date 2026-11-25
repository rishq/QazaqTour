package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.h88;
import defpackage.i88;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.vhe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends l {
    private static final g DEFAULT_INSTANCE;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int MANUFACTURER_FIELD_NUMBER = 2;
    public static final int MODEL_FIELD_NUMBER = 3;
    private static volatile dpp PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 4;
    private int bitField0_;
    private String identifier_ = "";
    private String manufacturer_ = "";
    private String model_ = "";
    private String type_ = "";

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        l.n(g.class, gVar);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (h88.a[vheVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new i88(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"bitField0_", "identifier_", "manufacturer_", "model_", "type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (g.class) {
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
}
