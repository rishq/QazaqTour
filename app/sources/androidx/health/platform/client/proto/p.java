package androidx.health.platform.client.proto;

import defpackage.axp;
import defpackage.cxp;
import defpackage.dpp;
import defpackage.dxp;
import defpackage.gzr;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.vhe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends l {
    public static final int ACCESS_TYPE_FIELD_NUMBER = 2;
    public static final int DATA_TYPE_FIELD_NUMBER = 1;
    private static final p DEFAULT_INSTANCE;
    private static volatile dpp PARSER = null;
    public static final int PERMISSION_FIELD_NUMBER = 3;
    private int accessType_;
    private int bitField0_;
    private f dataType_;
    private String permission_ = "";

    static {
        p pVar = new p();
        DEFAULT_INSTANCE = pVar;
        l.n(p.class, pVar);
    }

    public static dxp q() {
        return (dxp) DEFAULT_INSTANCE.c();
    }

    public static p r(byte[] bArr) {
        return (p) l.m(DEFAULT_INSTANCE, bArr);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (axp.a[vheVar.ordinal()]) {
            case 1:
                return new p();
            case 2:
                return new dxp(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "dataType_", "accessType_", cxp.internalGetVerifier(), "permission_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (p.class) {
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

    public final String p() {
        return this.permission_;
    }

    public final void s(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.permission_ = str;
    }
}
