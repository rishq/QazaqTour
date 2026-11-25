package defpackage;

import android.R;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum bhc {
    Unknown(-1),
    Core(0),
    AppEvents(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM),
    CodelessEvents(65792),
    CloudBridge(67584),
    RestrictiveDataFiltering(66048),
    AAM(66304),
    PrivacyProtection(66560),
    SuggestedEvents(66561),
    IntelligentIntegrity(66562),
    ModelRequest(66563),
    EventDeactivation(66816),
    OnDeviceEventProcessing(67072),
    OnDevicePostInstallEventProcessing(67073),
    IapLogging(67328),
    IapLoggingLib2(67329),
    Instrument(131072),
    CrashReport(131328),
    CrashShield(131329),
    ThreadCheck(131330),
    ErrorReport(131584),
    AnrReport(131840),
    Monitoring(196608),
    ServiceUpdateCompliance(196864),
    Login(16777216),
    ChromeCustomTabsPrefetching(R.attr.theme),
    IgnoreAppSwitchToLoggedOut(R.id.background),
    BypassAppSwitch(R.style.Animation),
    Share(33554432);

    public static final zgc Companion = new zgc();
    public final int b;

    bhc(int i) {
        this.b = i;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static bhc[] valuesCustom() {
        return (bhc[]) Arrays.copyOf(values(), 29);
    }

    public final bhc getParent() {
        int i = this.b;
        if ((i & 255) > 0) {
            Companion.getClass();
            return zgc.a(i & (-256));
        }
        if ((65280 & i) > 0) {
            Companion.getClass();
            return zgc.a(i & (-65536));
        }
        if ((16711680 & i) > 0) {
            Companion.getClass();
            return zgc.a(i & (-16777216));
        }
        Companion.getClass();
        return zgc.a(0);
    }

    public final String toKey() {
        return Intrinsics.j(this, "FBSDKFeature");
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (ahc.a[ordinal()]) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "RestrictiveDataFiltering";
            case 5:
                return "Instrument";
            case 6:
                return "CrashReport";
            case 7:
                return "CrashShield";
            case 8:
                return "ThreadCheck";
            case 9:
                return "ErrorReport";
            case 10:
                return "AnrReport";
            case 11:
                return "AAM";
            case 12:
                return "AppEventsCloudbridge";
            case 13:
                return "PrivacyProtection";
            case 14:
                return "SuggestedEvents";
            case 15:
                return "IntelligentIntegrity";
            case 16:
                return "ModelRequest";
            case 17:
                return "EventDeactivation";
            case 18:
                return "OnDeviceEventProcessing";
            case 19:
                return "OnDevicePostInstallEventProcessing";
            case 20:
                return "IAPLogging";
            case 21:
                return "IAPLoggingLib2";
            case 22:
                return "Monitoring";
            case 23:
                return "ServiceUpdateCompliance";
            case 24:
                return "LoginKit";
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "ChromeCustomTabsPrefetching";
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return "IgnoreAppSwitchToLoggedOut";
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return "BypassAppSwitch";
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return "ShareKit";
            default:
                return "unknown";
        }
    }
}
