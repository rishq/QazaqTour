package com.alltrails.alltrails.track.util;

import android.location.Location;
import defpackage.abz;
import defpackage.awv;
import defpackage.bfg;
import defpackage.c7e;
import defpackage.cn;
import defpackage.dbr;
import defpackage.dvp;
import defpackage.e6x;
import defpackage.f2w;
import defpackage.f8j;
import defpackage.fq;
import defpackage.hvw;
import defpackage.ii;
import defpackage.iz4;
import defpackage.j8j;
import defpackage.jz4;
import defpackage.k530;
import defpackage.k6e;
import defpackage.kci;
import defpackage.l3a;
import defpackage.lci;
import defpackage.luv;
import defpackage.m6e;
import defpackage.o6e;
import defpackage.ofy;
import defpackage.pfj;
import defpackage.pnw;
import defpackage.q2j;
import defpackage.qnw;
import defpackage.qx3;
import defpackage.r2j;
import defpackage.rj00;
import defpackage.rnw;
import defpackage.rr4;
import defpackage.ruw;
import defpackage.sjk;
import defpackage.t6e;
import defpackage.tfj;
import defpackage.v6e;
import defpackage.xgj;
import defpackage.xme;
import defpackage.xnw;
import defpackage.xvv;
import defpackage.y6g;
import defpackage.y9a;
import defpackage.z6e;
import defpackage.zeg;
import defpackage.znw;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u001eH\u0002¢\u0006\u0004\b\u001c\u0010\u001fJ\u0013\u0010 \u001a\u00020\u001e*\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020#*\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u0018*\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\"2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u0010\u0017J+\u00106\u001a\u00020\t2\u0006\u00105\u001a\u0002042\b\u0010+\u001a\u0004\u0018\u00010\"2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060;2\u0006\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020,H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010B\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u00109J\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u00109J\u001f\u0010G\u001a\u00020F2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010K\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010NR\u0018\u0010+\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010OR\u0016\u0010P\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010S\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010T\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lcom/alltrails/alltrails/track/util/KalmanSmoother;", "Lcom/alltrails/alltrails/track/util/MapSmootherWorker;", "Lofy;", "telemetry", "<init>", "(Lofy;)V", "Landroid/location/Location;", "input", "output", "", "logBadOutput", "(Landroid/location/Location;Landroid/location/Location;)V", "Labz;", "track", "", "systemTime", "updateTimeComponents", "(Labz;J)V", "Llci;", "lineTimedSegment", "updateTimeComponentsForLineTimedSegment", "(Llci;J)V", "buildTrackTimeStatistics", "(Labz;)V", "", "getMetLevel", "()D", "Lv6e;", "toAndroidLocation", "(Lv6e;)Landroid/location/Location;", "Lc7e;", "(Lc7e;)Landroid/location/Location;", "toKalmanLocation", "(Landroid/location/Location;)Lc7e;", "Lqx3;", "Lawv;", "toKalmanSex", "(Lqx3;)Lawv;", "getVerticalAccuracy", "(Landroid/location/Location;)D", "Lznw;", "getSmootherState", "()Lznw;", "userCalorieInfo", "", "activityType", "updateCalorieInformation", "(Lqx3;Ljava/lang/String;)V", "Lcom/alltrails/alltrails/track/util/SegmentSmootherData;", "updateTrackData", "(Labz;)Lcom/alltrails/alltrails/track/util/SegmentSmootherData;", "initializeWithTrackData", "Lrnw;", "smootherConfig", "beginSession", "(Lrnw;Lqx3;Ljava/lang/String;)V", "endSession", "()V", "location", "", "addLocation", "(Landroid/location/Location;)Ljava/util/List;", "getSmootherVersion", "()Ljava/lang/String;", "Lrj00;", "trailSession", "setTrailSession", "(Lrj00;)V", "startAddLocationTrace", "endAddLocationTrace", "", "updateTrackWithSystemTime", "(Labz;J)Z", "Lofy;", "Lxnw;", "smoother", "Lxnw;", "currentVariantKey", "Ljava/lang/String;", "Lqx3;", "isSessionStarted", "Z", "loggedBadSmootherOutput", "loggedTimestampOutOfOrder", "lastOutputTimestamp", "J", "lastRecordedLocation", "Landroid/location/Location;", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class KalmanSmoother implements MapSmootherWorker {
    private static final rnw ImmConfig;
    private static final double LATITUDE_DELTA_LIMIT_DEGREES = 1.0d;
    private static final double LATITUDE_LIMIT = 90.0d;
    private static final double LONGITUDE_DELTA_LIMIT_DEGREES = 1.0d;
    private static final double LONGITUDE_LIMIT = 180.0d;
    private static final double SMOOTHER_TIME_FACTOR = 1000.0d;
    private static final String TAG = "KalmanSmoother";
    private static final long UPDATE_THRESHOLD_MS = 500;
    private String activityType;
    private String currentVariantKey;
    private boolean isSessionStarted;
    private long lastOutputTimestamp;
    private Location lastRecordedLocation;
    private boolean loggedBadSmootherOutput;
    private boolean loggedTimestampOutOfOrder;
    private final xnw smoother;
    private final ofy telemetry;
    private qx3 userCalorieInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final rnw DefaultConfig = new pnw(new k6e(new dbr(), new l3a()));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[qx3.b.values().length];
            try {
                iArr[qx3.b.MALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qx3.b.FEMALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        l3a l3aVar = new l3a();
        List listJ = iz4.j(Double.valueOf(0.001d), Double.valueOf(0.1d), Double.valueOf(20.0d));
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(new fq(((Number) it.next()).doubleValue()));
        }
        ImmConfig = new qnw(new zeg(l3aVar, arrayList));
    }

    public KalmanSmoother(ofy ofyVar) {
        ofyVar.getClass();
        this.telemetry = ofyVar;
        this.smoother = new xnw(DefaultConfig);
        this.currentVariantKey = bfg.CONTROL.getKey();
    }

    private final void buildTrackTimeStatistics(abz track) {
        kci lineTimedGeoStats = track.getLineTimedGeoStats();
        long timeTotal = 0;
        for (lci lciVar : track.getLineTimedSegments()) {
            if (lciVar.getLineTimedGeoStats() == null) {
                lciVar.setLineTimedGeoStats(new kci());
            }
            timeTotal += lciVar.getLineTimedGeoStats().getTimeTotal();
            if (lineTimedGeoStats.getTimeStart() == 0) {
                lineTimedGeoStats.setTimeStart(lciVar.getLineTimedGeoStats().getTimeStart());
            }
            lineTimedGeoStats.setTimeEnd(Math.max(lineTimedGeoStats.getTimeEnd(), lciVar.getLineTimedGeoStats().getTimeEnd()));
        }
        lineTimedGeoStats.setTimeTotal(timeTotal);
    }

    private final double getMetLevel() {
        Object next;
        String str = this.activityType;
        if (str == null) {
            return ii.a(cn.Hiking).a;
        }
        cn.Companion.getClass();
        Iterator<E> it = cn.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((cn) next).getServerValue(), str));
        cn cnVar = (cn) next;
        if (cnVar == null) {
            cnVar = cn.Hiking;
        }
        return ii.a(cnVar).a;
    }

    private final double getVerticalAccuracy(Location location) {
        double verticalAccuracyMeters = location.getVerticalAccuracyMeters();
        return verticalAccuracyMeters > 0.0d ? verticalAccuracyMeters : location.getAccuracy();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    private final void logBadOutput(Location input, Location output) {
        pfj pfjVar;
        Object obj;
        pfj pfjVar2 = pfj.a;
        if (this.loggedBadSmootherOutput) {
            pfjVar = pfjVar2;
            obj = "lastOutputTime";
        } else {
            boolean z = Math.abs(output.getLatitude()) <= 90.0d;
            boolean z2 = Math.abs(output.getLongitude()) <= 180.0d;
            Location location = this.lastRecordedLocation;
            double dAbs = location != null ? Math.abs(location.getLatitude() - output.getLatitude()) : 0.0d;
            boolean z3 = dAbs <= 1.0d;
            Location location2 = this.lastRecordedLocation;
            double dAbs2 = location2 != null ? Math.abs(location2.getLongitude() - output.getLongitude()) : 0.0d;
            boolean z4 = dAbs2 <= 1.0d;
            if (z && z2 && z3 && z4) {
                pfjVar = pfjVar2;
                obj = "lastOutputTime";
            } else {
                double latitude = output.getLatitude();
                double longitude = output.getLongitude();
                double altitude = output.getAltitude();
                StringBuilder sbT = rr4.t("outLat: ", latitude, " | outLon: ");
                sbT.append(longitude);
                sbT.append(" | outElv: ");
                sbT.append(altitude);
                Pair pair = new Pair("outputLatLngElv", sbT.toString());
                Pair pair2 = new Pair("outputAccuracy", "outAccuracy: " + output.getAccuracy() + " | outVerticalAccuracy: " + output.getVerticalAccuracyMeters());
                Pair pair3 = new Pair("outputTime", Long.valueOf(output.getTime()));
                double latitude2 = input.getLatitude();
                double longitude2 = input.getLongitude();
                pfjVar = pfjVar2;
                double altitude2 = input.getAltitude();
                StringBuilder sbT2 = rr4.t("inLat: ", latitude2, " | inLon: ");
                sbT2.append(longitude2);
                sbT2.append(" | inElv: ");
                sbT2.append(altitude2);
                obj = "lastOutputTime";
                tfj.k(this.telemetry.a(), TAG, "Unexpected output from Kalman smoother", null, sjk.e(pair, pair2, pair3, new Pair("inputLatLngElv", sbT2.toString()), new Pair("inputAccuracy", "inAccuracy: " + input.getAccuracy() + " | inVerticalAccuracy: " + input.getVerticalAccuracyMeters()), new Pair("inputTime", Long.valueOf(input.getTime())), new Pair(obj, Long.valueOf(this.lastOutputTimestamp)), new Pair("latDelta", String.valueOf(dAbs)), new Pair("lonDelta", String.valueOf(dAbs2))), luv.b(pfjVar), 4);
                this.loggedBadSmootherOutput = true;
            }
        }
        if (this.loggedTimestampOutOfOrder || output.getTime() >= this.lastOutputTimestamp) {
            return;
        }
        tfj.k(this.telemetry.a(), TAG, "Unexpected timestamp output from Kalman smoother", null, sjk.e(new Pair("outputTime", Long.valueOf(output.getTime())), new Pair(obj, Long.valueOf(this.lastOutputTimestamp)), new Pair("inputTime", Long.valueOf(input.getTime()))), luv.b(pfjVar), 4);
        this.loggedTimestampOutOfOrder = true;
    }

    private final Location toAndroidLocation(c7e c7eVar) {
        Location location = new Location((String) null);
        location.setLatitude(c7eVar.a.a());
        f8j f8jVar = c7eVar.a;
        location.setLongitude(f8jVar.d());
        location.setAltitude(f8jVar.f());
        location.setTime((long) (c7eVar.b * SMOOTHER_TIME_FACTOR));
        location.setAccuracy((float) c7eVar.c);
        location.setVerticalAccuracyMeters((float) c7eVar.d);
        Double d = c7eVar.e;
        location.setSpeed(d != null ? (float) d.doubleValue() : 0.0f);
        Double d2 = c7eVar.f;
        location.setSpeedAccuracyMetersPerSecond(d2 != null ? (float) d2.doubleValue() : 0.0f);
        Double d3 = c7eVar.g;
        location.setBearing(d3 != null ? (float) d3.doubleValue() : 0.0f);
        Double d4 = c7eVar.h;
        location.setBearingAccuracyDegrees(d4 != null ? (float) d4.doubleValue() : 0.0f);
        return location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Location toAndroidLocation$lambda$0(v6e v6eVar, j8j j8jVar) {
        Location location = new Location((String) null);
        location.setLatitude(j8jVar.a);
        location.setLongitude(j8jVar.b);
        location.setAltitude(j8jVar.c);
        location.setTime((long) (v6eVar.b() * SMOOTHER_TIME_FACTOR));
        location.setAccuracy((float) v6eVar.c().c);
        location.setVerticalAccuracyMeters((float) v6eVar.c().d);
        Double d = v6eVar.c().e;
        location.setSpeed(d != null ? (float) d.doubleValue() : 0.0f);
        Double d2 = v6eVar.c().f;
        location.setSpeedAccuracyMetersPerSecond(d2 != null ? (float) d2.doubleValue() : 0.0f);
        Double d3 = v6eVar.c().g;
        location.setBearing(d3 != null ? (float) d3.doubleValue() : 0.0f);
        Double d4 = v6eVar.c().h;
        location.setBearingAccuracyDegrees(d4 != null ? (float) d4.doubleValue() : 0.0f);
        return location;
    }

    private final c7e toKalmanLocation(Location location) {
        return new c7e(new j8j(location.getLatitude(), location.getLongitude(), location.getAltitude()), location.getTime() / SMOOTHER_TIME_FACTOR, location.getAccuracy(), getVerticalAccuracy(location), location.hasSpeed() ? Double.valueOf(location.getSpeed()) : null, location.hasSpeedAccuracy() ? Double.valueOf(location.getSpeedAccuracyMetersPerSecond()) : null, location.hasBearing() ? Double.valueOf(location.getBearing()) : null, location.hasBearingAccuracy() ? Double.valueOf(location.getBearingAccuracyDegrees()) : null);
    }

    private final awv toKalmanSex(qx3 qx3Var) {
        qx3.b sexEnum = qx3Var != null ? qx3Var.getSexEnum() : null;
        int i = sexEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sexEnum.ordinal()];
        if (i != 1) {
            return i != 2 ? awv.UNDEFINED : awv.FEMALE;
        }
        return awv.MALE;
    }

    private final void updateTimeComponents(abz track, long systemTime) {
        int size = track.getLineTimedSegments().size() - 1;
        if (size >= 0) {
            lci lciVar = track.getLineTimedSegments().get(size);
            lciVar.getClass();
            updateTimeComponentsForLineTimedSegment(lciVar, systemTime);
        }
        buildTrackTimeStatistics(track);
    }

    private final void updateTimeComponentsForLineTimedSegment(lci lineTimedSegment, long systemTime) {
        kci lineTimedGeoStats = lineTimedSegment.getLineTimedGeoStats();
        if (lineTimedGeoStats == null) {
            lineTimedGeoStats = new kci();
            lineTimedSegment.setLineTimedGeoStats(lineTimedGeoStats);
        }
        if (lineTimedGeoStats.getTimeStart() == 0) {
            lineTimedGeoStats.setTimeStart(systemTime);
        }
        if (systemTime > lineTimedGeoStats.getTimeEnd()) {
            lineTimedGeoStats.setTimeEnd(systemTime);
        }
        lineTimedGeoStats.setTimeTotal(((lineTimedGeoStats.getTimeEnd() - lineTimedGeoStats.getTimeStart()) - lineTimedGeoStats.getPauseOffset()) / 1000);
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public List<Location> addLocation(Location location) {
        location.getClass();
        tfj.b(this.telemetry.a(), TAG, "addLocation - " + location, null, 12);
        if (!this.isSessionStarted) {
            tfj.b(this.telemetry.a(), TAG, "Attempting filter location before session started", null, 12);
            return y9a.b;
        }
        try {
            List listB = this.smoother.b(toKalmanLocation(location));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (!(((v6e) obj) instanceof t6e)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Location androidLocation = toAndroidLocation((v6e) it.next());
                logBadOutput(location, androidLocation);
                this.lastOutputTimestamp = androidLocation.getTime();
                arrayList2.add(androidLocation);
            }
            this.lastRecordedLocation = (Location) CollectionsKt.f0(arrayList2);
            return arrayList2;
        } catch (Exception e) {
            tfj.k(this.telemetry.a(), TAG, "Exception processing location in Kalman filter", e, null, luv.b(pfj.a), 8);
            return y9a.b;
        }
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void beginSession(rnw smootherConfig, qx3 userCalorieInfo, String activityType) {
        String key;
        z6e z6eVar;
        smootherConfig.getClass();
        if (this.isSessionStarted) {
            endSession();
            tfj.b(this.telemetry.a(), TAG, "Session already started, ending previous session", null, 12);
        }
        this.telemetry.f(KalmanSmootherTraces.SessionTrace);
        xnw xnwVar = this.smoother;
        xnwVar.getClass();
        e6x e6xVar = xnwVar.b;
        if (e6xVar.getValue() != null) {
            xgj xgjVar = xnwVar.i;
            boolean z = smootherConfig instanceof pnw;
            if (!z && !(smootherConfig instanceof qnw)) {
                k530.a();
                return;
            }
            String strA = xgjVar.a();
            xvv xvvVar = xvv.Info;
            if (xgjVar.a.a().compareTo(xvvVar) <= 0) {
                xgjVar.b(xvvVar, strA, "Resetting smoother session with new configuration. Using trail context: true");
            }
            e6xVar.l(null);
            xnwVar.g = null;
            xnwVar.a = smootherConfig;
            if (z) {
                z6eVar = new z6e(((pnw) smootherConfig).a);
            } else {
                if (!(smootherConfig instanceof qnw)) {
                    k530.a();
                    return;
                }
                z6eVar = null;
            }
            xnwVar.d = z6eVar;
            f2w f2wVarQ = q2j.Q(smootherConfig);
            xnwVar.e = f2wVarQ;
            rj00 rj00Var = xnwVar.h;
            if (f2wVarQ != null) {
                ((y6g) f2wVarQ.e).c(rj00Var != null ? r2j.F(rj00Var) : null);
            } else {
                xnwVar.f(rj00Var != null ? rj00Var.a : null);
            }
        }
        this.activityType = activityType;
        this.userCalorieInfo = userCalorieInfo;
        if (smootherConfig instanceof pnw) {
            key = bfg.CONTROL.getKey();
        } else {
            if (!(smootherConfig instanceof qnw)) {
                k530.a();
                return;
            }
            key = bfg.IMM_KALMAN_FILTER.getKey();
        }
        this.currentVariantKey = key;
        this.isSessionStarted = true;
        tfj.b(this.telemetry.a(), TAG, "beginSession", null, 12);
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void endAddLocationTrace() {
        KalmanSmootherTraces kalmanSmootherTraces = KalmanSmootherTraces.SessionTrace;
        this.telemetry.o().y(kalmanSmootherTraces, new ruw("add_location", kalmanSmootherTraces.asSpanRoot()), new hvw("AddLocation"));
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void endSession() {
        znw znwVar = (znw) this.smoother.c.getValue();
        if (znwVar != null) {
            List listJ = iz4.j(new dvp(KalmanSmootherTraces.Attributes.TotalAcceptedPoints, Integer.valueOf(znwVar.m)), new dvp(KalmanSmootherTraces.Attributes.TotalRejectedPoints, Integer.valueOf(znwVar.n)), new dvp(KalmanSmootherTraces.Attributes.TotalOutOfOrderRejections, Integer.valueOf(znwVar.o)), new dvp(KalmanSmootherTraces.Attributes.TotalDistanceThresholdRejections, Integer.valueOf(znwVar.p)), new dvp(KalmanSmootherTraces.Attributes.TotalInvalidAccuracyRejections, Integer.valueOf(znwVar.q)));
            ofy ofyVar = this.telemetry;
            KalmanSmootherTraces kalmanSmootherTraces = KalmanSmootherTraces.SessionTrace;
            ofyVar.k(listJ, kalmanSmootherTraces);
            this.telemetry.c(kalmanSmootherTraces);
        }
        this.isSessionStarted = false;
        tfj.b(this.telemetry.a(), TAG, "endSession", null, 12);
    }

    public final znw getSmootherState() {
        return (znw) this.smoother.c.getValue();
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    /* JADX INFO: renamed from: getSmootherVersion, reason: from getter */
    public String getCurrentVariantKey() {
        return this.currentVariantKey;
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void initializeWithTrackData(abz track) {
        track.getClass();
        kci lineTimedGeoStats = track.getLineTimedGeoStats();
        if (lineTimedGeoStats == null) {
            lineTimedGeoStats = new kci();
            track.setLineTimedGeoStats(lineTimedGeoStats);
        }
        lineTimedGeoStats.setDistanceTotal(0.0d);
        lineTimedGeoStats.setTimeMoving(0L);
        lineTimedGeoStats.setElevationGain(0L);
        lineTimedGeoStats.setElevationGainLegacy(0L);
        lineTimedGeoStats.setElevationLoss(0L);
        lineTimedGeoStats.setCalories(0.0d);
        Iterator<lci> it = track.getLineTimedSegments().iterator();
        while (it.hasNext()) {
            kci lineTimedGeoStats2 = it.next().getLineTimedGeoStats();
            if (lineTimedGeoStats2 != null) {
                lineTimedGeoStats.setDistanceTotal(lineTimedGeoStats2.getDistanceTotal() + lineTimedGeoStats.getDistanceTotal());
                lineTimedGeoStats.setTimeMoving(lineTimedGeoStats2.getTimeMoving() + lineTimedGeoStats.getTimeMoving());
                lineTimedGeoStats.setElevationGain(lineTimedGeoStats2.getElevationGain() + lineTimedGeoStats.getElevationGain());
                lineTimedGeoStats.setElevationGainLegacy(lineTimedGeoStats2.getElevationGainLegacy() + lineTimedGeoStats.getElevationGainLegacy());
                lineTimedGeoStats.setElevationLoss(lineTimedGeoStats2.getElevationLoss() + lineTimedGeoStats.getElevationLoss());
                lineTimedGeoStats.setTimeEnd(Math.max(lineTimedGeoStats.getTimeEnd(), lineTimedGeoStats2.getTimeEnd()));
                lineTimedGeoStats.setTimeStart(Math.max(lineTimedGeoStats.getTimeStart(), lineTimedGeoStats2.getTimeStart()));
                lineTimedGeoStats.setElevationMin(Math.min(lineTimedGeoStats2.getElevationMin(), lineTimedGeoStats.getElevationMin()));
                lineTimedGeoStats.setElevationMax(Math.max(lineTimedGeoStats2.getElevationMax(), lineTimedGeoStats.getElevationMax()));
                lineTimedGeoStats.setCalories(lineTimedGeoStats2.getCalories() + lineTimedGeoStats.getCalories());
            }
        }
        if (lineTimedGeoStats.getTimeMoving() > 0) {
            lineTimedGeoStats.setSpeedAverage(lineTimedGeoStats.getDistanceTotal() / lineTimedGeoStats.getTimeMoving());
        } else {
            lineTimedGeoStats.setSpeedAverage(0.0d);
        }
        tfj.b(this.telemetry.a(), TAG, "initializeWithTrackData - Track stats " + lineTimedGeoStats, null, 12);
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void setTrailSession(rj00 trailSession) {
        xme xmeVar;
        xnw xnwVar = this.smoother;
        xnwVar.h = trailSession;
        f2w f2wVar = xnwVar.e;
        if (f2wVar != null) {
            ((y6g) f2wVar.e).c(trailSession != null ? r2j.F(trailSession) : null);
        } else {
            xnwVar.f(trailSession != null ? trailSession.a : null);
            if (trailSession != null) {
                xmeVar = new xme();
                xmeVar.b = trailSession;
                HashSet hashSet = new HashSet();
                xmeVar.c = hashSet;
                xmeVar.d = new HashSet();
                hashSet.addAll(trailSession.b.a);
            } else {
                xmeVar = null;
            }
            xnwVar.f = xmeVar;
        }
        tfj.b(this.telemetry.a(), TAG, "setTrailSession", null, 12);
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void startAddLocationTrace() {
        KalmanSmootherTraces kalmanSmootherTraces = KalmanSmootherTraces.SessionTrace;
        this.telemetry.o().n(kalmanSmootherTraces, new ruw("add_location", kalmanSmootherTraces.asSpanRoot()), new hvw("AddLocation"));
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public void updateCalorieInformation(qx3 userCalorieInfo, String activityType) {
        this.activityType = activityType;
        this.userCalorieInfo = userCalorieInfo;
        tfj.b(this.telemetry.a(), TAG, "updateCalorieInformation", null, 12);
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public SegmentSmootherData updateTrackData(abz track) {
        track.getClass();
        try {
            znw znwVar = (znw) this.smoother.c.getValue();
            if (znwVar != null) {
                double d = znwVar.h;
                double d2 = znwVar.k;
                if (!(znwVar.c instanceof t6e)) {
                    SegmentSmootherData segmentSmootherData = new SegmentSmootherData();
                    segmentSmootherData.hasTime = true;
                    segmentSmootherData.timeElapsed = znwVar.b.b() - znwVar.a.b();
                    segmentSmootherData.timeMoving = d2;
                    segmentSmootherData.distance = d;
                    segmentSmootherData.speedMax = znwVar.j;
                    segmentSmootherData.speedLast = znwVar.i;
                    segmentSmootherData.elevationMin = znwVar.e;
                    segmentSmootherData.elevationMax = znwVar.d;
                    segmentSmootherData.elevationGain = znwVar.f;
                    segmentSmootherData.elevationLoss = znwVar.g;
                    xnw xnwVar = this.smoother;
                    awv kalmanSex = toKalmanSex(this.userCalorieInfo);
                    qx3 qx3Var = this.userCalorieInfo;
                    Double age = qx3Var != null ? qx3Var.getAge() : null;
                    qx3 qx3Var2 = this.userCalorieInfo;
                    Double weightDoubleKG = qx3Var2 != null ? qx3Var2.getWeightDoubleKG() : null;
                    qx3 qx3Var3 = this.userCalorieInfo;
                    segmentSmootherData.calories = xnwVar.a(kalmanSex, age, weightDoubleKG, qx3Var3 != null ? qx3Var3.getHeightDoubleCM() : null, Double.valueOf(getMetLevel()));
                    segmentSmootherData.points = znwVar.m;
                    tfj.b(this.telemetry.a(), TAG, "segmentSmootherData - " + segmentSmootherData, null, 12);
                    kci lineTimedGeoStats = track.getLineTimedSegments().get(track.getLineTimedSegments().size() - 1).getLineTimedGeoStats();
                    double d3 = segmentSmootherData.elevationGain;
                    lineTimedGeoStats.setTimeMoving((long) segmentSmootherData.timeMoving);
                    lineTimedGeoStats.setDistanceTotal(segmentSmootherData.distance);
                    double d4 = 0.0d;
                    if (d2 != 0.0d) {
                        d4 = d / d2;
                    }
                    lineTimedGeoStats.setSpeedAverage(d4);
                    lineTimedGeoStats.setElevationMin((long) segmentSmootherData.elevationMin);
                    lineTimedGeoStats.setElevationMax((long) segmentSmootherData.elevationMax);
                    long j = (long) d3;
                    lineTimedGeoStats.setElevationGain(j);
                    lineTimedGeoStats.setElevationGainLegacy(j);
                    lineTimedGeoStats.setElevationLoss((long) segmentSmootherData.elevationLoss);
                    lineTimedGeoStats.setCalories(segmentSmootherData.calories);
                    tfj.b(this.telemetry.a(), TAG, "updateTrackData - " + lineTimedGeoStats, null, 12);
                    initializeWithTrackData(track);
                    return segmentSmootherData;
                }
            }
            return null;
        } catch (Exception e) {
            tfj.k(this.telemetry.a(), TAG, "Exception retrieving segment data", e, null, null, 24);
            return null;
        }
    }

    @Override // com.alltrails.alltrails.track.util.MapSmootherWorker
    public boolean updateTrackWithSystemTime(abz track, long systemTime) {
        track.getClass();
        tfj.b(this.telemetry.a(), TAG, "updateTrackWithSystemTime", null, 12);
        if (systemTime - track.getLineTimedGeoStats().getTimeEnd() <= UPDATE_THRESHOLD_MS) {
            return false;
        }
        updateTimeComponents(track, systemTime);
        return true;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/alltrails/alltrails/track/util/KalmanSmoother$Companion;", "", "<init>", "()V", "Lrnw;", "DefaultConfig", "Lrnw;", "getDefaultConfig", "()Lrnw;", "ImmConfig", "getImmConfig", "", "TAG", "Ljava/lang/String;", "", "SMOOTHER_TIME_FACTOR", "D", "LATITUDE_LIMIT", "LONGITUDE_LIMIT", "", "UPDATE_THRESHOLD_MS", "J", "LATITUDE_DELTA_LIMIT_DEGREES", "LONGITUDE_DELTA_LIMIT_DEGREES", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final rnw getDefaultConfig() {
            return KalmanSmoother.DefaultConfig;
        }

        public final rnw getImmConfig() {
            return KalmanSmoother.ImmConfig;
        }

        private Companion() {
        }
    }

    private final Location toAndroidLocation(v6e v6eVar) {
        if (v6eVar != null) {
            if (v6eVar instanceof m6e) {
                return toAndroidLocation$lambda$0(v6eVar, ((m6e) v6eVar).b);
            }
            if (v6eVar instanceof o6e) {
                return toAndroidLocation$lambda$0(v6eVar, ((o6e) v6eVar).b);
            }
            if (v6eVar instanceof t6e) {
                return toAndroidLocation(((t6e) v6eVar).c());
            }
        }
        k530.a();
        return null;
    }
}
