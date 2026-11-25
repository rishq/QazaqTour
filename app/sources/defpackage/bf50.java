package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bf50 {
    public final Activity a;
    public final eu30 b;
    public final String c;
    public final String d;

    public bf50(Activity activity, eu30 eu30Var, String str, String str2) {
        this.a = activity;
        this.b = eu30Var;
        this.c = str;
        this.d = str2;
    }

    public static mxt a() {
        return new mxt();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bf50) {
            bf50 bf50Var = (bf50) obj;
            if (this.a.equals(bf50Var.a)) {
                eu30 eu30Var = bf50Var.b;
                eu30 eu30Var2 = this.b;
                if (eu30Var2 != null ? eu30Var2.equals(eu30Var) : eu30Var == null) {
                    String str = bf50Var.c;
                    String str2 = this.c;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        String str3 = bf50Var.d;
                        String str4 = this.d;
                        if (str4 != null ? str4.equals(str3) : str3 == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        eu30 eu30Var = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (eu30Var == null ? 0 : eu30Var.hashCode())) * 1000003;
        String str = this.c;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.d;
        return iHashCode3 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("OfflineUtilsParams{activity=", this.a.toString(), ", adOverlay=", String.valueOf(this.b), ", gwsQueryId=");
        sbW.append(this.c);
        sbW.append(", uri=");
        return u.p(sbW, this.d, "}");
    }
}
