package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y8y {
    public static z8y a(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -881233556) {
                if (iHashCode != 3387192) {
                    if (iHashCode == 106164915 && str.equals("owner")) {
                        return z8y.Owner;
                    }
                } else if (str.equals("none")) {
                    return z8y.None;
                }
            } else if (str.equals("tagged")) {
                return z8y.Tagged;
            }
        }
        k530.l(rr4.l("No enum constant corresponding to ", str));
        return null;
    }
}
