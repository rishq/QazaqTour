package com.qazaqtour.qazaqtour.track.util;

import android.location.Location;
import defpackage.abz;
import defpackage.qx3;
import defpackage.rj00;
import defpackage.rnw;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001(J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H&¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\u0006H&¢\u0006\u0004\b'\u0010\u001a¨\u0006)À\u0006\u0003"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/MapSmootherWorker;", "", "Lqx3;", "userCalorieInfo", "", "activityType", "", "updateCalorieInformation", "(Lqx3;Ljava/lang/String;)V", "Labz;", "track", "Lcom/qazaqtour/qazaqtour/track/util/SegmentSmootherData;", "updateTrackData", "(Labz;)Lcom/qazaqtour/qazaqtour/track/util/SegmentSmootherData;", "initializeWithTrackData", "(Labz;)V", "", "systemTime", "", "updateTrackWithSystemTime", "(Labz;J)Z", "Lrnw;", "smootherConfig", "beginSession", "(Lrnw;Lqx3;Ljava/lang/String;)V", "endSession", "()V", "Landroid/location/Location;", "location", "", "addLocation", "(Landroid/location/Location;)Ljava/util/List;", "getSmootherVersion", "()Ljava/lang/String;", "Lrj00;", "trailSession", "setTrailSession", "(Lrj00;)V", "startAddLocationTrace", "endAddLocationTrace", "Sex", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface MapSmootherWorker {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/MapSmootherWorker$Sex;", "", "<init>", "()V", "SEX_UNDEFINED", "", "getSEX_UNDEFINED", "()I", "SEX_MALE", "getSEX_MALE", "SEX_FEMALE", "getSEX_FEMALE", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Sex {
        public static final Sex INSTANCE = new Sex();

        private Sex() {
        }

        public final int getSEX_FEMALE() {
            return qx3.b.FEMALE.ordinal();
        }

        public final int getSEX_MALE() {
            return qx3.b.MALE.ordinal();
        }

        public final int getSEX_UNDEFINED() {
            return qx3.b.UNSPECIFIED.ordinal();
        }
    }

    List<Location> addLocation(Location location);

    void beginSession(rnw smootherConfig, qx3 userCalorieInfo, String activityType);

    void endAddLocationTrace();

    void endSession();

    String getSmootherVersion();

    void initializeWithTrackData(abz track);

    void setTrailSession(rj00 trailSession);

    void startAddLocationTrace();

    void updateCalorieInformation(qx3 userCalorieInfo, String activityType);

    SegmentSmootherData updateTrackData(abz track);

    boolean updateTrackWithSystemTime(abz track, long systemTime);
}
