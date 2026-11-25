package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sup extends d implements tup {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final sup DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile epp PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private xp1 applicationInfo_;
    private int bitField0_;
    private tge gaugeMetric_;
    private oym networkRequestMetric_;
    private jaz traceMetric_;
    private yq00 transportInfo_;

    static {
        sup supVar = new sup();
        DEFAULT_INSTANCE = supVar;
        d.s(sup.class, supVar);
    }

    public static rup y() {
        return (rup) DEFAULT_INSTANCE.j();
    }

    public final void A(tge tgeVar) {
        this.gaugeMetric_ = tgeVar;
        this.bitField0_ |= 8;
    }

    public final void B(oym oymVar) {
        this.networkRequestMetric_ = oymVar;
        this.bitField0_ |= 4;
    }

    public final void C(jaz jazVar) {
        this.traceMetric_ = jazVar;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.tup
    public final boolean a() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // defpackage.tup
    public final boolean b() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // defpackage.tup
    public final oym c() {
        oym oymVar = this.networkRequestMetric_;
        return oymVar == null ? oym.z() : oymVar;
    }

    @Override // defpackage.tup
    public final boolean d() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.tup
    public final jaz e() {
        jaz jazVar = this.traceMetric_;
        return jazVar == null ? jaz.E() : jazVar;
    }

    @Override // defpackage.tup
    public final tge f() {
        tge tgeVar = this.gaugeMetric_;
        return tgeVar == null ? tge.B() : tgeVar;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (qup.a[wheVar.ordinal()]) {
            case 1:
                return new sup();
            case 2:
                return new rup(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (sup.class) {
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

    public final xp1 w() {
        xp1 xp1Var = this.applicationInfo_;
        return xp1Var == null ? xp1.x() : xp1Var;
    }

    public final boolean x() {
        return (this.bitField0_ & 1) != 0;
    }

    public final void z(xp1 xp1Var) {
        this.applicationInfo_ = xp1Var;
        this.bitField0_ |= 1;
    }
}
