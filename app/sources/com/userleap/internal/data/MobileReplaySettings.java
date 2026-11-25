package com.userleap.internal.data;

import defpackage.coi;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010Jz\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\bHÖ\u0001R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006+"}, d2 = {"Lcom/userleap/internal/data/MobileReplaySettings;", "", "maxMainThreadThresholdMs", "", "maskSecureText", "", "maskClasses", "", "", "unmaskClasses", "maskInputFields", "maskText", "maskImages", "hideTouches", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/util/Set;Ljava/util/Set;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getHideTouches", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMaskClasses", "()Ljava/util/Set;", "getMaskImages", "getMaskInputFields", "getMaskSecureText", "getMaskText", "getMaxMainThreadThresholdMs", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getUnmaskClasses", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Double;Ljava/lang/Boolean;Ljava/util/Set;Ljava/util/Set;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/userleap/internal/data/MobileReplaySettings;", "equals", "other", "hashCode", "", "toString", "userleap_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MobileReplaySettings {
    private final Boolean hideTouches;
    private final Set<String> maskClasses;
    private final Boolean maskImages;
    private final Boolean maskInputFields;
    private final Boolean maskSecureText;
    private final Boolean maskText;
    private final Double maxMainThreadThresholdMs;
    private final Set<String> unmaskClasses;

    public /* synthetic */ MobileReplaySettings(Double d, Boolean bool, Set set, Set set2, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : d, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : set, (i & 8) != 0 ? null : set2, (i & 16) != 0 ? null : bool2, (i & 32) != 0 ? null : bool3, (i & 64) != 0 ? null : bool4, (i & 128) != 0 ? null : bool5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileReplaySettings copy$default(MobileReplaySettings mobileReplaySettings, Double d, Boolean bool, Set set, Set set2, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = mobileReplaySettings.maxMainThreadThresholdMs;
        }
        if ((i & 2) != 0) {
            bool = mobileReplaySettings.maskSecureText;
        }
        if ((i & 4) != 0) {
            set = mobileReplaySettings.maskClasses;
        }
        if ((i & 8) != 0) {
            set2 = mobileReplaySettings.unmaskClasses;
        }
        if ((i & 16) != 0) {
            bool2 = mobileReplaySettings.maskInputFields;
        }
        if ((i & 32) != 0) {
            bool3 = mobileReplaySettings.maskText;
        }
        if ((i & 64) != 0) {
            bool4 = mobileReplaySettings.maskImages;
        }
        if ((i & 128) != 0) {
            bool5 = mobileReplaySettings.hideTouches;
        }
        Boolean bool6 = bool4;
        Boolean bool7 = bool5;
        Boolean bool8 = bool2;
        Boolean bool9 = bool3;
        return mobileReplaySettings.copy(d, bool, set, set2, bool8, bool9, bool6, bool7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getMaxMainThreadThresholdMs() {
        return this.maxMainThreadThresholdMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getMaskSecureText() {
        return this.maskSecureText;
    }

    public final Set<String> component3() {
        return this.maskClasses;
    }

    public final Set<String> component4() {
        return this.unmaskClasses;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getMaskInputFields() {
        return this.maskInputFields;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getMaskText() {
        return this.maskText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getMaskImages() {
        return this.maskImages;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getHideTouches() {
        return this.hideTouches;
    }

    public final MobileReplaySettings copy(Double maxMainThreadThresholdMs, Boolean maskSecureText, Set<String> maskClasses, Set<String> unmaskClasses, Boolean maskInputFields, Boolean maskText, Boolean maskImages, Boolean hideTouches) {
        return new MobileReplaySettings(maxMainThreadThresholdMs, maskSecureText, maskClasses, unmaskClasses, maskInputFields, maskText, maskImages, hideTouches);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileReplaySettings)) {
            return false;
        }
        MobileReplaySettings mobileReplaySettings = (MobileReplaySettings) other;
        return Intrinsics.f(this.maxMainThreadThresholdMs, mobileReplaySettings.maxMainThreadThresholdMs) && Intrinsics.f(this.maskSecureText, mobileReplaySettings.maskSecureText) && Intrinsics.f(this.maskClasses, mobileReplaySettings.maskClasses) && Intrinsics.f(this.unmaskClasses, mobileReplaySettings.unmaskClasses) && Intrinsics.f(this.maskInputFields, mobileReplaySettings.maskInputFields) && Intrinsics.f(this.maskText, mobileReplaySettings.maskText) && Intrinsics.f(this.maskImages, mobileReplaySettings.maskImages) && Intrinsics.f(this.hideTouches, mobileReplaySettings.hideTouches);
    }

    public final Boolean getHideTouches() {
        return this.hideTouches;
    }

    public final Set<String> getMaskClasses() {
        return this.maskClasses;
    }

    public final Boolean getMaskImages() {
        return this.maskImages;
    }

    public final Boolean getMaskInputFields() {
        return this.maskInputFields;
    }

    public final Boolean getMaskSecureText() {
        return this.maskSecureText;
    }

    public final Boolean getMaskText() {
        return this.maskText;
    }

    public final Double getMaxMainThreadThresholdMs() {
        return this.maxMainThreadThresholdMs;
    }

    public final Set<String> getUnmaskClasses() {
        return this.unmaskClasses;
    }

    public int hashCode() {
        Double d = this.maxMainThreadThresholdMs;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Boolean bool = this.maskSecureText;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Set<String> set = this.maskClasses;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.unmaskClasses;
        int iHashCode4 = (iHashCode3 + (set2 == null ? 0 : set2.hashCode())) * 31;
        Boolean bool2 = this.maskInputFields;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.maskText;
        int iHashCode6 = (iHashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.maskImages;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.hideTouches;
        return iHashCode7 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        Double d = this.maxMainThreadThresholdMs;
        Boolean bool = this.maskSecureText;
        Set<String> set = this.maskClasses;
        Set<String> set2 = this.unmaskClasses;
        Boolean bool2 = this.maskInputFields;
        Boolean bool3 = this.maskText;
        Boolean bool4 = this.maskImages;
        Boolean bool5 = this.hideTouches;
        StringBuilder sb = new StringBuilder("MobileReplaySettings(maxMainThreadThresholdMs=");
        sb.append(d);
        sb.append(", maskSecureText=");
        sb.append(bool);
        sb.append(", maskClasses=");
        sb.append(set);
        sb.append(", unmaskClasses=");
        sb.append(set2);
        sb.append(", maskInputFields=");
        coi.s(sb, bool2, ", maskText=", bool3, ", maskImages=");
        sb.append(bool4);
        sb.append(", hideTouches=");
        sb.append(bool5);
        sb.append(")");
        return sb.toString();
    }

    public MobileReplaySettings(Double d, Boolean bool, Set<String> set, Set<String> set2, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this.maxMainThreadThresholdMs = d;
        this.maskSecureText = bool;
        this.maskClasses = set;
        this.unmaskClasses = set2;
        this.maskInputFields = bool2;
        this.maskText = bool3;
        this.maskImages = bool4;
        this.hideTouches = bool5;
    }

    public MobileReplaySettings() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }
}
