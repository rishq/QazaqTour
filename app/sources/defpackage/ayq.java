package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ayq {
    public static byq a(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -980113593) {
                if (iHashCode != 3492756) {
                    if (iHashCode == 3535235 && str.equals("snow")) {
                        return byq.SNOW;
                    }
                } else if (str.equals("rain")) {
                    return byq.RAIN;
                }
            } else if (str.equals("precip")) {
                return byq.MIX;
            }
        }
        return byq.UNKNOWN;
    }
}
