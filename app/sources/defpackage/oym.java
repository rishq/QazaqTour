package defpackage;

import com.google.protobuf.d;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oym extends d implements s1l {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final oym DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile epp PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private wzj customAttributes_ = wzj.c;
    private String url_ = "";
    private String responseContentType_ = "";
    private awg perfSessions_ = unr.e;

    static {
        oym oymVar = new oym();
        DEFAULT_INSTANCE = oymVar;
        d.s(oym.class, oymVar);
    }

    public static kym R() {
        return (kym) DEFAULT_INSTANCE.j();
    }

    public static oym z() {
        return DEFAULT_INSTANCE;
    }

    public final mym A() {
        mym mymVarForNumber = mym.forNumber(this.httpMethod_);
        return mymVarForNumber == null ? mym.HTTP_METHOD_UNKNOWN : mymVarForNumber;
    }

    public final int B() {
        return this.httpResponseCode_;
    }

    public final awg C() {
        return this.perfSessions_;
    }

    public final long D() {
        return this.requestPayloadBytes_;
    }

    public final long E() {
        return this.responsePayloadBytes_;
    }

    public final long F() {
        return this.timeToRequestCompletedUs_;
    }

    public final long G() {
        return this.timeToResponseCompletedUs_;
    }

    public final long H() {
        return this.timeToResponseInitiatedUs_;
    }

    public final String I() {
        return this.url_;
    }

    public final boolean J() {
        return (this.bitField0_ & 128) != 0;
    }

    public final boolean K() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean L() {
        return (this.bitField0_ & 32) != 0;
    }

    public final boolean M() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean N() {
        return (this.bitField0_ & 8) != 0;
    }

    public final boolean O() {
        return (this.bitField0_ & 256) != 0;
    }

    public final boolean P() {
        return (this.bitField0_ & 1024) != 0;
    }

    public final boolean Q() {
        return (this.bitField0_ & 512) != 0;
    }

    public final void S(long j) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j;
    }

    public final void T(mym mymVar) {
        this.httpMethod_ = mymVar.getNumber();
        this.bitField0_ |= 2;
    }

    public final void U(int i) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i;
    }

    public final void V(nym nymVar) {
        this.networkClientErrorReason_ = nymVar.getNumber();
        this.bitField0_ |= 16;
    }

    public final void W(long j) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j;
    }

    public final void X(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    public final void Y(long j) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j;
    }

    public final void Z(long j) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j;
    }

    public final void a0(long j) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j;
    }

    public final void b0(long j) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j;
    }

    public final void c0(String str) {
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (jym.a[wheVar.ordinal()]) {
            case 1:
                return new oym();
            case 2:
                return new kym(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", mym.internalGetVerifier(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", nym.internalGetVerifier(), "customAttributes_", lym.a, "perfSessions_", xup.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (oym.class) {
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

    public final void w(List list) {
        awg awgVarQ = this.perfSessions_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.perfSessions_ = awgVarQ;
        }
        lhe.h(awgVarQ, list);
    }

    public final void x() {
        this.bitField0_ &= -65;
        this.responseContentType_ = DEFAULT_INSTANCE.responseContentType_;
    }

    public final long y() {
        return this.clientStartTimeUs_;
    }
}
