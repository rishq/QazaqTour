package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.h88;
import defpackage.i88;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.q88;
import defpackage.vhe;
import defpackage.vzj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends l {
    private static final i DEFAULT_INSTANCE;
    public static final int END_TIME_MILLIS_FIELD_NUMBER = 3;
    private static volatile dpp PARSER = null;
    public static final int START_TIME_MILLIS_FIELD_NUMBER = 2;
    public static final int VALUES_FIELD_NUMBER = 1;
    private int bitField0_;
    private long endTimeMillis_;
    private long startTimeMillis_;
    private vzj values_ = vzj.c;

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        l.n(i.class, iVar);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (h88.a[vheVar.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new i88(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0001\u0000\u0000\u00012\u0002ဂ\u0000\u0003ဂ\u0001", new Object[]{"bitField0_", "values_", q88.a, "startTimeMillis_", "endTimeMillis_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (i.class) {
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
