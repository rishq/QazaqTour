package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.s7t;
import defpackage.t7t;
import defpackage.vhe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends l {
    public static final int CALLING_PACKAGE_FIELD_NUMBER = 1;
    private static final q DEFAULT_INSTANCE;
    public static final int IS_IN_FOREGROUND_FIELD_NUMBER = 4;
    private static volatile dpp PARSER = null;
    public static final int PERMISSION_TOKEN_FIELD_NUMBER = 3;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private boolean isInForeground_;
    private int sdkVersion_;
    private String callingPackage_ = "";
    private String permissionToken_ = "";

    static {
        q qVar = new q();
        DEFAULT_INSTANCE = qVar;
        l.n(q.class, qVar);
    }

    public static t7t t() {
        return (t7t) DEFAULT_INSTANCE.c();
    }

    public static q u(byte[] bArr) {
        return (q) l.m(DEFAULT_INSTANCE, bArr);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (s7t.a[vheVar.ordinal()]) {
            case 1:
                return new q();
            case 2:
                return new t7t(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"bitField0_", "callingPackage_", "sdkVersion_", "permissionToken_", "isInForeground_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (q.class) {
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
        return this.callingPackage_;
    }

    public final boolean q() {
        return this.isInForeground_;
    }

    public final String r() {
        return this.permissionToken_;
    }

    public final int s() {
        return this.sdkVersion_;
    }

    public final void v(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.callingPackage_ = str;
    }

    public final void w(boolean z) {
        this.bitField0_ |= 8;
        this.isInForeground_ = z;
    }

    public final void x(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.permissionToken_ = str;
    }

    public final void y(int i) {
        this.bitField0_ |= 2;
        this.sdkVersion_ = i;
    }
}
