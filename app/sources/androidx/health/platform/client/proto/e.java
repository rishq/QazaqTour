package androidx.health.platform.client.proto;

import defpackage.dpp;
import defpackage.gzr;
import defpackage.h88;
import defpackage.k88;
import defpackage.lr6;
import defpackage.m88;
import defpackage.n88;
import defpackage.ohe;
import defpackage.tnr;
import defpackage.vhe;
import defpackage.vzj;
import defpackage.zvg;
import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends l {
    public static final int AVG_FIELD_NUMBER = 18;
    public static final int CLIENT_ID_FIELD_NUMBER = 11;
    public static final int CLIENT_VERSION_FIELD_NUMBER = 12;
    public static final int DATA_ORIGIN_FIELD_NUMBER = 5;
    public static final int DATA_TYPE_FIELD_NUMBER = 1;
    private static final e DEFAULT_INSTANCE;
    public static final int DEVICE_FIELD_NUMBER = 13;
    public static final int END_TIME_MILLIS_FIELD_NUMBER = 10;
    public static final int END_ZONE_OFFSET_SECONDS_FIELD_NUMBER = 20;
    public static final int INSTANT_TIME_MILLIS_FIELD_NUMBER = 8;
    public static final int MAX_FIELD_NUMBER = 17;
    public static final int MIN_FIELD_NUMBER = 16;
    public static final int ORIGIN_SAMPLE_UID_FIELD_NUMBER = 14;
    public static final int ORIGIN_SERIES_UID_FIELD_NUMBER = 4;
    private static volatile dpp PARSER = null;
    public static final int RECORDING_METHOD_FIELD_NUMBER = 23;
    public static final int SERIES_VALUES_FIELD_NUMBER = 15;
    public static final int START_TIME_MILLIS_FIELD_NUMBER = 9;
    public static final int START_ZONE_OFFSET_SECONDS_FIELD_NUMBER = 19;
    public static final int SUB_TYPE_DATA_LISTS_FIELD_NUMBER = 22;
    public static final int UID_FIELD_NUMBER = 3;
    public static final int UPDATE_TIME_MILLIS_FIELD_NUMBER = 7;
    public static final int VALUES_FIELD_NUMBER = 2;
    public static final int ZONE_OFFSET_SECONDS_FIELD_NUMBER = 6;
    private b avg_;
    private int bitField0_;
    private String clientId_;
    private long clientVersion_;
    private c dataOrigin_;
    private f dataType_;
    private g device_;
    private long endTimeMillis_;
    private int endZoneOffsetSeconds_;
    private long instantTimeMillis_;
    private b max_;
    private b min_;
    private String originSampleUid_;
    private String originSeriesUid_;
    private int recordingMethod_;
    private zvg seriesValues_;
    private long startTimeMillis_;
    private int startZoneOffsetSeconds_;
    private vzj subTypeDataLists_;
    private String uid_;
    private long updateTimeMillis_;
    private vzj values_;
    private int zoneOffsetSeconds_;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        l.n(e.class, eVar);
    }

    public e() {
        vzj vzjVar = vzj.c;
        this.values_ = vzjVar;
        this.subTypeDataLists_ = vzjVar;
        this.uid_ = "";
        this.originSeriesUid_ = "";
        this.clientId_ = "";
        this.originSampleUid_ = "";
        this.seriesValues_ = tnr.e;
    }

    public static k88 r() {
        return (k88) DEFAULT_INSTANCE.c();
    }

    @Override // androidx.health.platform.client.proto.l
    public final Object d(vhe vheVar) {
        dpp oheVar;
        switch (h88.a[vheVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new k88(DEFAULT_INSTANCE);
            case 3:
                return new gzr(DEFAULT_INSTANCE, "\u0001\u0016\u0000\u0001\u0001\u0017\u0016\u0002\u0001\u0000\u0001ဉ\u0000\u00022\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဉ\u0003\u0006င\u0004\u0007ဂ\u0005\bဂ\u0006\tဂ\u0007\nဂ\b\u000bဈ\t\fဂ\n\rဉ\u000b\u000eဈ\f\u000f\u001b\u0010ဉ\r\u0011ဉ\u000e\u0012ဉ\u000f\u0013င\u0010\u0014င\u0011\u00162\u0017င\u0012", new Object[]{"bitField0_", "dataType_", "values_", n88.a, "uid_", "originSeriesUid_", "dataOrigin_", "zoneOffsetSeconds_", "updateTimeMillis_", "instantTimeMillis_", "startTimeMillis_", "endTimeMillis_", "clientId_", "clientVersion_", "device_", "originSampleUid_", "seriesValues_", h.class, "min_", "max_", "avg_", "startZoneOffsetSeconds_", "endZoneOffsetSeconds_", "subTypeDataLists_", m88.a, "recordingMethod_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                dpp dppVar = PARSER;
                if (dppVar != null) {
                    return dppVar;
                }
                synchronized (e.class) {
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

    public final vzj p() {
        vzj vzjVar = this.subTypeDataLists_;
        if (vzjVar.b) {
            return vzjVar;
        }
        vzj vzjVarC = vzjVar.c();
        this.subTypeDataLists_ = vzjVarC;
        return vzjVarC;
    }

    public final vzj q() {
        vzj vzjVar = this.values_;
        if (vzjVar.b) {
            return vzjVar;
        }
        vzj vzjVarC = vzjVar.c();
        this.values_ = vzjVarC;
        return vzjVarC;
    }

    public final void s(f fVar) {
        this.dataType_ = fVar;
        this.bitField0_ |= 1;
    }

    public final void t(long j) {
        this.bitField0_ |= 256;
        this.endTimeMillis_ = j;
    }

    public final void u(int i) {
        this.bitField0_ |= 131072;
        this.endZoneOffsetSeconds_ = i;
    }

    public final void v(long j) {
        this.bitField0_ |= 128;
        this.startTimeMillis_ = j;
    }

    public final void w(int i) {
        this.bitField0_ |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        this.startZoneOffsetSeconds_ = i;
    }

    public final void x(String str) {
        this.bitField0_ |= 2;
        this.uid_ = str;
    }

    public final void y(long j) {
        this.bitField0_ |= 32;
        this.updateTimeMillis_ = j;
    }
}
