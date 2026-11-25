package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class im2 {
    public static final /* synthetic */ im2 a = new im2();

    public static nm2 a(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -997434386) {
            if (str.equals("ALLTRAILS")) {
                return jm2.a;
            }
            return null;
        }
        if (iHashCode == 1279756998) {
            if (str.equals("FACEBOOK")) {
                return km2.a;
            }
            return null;
        }
        if (iHashCode == 2108052025 && str.equals("GOOGLE")) {
            return lm2.a;
        }
        return null;
    }

    public static od0 b(nm2 nm2Var) {
        if (nm2Var == null) {
            return od0.Unknown;
        }
        if (nm2Var instanceof jm2) {
            return od0.Email;
        }
        if (nm2Var instanceof km2) {
            return od0.Facebook;
        }
        if (nm2Var instanceof lm2) {
            return od0.Google;
        }
        k530.a();
        return null;
    }

    public final egh serializer() {
        return om2.a;
    }
}
