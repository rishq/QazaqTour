package defpackage;

import com.google.protobuf.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jaz extends d implements s1l {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final jaz DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile epp PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private wzj counters_;
    private wzj customAttributes_;
    private long durationUs_;
    private boolean isAuto_;
    private String name_;
    private awg perfSessions_;
    private awg subtraces_;

    static {
        jaz jazVar = new jaz();
        DEFAULT_INSTANCE = jazVar;
        d.s(jaz.class, jazVar);
    }

    public jaz() {
        wzj wzjVar = wzj.c;
        this.counters_ = wzjVar;
        this.customAttributes_ = wzjVar;
        this.name_ = "";
        unr unrVar = unr.e;
        this.subtraces_ = unrVar;
        this.perfSessions_ = unrVar;
    }

    public static jaz E() {
        return DEFAULT_INSTANCE;
    }

    public static gaz M() {
        return (gaz) DEFAULT_INSTANCE.j();
    }

    public final boolean A() {
        return this.customAttributes_.containsKey("Hosting_activity");
    }

    public final int B() {
        return this.counters_.size();
    }

    public final Map C() {
        return Collections.unmodifiableMap(this.counters_);
    }

    public final Map D() {
        return Collections.unmodifiableMap(this.customAttributes_);
    }

    public final long F() {
        return this.durationUs_;
    }

    public final String G() {
        return this.name_;
    }

    public final awg H() {
        return this.perfSessions_;
    }

    public final awg I() {
        return this.subtraces_;
    }

    public final boolean J() {
        return (this.bitField0_ & 4) != 0;
    }

    public final wzj K() {
        wzj wzjVar = this.counters_;
        if (wzjVar.b) {
            return wzjVar;
        }
        wzj wzjVarC = wzjVar.c();
        this.counters_ = wzjVarC;
        return wzjVarC;
    }

    public final wzj L() {
        wzj wzjVar = this.customAttributes_;
        if (wzjVar.b) {
            return wzjVar;
        }
        wzj wzjVarC = wzjVar.c();
        this.customAttributes_ = wzjVarC;
        return wzjVarC;
    }

    public final void N(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    public final void O(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    public final void P(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (faz.a[wheVar.ordinal()]) {
            case 1:
                return new jaz();
            case 2:
                return new gaz(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", haz.a, "subtraces_", jaz.class, "customAttributes_", iaz.a, "perfSessions_", xup.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (jaz.class) {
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

    public final void x(ArrayList arrayList) {
        awg awgVarQ = this.subtraces_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.subtraces_ = awgVarQ;
        }
        lhe.h(awgVarQ, arrayList);
    }

    public final void y(xup xupVar) {
        awg awgVarQ = this.perfSessions_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.perfSessions_ = awgVarQ;
        }
        awgVarQ.add(xupVar);
    }

    public final void z(jaz jazVar) {
        jazVar.getClass();
        awg awgVarQ = this.subtraces_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.subtraces_ = awgVarQ;
        }
        awgVarQ.add(jazVar);
    }
}
