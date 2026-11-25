package com.alltrails.alltrails.track.util;

import defpackage.aaa;
import defpackage.abz;
import defpackage.anc;
import defpackage.b40;
import defpackage.bci;
import defpackage.bf20;
import defpackage.cuq;
import defpackage.ddw;
import defpackage.egd;
import defpackage.f6j;
import defpackage.ff20;
import defpackage.fg9;
import defpackage.fpr;
import defpackage.gf20;
import defpackage.gvp;
import defpackage.hf20;
import defpackage.hug;
import defpackage.hvp;
import defpackage.hvw;
import defpackage.if20;
import defpackage.iz4;
import defpackage.jg3;
import defpackage.jz4;
import defpackage.k530;
import defpackage.l3j;
import defpackage.lbz;
import defpackage.lci;
import defpackage.lgj;
import defpackage.n8k;
import defpackage.oug;
import defpackage.phd;
import defpackage.qew;
import defpackage.qfj;
import defpackage.rew;
import defpackage.rr4;
import defpackage.ruw;
import defpackage.tbz;
import defpackage.v93;
import defpackage.vew;
import defpackage.vtq;
import defpackage.w5i;
import defpackage.xwt;
import defpackage.y;
import defpackage.y9a;
import defpackage.ykg;
import defpackage.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0004XYZWB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\u0004J\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010\u0004J3\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0)2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020*2\u0006\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020*H\u0002¢\u0006\u0004\b/\u00100JC\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0)2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0)2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b/\u00101J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020302H\u0016¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\b\u0012\u0004\u0012\u00020\u001b02¢\u0006\u0004\b6\u00105J3\u0010;\u001a\u00020\u001e2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b;\u0010<J'\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0?2\b\u0010=\u001a\u0004\u0018\u00010\u00102\u0006\u0010>\u001a\u00020\u001bH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u001b¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u0002030D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u00109\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010NR\u0016\u0010:\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010NR\"\u0010Q\u001a\u0010\u0012\f\u0012\n P*\u0004\u0018\u00010\u001b0\u001b0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010MR\u0016\u0010V\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010M¨\u0006["}, d2 = {"Lcom/alltrails/alltrails/track/util/MapVerifier;", "Ltbz;", "Lcom/alltrails/alltrails/track/util/MapLoader;", "<init>", "()V", "", "focusedSegmentIndex", "", "Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "verifierPointsForLoadedMap", "(Ljava/lang/Integer;)[Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "", "Lxwt;", "routes", "loadVerifierPointsFromRoutes", "(Ljava/util/List;)Ljava/util/List;", "Labz;", "tracks", "", "loadVerifierPointsFromTracks", "Lvtq;", "polyline", "segmentId", "toVerifierPoints", "(Lvtq;I)Ljava/util/List;", "Lbf20$c;", "verifierSegments", "", "isVerified", "percentVerified", "", "emitVerifiedMap", "(Ljava/util/List;ZI)V", "updateVerifierState", "constructVerifierSegments", "([Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;)Ljava/util/List;", "clearTrackState", "showVerifiedNotification", "Llci;", "segment", "lastPoint", "Lkotlin/Pair;", "Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierAddPointResult;", "verifyPoints", "(Llci;II)Lkotlin/Pair;", "accumulator", "value", "reduceVerifierAddPointResults", "(Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierAddPointResult;Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierAddPointResult;)Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierAddPointResult;", "(Lkotlin/Pair;Lkotlin/Pair;)Lkotlin/Pair;", "Legd;", "Lbf20;", "getVerifiedMapFlowable", "()Legd;", "getVerificationNotificationProcessor", "Lb40;", b40.PRESENTATION_TYPE_MAP, "mapIsVerifiable", "mapIsFollowable", "loadMap", "(Lb40;ZZLjava/lang/Integer;)V", "updatedTrack", "isReload", "Lddw;", "onTrackUpdated", "(Labz;Z)Lddw;", "getTrailSessionIsVerifiedComplete", "()Z", "Lv93;", "verifiedMapProcessor", "Lv93;", "loadedMap", "Lb40;", "Lw5i;", "smoother", "Lw5i;", "verifierSession", "I", "Z", "Lfpr;", "kotlin.jvm.PlatformType", "verificationNotificationProcessor", "Lfpr;", "lastVerifiedMap", "Lbf20;", "lastSegmentVerified", "lastPointVerified", "Companion", "VerifierPoint", "VerifierStats", "VerifierAddPointResult", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapVerifier implements tbz, MapLoader {
    private static final String TAG = "MapVerifier";
    private int lastPointVerified;
    private int lastSegmentVerified;
    private bf20 lastVerifiedMap;
    private b40 loadedMap;
    private boolean mapIsFollowable;
    private boolean mapIsVerifiable;
    private w5i smoother;
    private final fpr verificationNotificationProcessor;
    private final v93 verifiedMapProcessor;
    private int verifierSession;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tÊ\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierAddPointResult;", "", "<init>", "()V", "isOffTrack", "", "isOffTrack$app", "()Z", "setOffTrack$app", "(Z)V", "isOffTrackValid", "isOffTrackValid$app", "setOffTrackValid$app", "didVerifyPoint", "getDidVerifyPoint$app", "setDidVerifyPoint$app", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class VerifierAddPointResult {
        public static final int $stable = 8;
        private boolean didVerifyPoint;
        private boolean isOffTrack;
        private boolean isOffTrackValid = true;

        /* JADX INFO: renamed from: getDidVerifyPoint$app, reason: from getter */
        public final boolean getDidVerifyPoint() {
            return this.didVerifyPoint;
        }

        /* JADX INFO: renamed from: isOffTrack$app, reason: from getter */
        public final boolean getIsOffTrack() {
            return this.isOffTrack;
        }

        /* JADX INFO: renamed from: isOffTrackValid$app, reason: from getter */
        public final boolean getIsOffTrackValid() {
            return this.isOffTrackValid;
        }

        public final void setDidVerifyPoint$app(boolean z) {
            this.didVerifyPoint = z;
        }

        public final void setOffTrack$app(boolean z) {
            this.isOffTrack = z;
        }

        public final void setOffTrackValid$app(boolean z) {
            this.isOffTrackValid = z;
        }

        public String toString() {
            boolean z = this.didVerifyPoint;
            boolean z2 = this.isOffTrack;
            boolean z3 = this.isOffTrackValid;
            StringBuilder sbE = phd.e("didVerifyPoint: ", z, " - isOffTrack: ", z2, " - isOffTrackValid: ");
            sbE.append(z3);
            return sbE.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "", "<init>", "()V", "latitude", "", "getLatitude$app", "()D", "setLatitude$app", "(D)V", "longitude", "getLongitude$app", "setLongitude$app", "elevation", "getElevation$app", "setElevation$app", "seg_id", "", "getSeg_id$app", "()I", "setSeg_id$app", "(I)V", "is_verified", "", "is_verified$app", "()Z", "set_verified$app", "(Z)V", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class VerifierPoint {
        public static final int $stable = 8;
        private double elevation;
        private boolean is_verified;
        private double latitude;
        private double longitude;
        private int seg_id;

        /* JADX INFO: renamed from: getElevation$app, reason: from getter */
        public final double getElevation() {
            return this.elevation;
        }

        /* JADX INFO: renamed from: getLatitude$app, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: getLongitude$app, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: getSeg_id$app, reason: from getter */
        public final int getSeg_id() {
            return this.seg_id;
        }

        /* JADX INFO: renamed from: is_verified$app, reason: from getter */
        public final boolean getIs_verified() {
            return this.is_verified;
        }

        public final void setElevation$app(double d) {
            this.elevation = d;
        }

        public final void setLatitude$app(double d) {
            this.latitude = d;
        }

        public final void setLongitude$app(double d) {
            this.longitude = d;
        }

        public final void setSeg_id$app(int i) {
            this.seg_id = i;
        }

        public final void set_verified$app(boolean z) {
            this.is_verified = z;
        }

        public String toString() {
            int i = this.seg_id;
            double d = this.latitude;
            double d2 = this.longitude;
            double d3 = this.elevation;
            boolean z = this.is_verified;
            StringBuilder sb = new StringBuilder("[");
            sb.append(i);
            sb.append("] - ");
            sb.append(d);
            jg3.o(sb, ", ", d2, " @ ");
            sb.append(d3);
            sb.append(" - ");
            sb.append(z);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001a"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierStats;", "", "<init>", "()V", "verifierPoints", "", "Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "getVerifierPoints$app", "()[Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "setVerifierPoints$app", "([Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;)V", "[Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "percentVerified", "", "getPercentVerified$app", "()D", "setPercentVerified$app", "(D)V", "isVerified", "", "isVerified$app", "()Z", "setVerified$app", "(Z)V", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class VerifierStats {
        public static final int $stable = 8;
        private boolean isVerified;
        private double percentVerified;
        private VerifierPoint[] verifierPoints = new VerifierPoint[0];

        /* JADX INFO: renamed from: getPercentVerified$app, reason: from getter */
        public final double getPercentVerified() {
            return this.percentVerified;
        }

        /* JADX INFO: renamed from: getVerifierPoints$app, reason: from getter */
        public final VerifierPoint[] getVerifierPoints() {
            return this.verifierPoints;
        }

        /* JADX INFO: renamed from: isVerified$app, reason: from getter */
        public final boolean getIsVerified() {
            return this.isVerified;
        }

        public final void setPercentVerified$app(double d) {
            this.percentVerified = d;
        }

        public final void setVerified$app(boolean z) {
            this.isVerified = z;
        }

        public final void setVerifierPoints$app(VerifierPoint[] verifierPointArr) {
            verifierPointArr.getClass();
            this.verifierPoints = verifierPointArr;
        }

        public String toString() {
            return "isVerified: " + this.isVerified + " (" + this.percentVerified + ") - " + this.verifierPoints.length + " points";
        }
    }

    public MapVerifier() {
        bf20.a aVar = bf20.Companion;
        this.verifiedMapProcessor = v93.r(aVar.getNONE());
        this.smoother = new w5i();
        this.verifierSession = -1;
        this.verificationNotificationProcessor = new fpr();
        this.lastVerifiedMap = aVar.getNONE();
        this.lastSegmentVerified = -1;
        this.lastPointVerified = -1;
    }

    private final void clearTrackState() {
        this.lastSegmentVerified = -1;
        this.lastPointVerified = -1;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r3v16 */
    private final List<bf20.c> constructVerifierSegments(VerifierPoint[] verifierPointArr) {
        int i;
        long j;
        List<bf20.d> subSegments;
        List<bf20.b> points;
        bf20.d dVar;
        List<bf20.d> subSegments2;
        List<bf20.b> points2;
        List<bf20.d> subSegments3;
        List<bf20.d> subSegments4;
        List<bf20.d> subSegments5;
        List<bf20.b> points3;
        ArrayList arrayList = new ArrayList();
        int length = verifierPointArr.length;
        ?? r3 = 0;
        bf20.d dVar2 = null;
        bf20.c cVar = null;
        long j2 = 0;
        int i2 = 0;
        VerifierPoint verifierPoint = null;
        while (i2 < length) {
            VerifierPoint verifierPoint2 = verifierPointArr[i2];
            int i3 = 1;
            if (verifierPoint == null || verifierPoint.getSeg_id() != verifierPoint2.getSeg_id()) {
                bf20.c cVar2 = new bf20.c(r3, i3, r3);
                arrayList.add(cVar2);
                i = 1;
                dVar2 = new bf20.d(j2, verifierPoint2.getIs_verified(), null, 4, null);
                cVar2.getSubSegments().add(dVar2);
                cVar = cVar2;
                j = j2 + 1;
                verifierPoint = null;
            } else {
                j = j2;
                i = 1;
            }
            if (dVar2 != null && dVar2.isVerified() == verifierPoint2.getIs_verified()) {
                j2 = j;
            } else if (dVar2 == null || (points = dVar2.getPoints()) == null || points.size() != i) {
                long j3 = j + 1;
                bf20.d dVar3 = new bf20.d(j, verifierPoint2.getIs_verified(), null, 4, null);
                if (cVar != null && (subSegments = cVar.getSubSegments()) != null) {
                    subSegments.add(dVar3);
                }
                if (verifierPoint != null) {
                    dVar3.getPoints().add(new bf20.b(verifierPoint.getLatitude(), verifierPoint.getLongitude(), verifierPoint.getElevation()));
                }
                j2 = j3;
                dVar2 = dVar3;
            } else {
                if (cVar != null && (subSegments5 = cVar.getSubSegments()) != null) {
                    subSegments5.remove(dVar2);
                }
                if (((cVar == null || (subSegments4 = cVar.getSubSegments()) == null) ? 0 : subSegments4.size()) > 0) {
                    dVar = (cVar == null || (subSegments3 = cVar.getSubSegments()) == null) ? null : (bf20.d) CollectionsKt.d0(subSegments3);
                } else {
                    long j4 = j + 1;
                    dVar = new bf20.d(j, verifierPoint2.getIs_verified(), null, 4, null);
                    if (cVar != null && (subSegments2 = cVar.getSubSegments()) != null) {
                        subSegments2.add(dVar);
                    }
                    j = j4;
                }
                if (verifierPoint != null && dVar != null && (points2 = dVar.getPoints()) != null) {
                    points2.add(new bf20.b(verifierPoint.getLatitude(), verifierPoint.getLongitude(), verifierPoint.getElevation()));
                }
                dVar2 = dVar;
                j2 = j;
            }
            if (dVar2 != null && (points3 = dVar2.getPoints()) != null) {
                points3.add(new bf20.b(verifierPoint2.getLatitude(), verifierPoint2.getLongitude(), verifierPoint2.getElevation()));
            }
            i2++;
            verifierPoint = verifierPoint2;
            r3 = 0;
        }
        return arrayList;
    }

    private final void emitVerifiedMap(List<bf20.c> verifierSegments, boolean isVerified, int percentVerified) {
        b40 b40Var = this.loadedMap;
        if (b40Var == null) {
            bf20.a aVar = bf20.Companion;
            this.lastVerifiedMap = aVar.getNONE();
            y.a(TAG, "emitVerifiedMap - none");
            this.verifiedMapProcessor.g(aVar.getNONE());
            return;
        }
        bf20 bf20Var = new bf20(b40Var, this.mapIsVerifiable, this.mapIsFollowable, isVerified, verifierSegments, percentVerified);
        this.lastVerifiedMap = bf20Var;
        y.a(TAG, "emitVerifiedMap - " + bf20Var);
        this.verifiedMapProcessor.g(bf20Var);
    }

    private final List<VerifierPoint> loadVerifierPointsFromRoutes(List<? extends xwt> routes) {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        for (Object obj : routes) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                iz4.p();
                throw null;
            }
            List<bci> lineSegments = ((xwt) obj).getLineSegments();
            lineSegments.getClass();
            int i6 = 0;
            for (Object obj2 : lineSegments) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                bci bciVar = (bci) obj2;
                if (i != i4 || i2 != i6) {
                    i3++;
                    i = i4;
                    i2 = i6;
                }
                arrayList.addAll(toVerifierPoints(bciVar.getPolyline(), i3));
                i6 = i7;
            }
            i4 = i5;
        }
        return arrayList;
    }

    private final List<VerifierPoint> loadVerifierPointsFromTracks(List<? extends abz> tracks) {
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        for (Object obj : tracks) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                iz4.p();
                throw null;
            }
            List<lci> lineTimedSegments = ((abz) obj).getLineTimedSegments();
            lineTimedSegments.getClass();
            int i6 = 0;
            for (Object obj2 : lineTimedSegments) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw null;
                }
                lci lciVar = (lci) obj2;
                if (i != i4 || i2 != i6) {
                    i3++;
                    i = i4;
                    i2 = i6;
                }
                arrayList.addAll(toVerifierPoints(lciVar.getPolyline(), i3));
                i6 = i7;
            }
            i4 = i5;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTrackUpdated$lambda$0(MapVerifier mapVerifier, abz abzVar, boolean z, vew vewVar) {
        int iIntValue;
        vewVar.getClass();
        if (mapVerifier.mapIsFollowable || mapVerifier.mapIsVerifiable) {
            try {
                hvp hvpVar = new hvp(TAG, "onTrackUpdated");
                if (abzVar != null) {
                    VerifierAddPointResult verifierAddPointResult = new VerifierAddPointResult();
                    if (mapVerifier.lastSegmentVerified > -1) {
                        List<lci> lineTimedSegments = abzVar.getLineTimedSegments();
                        lineTimedSegments.getClass();
                        int size = lineTimedSegments.size() - 1;
                        int i = mapVerifier.lastSegmentVerified;
                        if (size >= i) {
                            lci lciVar = abzVar.getLineTimedSegments().get(i);
                            lciVar.getClass();
                            Pair<Integer, VerifierAddPointResult> pairVerifyPoints = mapVerifier.verifyPoints(lciVar, i, mapVerifier.lastPointVerified);
                            int iIntValue2 = ((Number) pairVerifyPoints.b).intValue();
                            verifierAddPointResult = (VerifierAddPointResult) pairVerifyPoints.c;
                            mapVerifier.lastSegmentVerified = i;
                            mapVerifier.lastPointVerified = iIntValue2;
                            hvpVar.e("Updated current segment - " + iIntValue2);
                        }
                    }
                    List<lci> lineTimedSegments2 = abzVar.getLineTimedSegments();
                    lineTimedSegments2.getClass();
                    if (lineTimedSegments2.size() - 1 > mapVerifier.lastSegmentVerified) {
                        int i2 = mapVerifier.lastSegmentVerified + 1;
                        int i3 = new IntRange(i2, abzVar.getLineTimedSegments().size() - 1, 1).c;
                        if (i2 <= i3) {
                            while (true) {
                                lci lciVar2 = abzVar.getLineTimedSegments().get(i2);
                                mapVerifier.lastSegmentVerified = i2;
                                List<lbz> trackPointLocationList = lciVar2.getTrackPointLocationList();
                                trackPointLocationList.getClass();
                                if (trackPointLocationList.isEmpty()) {
                                    mapVerifier.lastPointVerified = -1;
                                    iIntValue = -1;
                                } else {
                                    Pair<Integer, VerifierAddPointResult> pairVerifyPoints2 = mapVerifier.verifyPoints(lciVar2, i2, -1);
                                    iIntValue = ((Number) pairVerifyPoints2.b).intValue();
                                    verifierAddPointResult = mapVerifier.reduceVerifierAddPointResults(verifierAddPointResult, (VerifierAddPointResult) pairVerifyPoints2.c);
                                    mapVerifier.lastPointVerified = iIntValue;
                                }
                                hvpVar.e("Updated new segment - " + i2 + " - " + iIntValue);
                                if (i2 == i3) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        hvpVar.e("Updated new segment(s)");
                    }
                    hvpVar.e("Final verifier result - " + verifierAddPointResult);
                    if (verifierAddPointResult.getDidVerifyPoint()) {
                        bf20 bf20Var = mapVerifier.lastVerifiedMap;
                        mapVerifier.updateVerifierState();
                        hvpVar.e("Updated verifier state");
                        if (mapVerifier.mapIsVerifiable && !z && mapVerifier.lastVerifiedMap.getShouldBeVerified() && !bf20Var.isVerified() && mapVerifier.lastVerifiedMap.isVerified()) {
                            mapVerifier.showVerifiedNotification();
                        }
                    }
                }
                hvpVar.b("");
            } catch (Exception e) {
                y.b(TAG, "Error processing track update", e);
            }
        }
        ((qew) vewVar).b(Boolean.TRUE);
    }

    private final Pair<Integer, VerifierAddPointResult> reduceVerifierAddPointResults(Pair<Integer, VerifierAddPointResult> accumulator, Pair<Integer, VerifierAddPointResult> value) {
        return new Pair<>(Integer.valueOf(Math.max(((Number) accumulator.b).intValue(), ((Number) value.b).intValue())), reduceVerifierAddPointResults((VerifierAddPointResult) accumulator.c, (VerifierAddPointResult) value.c));
    }

    private final void showVerifiedNotification() {
        System.currentTimeMillis();
        gvp gvpVar = new gvp(TAG, "showVerifiedNotification");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0).f(gvpVar);
        this.verificationNotificationProcessor.g(Boolean.TRUE);
    }

    private final List<VerifierPoint> toVerifierPoints(vtq polyline, int segmentId) {
        String pointsData;
        double[] dArr;
        String indexedElevationData;
        String str = "";
        if (polyline == null || (pointsData = polyline.getPointsData()) == null) {
            pointsData = "";
        }
        cuq cuqVarD = l3j.D(pointsData, f6j.M());
        if (polyline != null && (indexedElevationData = polyline.getIndexedElevationData()) != null) {
            str = indexedElevationData;
        }
        cuq cuqVarD2 = l3j.D(str, f6j.L());
        int iA = cuqVarD.a().a(fg9.LATITUDE);
        int iA2 = cuqVarD.a().a(fg9.LONGITUDE);
        int iA3 = cuqVarD2.a().a(fg9.ELEVATION);
        double[][] dArrB = cuqVarD2.b();
        if (dArrB.length != cuqVarD.b().length) {
            dArrB = null;
        }
        double[][] dArrB2 = cuqVarD.b();
        ArrayList arrayList = new ArrayList(dArrB2.length);
        int length = dArrB2.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            double[] dArr2 = dArrB2[i];
            int i3 = i2 + 1;
            VerifierPoint verifierPoint = new VerifierPoint();
            verifierPoint.setLatitude$app(dArr2[iA]);
            verifierPoint.setLongitude$app(dArr2[iA2]);
            verifierPoint.setElevation$app((dArrB == null || (dArr = dArrB[i2]) == null) ? 0.0d : dArr[iA3]);
            verifierPoint.setSeg_id$app(segmentId);
            arrayList.add(verifierPoint);
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    private final void updateVerifierState() {
        System.currentTimeMillis();
        gvp gvpVar = new gvp(TAG, "updateVerifierState");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        VerifierStats verifierStats = new VerifierStats();
        if20 if20VarF = this.smoother.f();
        List<gf20> listB = if20VarF.b();
        ArrayList arrayList = new ArrayList(jz4.q(10, listB));
        for (gf20 gf20Var : listB) {
            VerifierPoint verifierPoint = new VerifierPoint();
            verifierPoint.setLatitude$app(gf20Var.b());
            verifierPoint.setLongitude$app(gf20Var.c());
            verifierPoint.setElevation$app(gf20Var.a());
            verifierPoint.setSeg_id$app(gf20Var.d());
            verifierPoint.set_verified$app(gf20Var.e());
            arrayList.add(verifierPoint);
        }
        verifierStats.setVerifierPoints$app((VerifierPoint[]) arrayList.toArray(new VerifierPoint[0]));
        verifierStats.setPercentVerified$app(if20VarF.a());
        verifierStats.setVerified$app(if20VarF.c());
        double percentVerified = verifierStats.getPercentVerified() * 100.0d;
        String str = "Stats retrieved - " + verifierStats;
        ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
        List<bf20.c> listConstructVerifierSegments = constructVerifierSegments(verifierStats.getVerifierPoints());
        String strH = rr4.h(listConstructVerifierSegments.size(), " segments constructed");
        ((ykg) lgjVar.o()).g(gvpVar, new ruw(strH, gvpVar.asSpanRoot()), hvw.a(strH));
        emitVerifiedMap(listConstructVerifierSegments, verifierStats.getIsVerified(), (int) percentVerified);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    private final VerifierPoint[] verifierPointsForLoadedMap(Integer focusedSegmentIndex) {
        List<xwt> routes;
        b40 b40Var = this.loadedMap;
        if (b40Var == null) {
            return new VerifierPoint[0];
        }
        ArrayList arrayList = new ArrayList();
        if (focusedSegmentIndex == null) {
            routes = b40Var.getRoutes();
        } else {
            xwt xwtVar = (xwt) CollectionsKt.W(focusedSegmentIndex.intValue(), b40Var.getRoutes());
            routes = xwtVar != null ? a.c(xwtVar) : null;
            if (routes == null) {
                routes = b40Var.getRoutes();
            }
        }
        if (!routes.isEmpty()) {
            arrayList.addAll(loadVerifierPointsFromRoutes(routes));
        } else if (!b40Var.getTracks().isEmpty()) {
            arrayList.addAll(loadVerifierPointsFromTracks(b40Var.getTracks()));
        }
        return (VerifierPoint[]) arrayList.toArray(new VerifierPoint[0]);
    }

    private final Pair<Integer, VerifierAddPointResult> verifyPoints(lci segment, int segmentId, int lastPoint) {
        IntRange intRange = new IntRange(lastPoint + 1, segment.getTrackPointLocationList().size() - 1, 1);
        if (intRange.isEmpty()) {
            VerifierAddPointResult verifierAddPointResult = new VerifierAddPointResult();
            verifierAddPointResult.setOffTrackValid$app(false);
            return new Pair<>(-1, verifierAddPointResult);
        }
        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
        Iterator it = intRange.iterator();
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            lbz lbzVar = segment.getTrackPointLocationList().get(iNextInt);
            ff20 ff20VarD = this.smoother.d(new hf20(lbzVar.getLatitude(), lbzVar.getLongitude()), segmentId);
            VerifierAddPointResult verifierAddPointResult2 = new VerifierAddPointResult();
            verifierAddPointResult2.setDidVerifyPoint$app(ff20VarD.a());
            verifierAddPointResult2.setOffTrack$app(ff20VarD.b());
            arrayList.add(new Pair(Integer.valueOf(iNextInt), verifierAddPointResult2));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            k530.o("Empty collection can't be reduced.");
            return null;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            next = reduceVerifierAddPointResults((Pair<Integer, VerifierAddPointResult>) next, (Pair<Integer, VerifierAddPointResult>) it2.next());
        }
        return (Pair) next;
    }

    public final boolean getTrailSessionIsVerifiedComplete() {
        return this.smoother.c().a();
    }

    public final egd getVerificationNotificationProcessor() {
        return this.verificationNotificationProcessor;
    }

    @Override // com.alltrails.alltrails.track.util.MapLoader
    public egd getVerifiedMapFlowable() {
        return this.verifiedMapProcessor;
    }

    @Override // com.alltrails.alltrails.track.util.MapLoader
    public void loadMap(b40 map, boolean mapIsVerifiable, boolean mapIsFollowable, Integer focusedSegmentIndex) {
        Long lValueOf = map != null ? Long.valueOf(map.getRemoteId()) : null;
        StringBuilder sbE = phd.e("loadMap - verify: ", mapIsVerifiable, " - follow: ", mapIsFollowable, " - ");
        sbE.append(lValueOf);
        hvp hvpVar = new hvp(TAG, sbE.toString());
        if (this.verifierSession != -1) {
            this.smoother.e();
            this.verifierSession = -1;
            hvpVar.e("Verifier deinitialized");
        }
        this.loadedMap = map;
        this.mapIsVerifiable = mapIsVerifiable;
        this.mapIsFollowable = mapIsFollowable;
        try {
            if (map != null) {
                VerifierPoint[] verifierPointArrVerifierPointsForLoadedMap = verifierPointsForLoadedMap(focusedSegmentIndex);
                if (mapIsFollowable || mapIsVerifiable) {
                    hvpVar.e("verifierNewSession - " + verifierPointArrVerifierPointsForLoadedMap.length);
                    w5i w5iVar = this.smoother;
                    ArrayList arrayList = new ArrayList(verifierPointArrVerifierPointsForLoadedMap.length);
                    for (VerifierPoint verifierPoint : verifierPointArrVerifierPointsForLoadedMap) {
                        arrayList.add(MapVerifierKt.toVerifierPointKmm(verifierPoint));
                    }
                    w5iVar.g(verifierPointArrVerifierPointsForLoadedMap.length, new ArrayList(arrayList));
                    this.verifierSession = 0;
                    clearTrackState();
                    updateVerifierState();
                    hvpVar.e("Verifier initialized");
                } else {
                    emitVerifiedMap(y9a.b, false, 0);
                    hvpVar.e("Verifier skipped - map not marked for verification");
                }
            } else {
                emitVerifiedMap(y9a.b, false, 0);
                hvpVar.e("Verifier cleared - no map loaded");
            }
        } catch (Exception e) {
            y.b(TAG, "Error initializing verifier", e);
        }
        hvpVar.b("");
    }

    @Override // defpackage.tbz
    public ddw<Boolean> onTrackUpdated(abz updatedTrack, boolean isReload) {
        return new rew(new n8k(this, updatedTrack, isReload, (byte) 1), (byte) 0);
    }

    private final VerifierAddPointResult reduceVerifierAddPointResults(VerifierAddPointResult accumulator, VerifierAddPointResult value) {
        VerifierAddPointResult verifierAddPointResult = new VerifierAddPointResult();
        verifierAddPointResult.setOffTrackValid$app(false);
        verifierAddPointResult.setDidVerifyPoint$app(accumulator.getDidVerifyPoint() || value.getDidVerifyPoint());
        verifierAddPointResult.setOffTrack$app(value.getIsOffTrack());
        verifierAddPointResult.setOffTrackValid$app(value.getIsOffTrackValid());
        return verifierAddPointResult;
    }
}
