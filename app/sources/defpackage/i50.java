package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.PrivacyPreferenceType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i50 {
    public static final double distanceInMiles(b40 b40Var) {
        Double distanceTotal;
        b40Var.getClass();
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        return n3l.j((mapSummaryStats == null || (distanceTotal = mapSummaryStats.getDistanceTotal()) == null) ? 0.0d : distanceTotal.doubleValue());
    }

    public static final PrivacyPreferenceType getPrivacyType(b40 b40Var) {
        b40Var.getClass();
        return "track".equals(b40Var.getPresentationType()) ? new PrivacyPreferenceType.Recording(b40Var.getLocalId()) : new PrivacyPreferenceType.Map(b40Var.getLocalId());
    }

    public static final String logIdString(b40 b40Var) {
        b40Var.getClass();
        long localId = b40Var.getLocalId();
        long remoteId = b40Var.getRemoteId();
        String name = b40Var.getName();
        StringBuilder sbP = fbu.p(localId, "localId ", "\nremoteId ");
        sbP.append(remoteId);
        sbP.append("\nname ");
        sbP.append(name);
        return sbP.toString();
    }
}
