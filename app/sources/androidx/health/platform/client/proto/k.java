package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.lr6;
import defpackage.ohe;
import defpackage.tnr;
import defpackage.vhe;
import defpackage.wta;
import defpackage.xta;
import defpackage.zvg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends l {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final k DEFAULT_INSTANCE;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile dpp PARSER = null;
    public static final int PERMISSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private int code_;
    private String message_ = "";
    private zvg permission_ = tnr.e;

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        l.n(k.class, kVar);
    }

    public static xta s() {
        return (xta) DEFAULT_INSTANCE.c();
    }

    public static k t(byte[] bArr) {
        return (k) l.m(DEFAULT_INSTANCE, bArr);
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (wta.a[vheVar.ordinal()]) {
            case 1:
                return new k();
            case 2:
                return new xta(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"bitField0_", "code_", "message_", "permission_", p.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (k.class) {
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

    public final int p() {
        return this.code_;
    }

    public final String q() {
        return this.message_;
    }

    public final boolean r() {
        return (this.bitField0_ & 2) != 0;
    }

    public final void u(int i) {
        this.bitField0_ |= 1;
        this.code_ = i;
    }

    public final void v(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.message_ = str;
    }
}
