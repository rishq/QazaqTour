package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ffp {
    public final long a;
    public final String b;
    public final String c;
    public final ma4 d;
    public final bpy e;

    static {
        new ffp(0L, null, "", ma4.Subtle);
    }

    public ffp(long j, String str, String str2, ma4 ma4Var) {
        ma4Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = ma4Var;
        this.e = new bpy(R.string.explore_park_minicard_title);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof ffp) {
                ffp ffpVar = (ffp) obj;
                if (this.a == ffpVar.a) {
                    String str = ffpVar.b;
                    String str2 = this.b;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (zEquals && this.c.equals(ffpVar.c) && this.d == ffpVar.d) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return this.d.hashCode() + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        String str = this.b;
        StringBuilder sbS = rr4.s(this.a, "Explore(parkRemoteId=", ", imageUrl=", str == null ? "null" : qdg.a(str));
        sbS.append(", parkName=");
        sbS.append(this.c);
        sbS.append(", cardShadow=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
