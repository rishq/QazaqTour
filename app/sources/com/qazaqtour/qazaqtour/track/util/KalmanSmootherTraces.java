package com.qazaqtour.qazaqtour.track.util;

import defpackage.eaz;
import defpackage.ln1;
import defpackage.luv;
import defpackage.nfy;
import defpackage.ofy;
import defpackage.rr4;
import defpackage.ruw;
import defpackage.ss4;
import defpackage.wra;
import defpackage.wu9;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/KalmanSmootherTraces;", "Leaz;", "", "<init>", "(Ljava/lang/String;I)V", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "", "Lnfy;", "targets", "Ljava/util/Set;", "getTargets", "()Ljava/util/Set;", "setTargets", "(Ljava/util/Set;)V", "Attributes", "Mark", "SessionTrace", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum KalmanSmootherTraces implements eaz {
    SessionTrace;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final String id = rr4.l("KalmanSmoother.", name());
    private Set<? extends nfy> targets = luv.b(ss4.x);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\n"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/KalmanSmootherTraces$Attributes;", "", "<init>", "()V", "TotalAcceptedPoints", "", "TotalRejectedPoints", "TotalOutOfOrderRejections", "TotalDistanceThresholdRejections", "TotalInvalidAccuracyRejections", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Attributes {
        public static final int $stable = 0;
        public static final Attributes INSTANCE = new Attributes();
        public static final String TotalAcceptedPoints = "total_accepted_points";
        public static final String TotalDistanceThresholdRejections = "total_distance_threshold_rejections";
        public static final String TotalInvalidAccuracyRejections = "total_invalid_accuracy_rejections";
        public static final String TotalOutOfOrderRejections = "total_out_of_order_rejections";
        public static final String TotalRejectedPoints = "total_rejected_points";

        private Attributes() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0007\u0012\b\b\b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/track/util/KalmanSmootherTraces$Mark;", "", "<init>", "()V", "AddLocation", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Mark {
        public static final int $stable = 0;
        public static final String AddLocation = "add_location";
        public static final Mark INSTANCE = new Mark();

        private Mark() {
        }
    }

    KalmanSmootherTraces() {
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ ruw asSpanRoot() {
        return super.asSpanRoot();
    }

    @Override // defpackage.eaz
    /* JADX INFO: renamed from: getExpectedDuration-FghU774 */
    public /* bridge */ /* synthetic */ wu9 mo13getExpectedDurationFghU774() {
        return null;
    }

    @Override // defpackage.eaz
    public String getId() {
        return this.id;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ int getInstance() {
        return 0;
    }

    @Override // defpackage.eaz
    public Set<nfy> getTargets() {
        return this.targets;
    }

    public void setTargets(Set<? extends nfy> set) {
        set.getClass();
        this.targets = set;
    }

    @Override // defpackage.eaz
    public /* bridge */ /* synthetic */ void startWith(ofy ofyVar, Function1 function1) throws Exception {
        super.startWith(ofyVar, function1);
    }
}
