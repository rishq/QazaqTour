package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tge extends d implements s1l {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final tge DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile epp PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private awg androidMemoryReadings_;
    private int bitField0_;
    private awg cpuMetricReadings_;
    private pge gaugeMetadata_;
    private String sessionId_ = "";

    static {
        tge tgeVar = new tge();
        DEFAULT_INSTANCE = tgeVar;
        d.s(tge.class, tgeVar);
    }

    public tge() {
        unr unrVar = unr.e;
        this.cpuMetricReadings_ = unrVar;
        this.androidMemoryReadings_ = unrVar;
    }

    public static tge B() {
        return DEFAULT_INSTANCE;
    }

    public static sge F() {
        return (sge) DEFAULT_INSTANCE.j();
    }

    public final int A() {
        return this.cpuMetricReadings_.size();
    }

    public final pge C() {
        pge pgeVar = this.gaugeMetadata_;
        return pgeVar == null ? pge.w() : pgeVar;
    }

    public final boolean D() {
        return (this.bitField0_ & 2) != 0;
    }

    public final boolean E() {
        return (this.bitField0_ & 1) != 0;
    }

    public final void G(pge pgeVar) {
        pgeVar.getClass();
        this.gaugeMetadata_ = pgeVar;
        this.bitField0_ |= 2;
    }

    public final void H(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (rge.a[wheVar.ordinal()]) {
            case 1:
                return new tge();
            case 2:
                return new sge();
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", np6.class, "gaugeMetadata_", "androidMemoryReadings_", f71.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (tge.class) {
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

    public final void x(f71 f71Var) {
        f71Var.getClass();
        awg awgVarQ = this.androidMemoryReadings_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.androidMemoryReadings_ = awgVarQ;
        }
        awgVarQ.add(f71Var);
    }

    public final void y(np6 np6Var) {
        np6Var.getClass();
        awg awgVarQ = this.cpuMetricReadings_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.cpuMetricReadings_ = awgVarQ;
        }
        awgVarQ.add(np6Var);
    }

    public final int z() {
        return this.androidMemoryReadings_.size();
    }
}
