package com.userleap.internal.data;

import defpackage.s0v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/userleap/internal/data/SdkConfig;", "", "", "maxMobileReplayDurationSeconds", "Lcom/userleap/internal/data/MobileReplaySettings;", "mobileReplaySettings", "<init>", "(Ljava/lang/Integer;Lcom/userleap/internal/data/MobileReplaySettings;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/userleap/internal/data/MobileReplaySettings;", "copy", "(Ljava/lang/Integer;Lcom/userleap/internal/data/MobileReplaySettings;)Lcom/userleap/internal/data/SdkConfig;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getMaxMobileReplayDurationSeconds", "Lcom/userleap/internal/data/MobileReplaySettings;", "getMobileReplaySettings", "Companion", "s0v", "userleap_release"}, k = 1, mv = {1, 8, 0})
public final /* data */ class SdkConfig {
    public static final s0v Companion = new s0v();
    private static boolean _isReady;
    private static SdkConfig instance;
    private final Integer maxMobileReplayDurationSeconds;
    private final MobileReplaySettings mobileReplaySettings;

    public /* synthetic */ SdkConfig(Integer num, MobileReplaySettings mobileReplaySettings, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : mobileReplaySettings);
    }

    public static /* synthetic */ SdkConfig copy$default(SdkConfig sdkConfig, Integer num, MobileReplaySettings mobileReplaySettings, int i, Object obj) {
        if ((i & 1) != 0) {
            num = sdkConfig.maxMobileReplayDurationSeconds;
        }
        if ((i & 2) != 0) {
            mobileReplaySettings = sdkConfig.mobileReplaySettings;
        }
        return sdkConfig.copy(num, mobileReplaySettings);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxMobileReplayDurationSeconds() {
        return this.maxMobileReplayDurationSeconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MobileReplaySettings getMobileReplaySettings() {
        return this.mobileReplaySettings;
    }

    public final SdkConfig copy(Integer maxMobileReplayDurationSeconds, MobileReplaySettings mobileReplaySettings) {
        return new SdkConfig(maxMobileReplayDurationSeconds, mobileReplaySettings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SdkConfig)) {
            return false;
        }
        SdkConfig sdkConfig = (SdkConfig) other;
        return Intrinsics.f(this.maxMobileReplayDurationSeconds, sdkConfig.maxMobileReplayDurationSeconds) && Intrinsics.f(this.mobileReplaySettings, sdkConfig.mobileReplaySettings);
    }

    public final Integer getMaxMobileReplayDurationSeconds() {
        return this.maxMobileReplayDurationSeconds;
    }

    public final MobileReplaySettings getMobileReplaySettings() {
        return this.mobileReplaySettings;
    }

    public int hashCode() {
        Integer num = this.maxMobileReplayDurationSeconds;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        MobileReplaySettings mobileReplaySettings = this.mobileReplaySettings;
        return iHashCode + (mobileReplaySettings != null ? mobileReplaySettings.hashCode() : 0);
    }

    public String toString() {
        return "SdkConfig(maxMobileReplayDurationSeconds=" + this.maxMobileReplayDurationSeconds + ", mobileReplaySettings=" + this.mobileReplaySettings + ")";
    }

    public SdkConfig(Integer num, MobileReplaySettings mobileReplaySettings) {
        this.maxMobileReplayDurationSeconds = num;
        this.mobileReplaySettings = mobileReplaySettings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SdkConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
