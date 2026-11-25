package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class usr {
    public static vsr a(boolean z, boolean z2) {
        if (z && z2) {
            return vsr.NOTIFICATION_AND_DATA;
        }
        if (!z || z2) {
            return (z || !z2) ? vsr.UNKNOWN : vsr.NOTIFICATION;
        }
        return vsr.DATA;
    }
}
