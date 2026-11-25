package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wpd {
    public static final wpd d = new wpd("", "", "");
    public final String a;
    public final String b;
    public final String c;

    public wpd(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wpd)) {
            return false;
        }
        wpd wpdVar = (wpd) obj;
        return this.a.equals(wpdVar.a) && this.b.equals(wpdVar.b) && this.c.equals(wpdVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("FollowersText(followedByText=", this.a, ", userFirstName=", this.b, ", othersText="), this.c, ")");
    }
}
