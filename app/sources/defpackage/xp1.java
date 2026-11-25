package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xp1 extends d implements s1l {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final xp1 DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile epp PARSER;
    private r21 androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private wzj customAttributes_ = wzj.c;
    private String googleAppId_ = "";
    private String appInstanceId_ = "";

    static {
        xp1 xp1Var = new xp1();
        DEFAULT_INSTANCE = xp1Var;
        d.s(xp1.class, xp1Var);
    }

    public static up1 D() {
        return (up1) DEFAULT_INSTANCE.j();
    }

    public static xp1 x() {
        return DEFAULT_INSTANCE;
    }

    public final boolean A() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean B() {
        return (this.bitField0_ & 1) != 0;
    }

    public final wzj C() {
        wzj wzjVar = this.customAttributes_;
        if (wzjVar.b) {
            return wzjVar;
        }
        wzj wzjVarC = wzjVar.c();
        this.customAttributes_ = wzjVarC;
        return wzjVarC;
    }

    public final void E(r21 r21Var) {
        this.androidAppInfo_ = r21Var;
        this.bitField0_ |= 4;
    }

    public final void F(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    public final void G(aq1 aq1Var) {
        this.applicationProcessState_ = aq1Var.getNumber();
        this.bitField0_ |= 8;
    }

    public final void H(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (tp1.a[wheVar.ordinal()]) {
            case 1:
                return new xp1();
            case 2:
                return new up1(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005᠌\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", aq1.internalGetVerifier(), "customAttributes_", vp1.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (xp1.class) {
                    try {
                        pheVar = PARSER;
                        if (pheVar == null) {
                            pheVar = new phe(DEFAULT_INSTANCE);
                            PARSER = pheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return pheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final r21 w() {
        r21 r21Var = this.androidAppInfo_;
        return r21Var == null ? r21.w() : r21Var;
    }

    public final boolean y() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean z() {
        return (this.bitField0_ & 2) != 0;
    }
}
