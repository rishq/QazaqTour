package defpackage;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zx50 {
    public final IBinder a;
    public final String b;
    public final int c;
    public final float d;
    public final int e;
    public final String f;

    public zx50(IBinder iBinder, String str, int i, float f, int i2, String str2) {
        this.a = iBinder;
        this.b = str;
        this.c = i;
        this.d = f;
        this.e = i2;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zx50) {
            zx50 zx50Var = (zx50) obj;
            if (this.a.equals(zx50Var.a)) {
                String str = zx50Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c == zx50Var.c && Float.floatToIntBits(this.d) == Float.floatToIntBits(zx50Var.d) && this.e == zx50Var.e) {
                        String str3 = zx50Var.f;
                        String str4 = this.f;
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
        String str = this.b;
        int iHashCode2 = (((((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c) * 1000003) ^ Float.floatToIntBits(this.d);
        String str2 = this.f;
        return (((this.e ^ (iHashCode2 * 1525764945)) * (-721379959)) ^ (str2 != null ? str2.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        StringBuilder sbU = u.u("OverlayDisplayShowRequest{windowToken=", this.a.toString(), ", appId=");
        sbU.append(this.b);
        sbU.append(", layoutGravity=");
        sbU.append(this.c);
        sbU.append(", layoutVerticalMargin=");
        sbU.append(this.d);
        sbU.append(", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=");
        sbU.append(this.e);
        sbU.append(", deeplinkUrl=null, adFieldEnifd=");
        return u.p(sbU, this.f, ", thirdPartyAuthCallerId=null}");
    }
}
