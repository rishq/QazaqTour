package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v7r {
    public static final String a(PrivacyPreferenceType privacyPreferenceType) {
        privacyPreferenceType.getClass();
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE)) {
            return "CommunityFollowerRequests";
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE)) {
            return "CompletedTrailsDefault";
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.ListsDefault.INSTANCE)) {
            return "ListsDefault";
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.MapsDefault.INSTANCE)) {
            return "MapsDefault";
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.RecordingsDefault.INSTANCE)) {
            return "RecordingsDefault";
        }
        if (Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.YourCommunity.INSTANCE)) {
            return "YourCommunity";
        }
        return Intrinsics.f(privacyPreferenceType, PrivacyPreferenceType.WaypointsDefault.INSTANCE) ? "WaypointsDefault" : "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final PrivacyPreferenceType b(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1610496118:
                if (str.equals("MapsDefault")) {
                    return PrivacyPreferenceType.MapsDefault.INSTANCE;
                }
                break;
            case -1342300916:
                if (str.equals("ListsDefault")) {
                    return PrivacyPreferenceType.ListsDefault.INSTANCE;
                }
                break;
            case -944418449:
                if (str.equals("WaypointsDefault")) {
                    return PrivacyPreferenceType.WaypointsDefault.INSTANCE;
                }
                break;
            case -703605985:
                if (str.equals("RecordingsDefault")) {
                    return PrivacyPreferenceType.RecordingsDefault.INSTANCE;
                }
                break;
            case -14104597:
                if (str.equals("CommunityFollowerRequests")) {
                    return PrivacyPreferenceType.CommunityFollowerRequests.INSTANCE;
                }
                break;
            case 768924137:
                if (str.equals("CompletedTrailsDefault")) {
                    return PrivacyPreferenceType.CompletedTrailsDefault.INSTANCE;
                }
                break;
            case 906320086:
                if (str.equals("YourCommunity")) {
                    return PrivacyPreferenceType.YourCommunity.INSTANCE;
                }
                break;
        }
        return PrivacyPreferenceType.None.INSTANCE;
    }
}
