package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class scr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final ArrayList f;

    public scr(String str, String str2, String str3, String str4, String str5, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof scr)) {
            return false;
        }
        scr scrVar = (scr) obj;
        return this.a.equals(scrVar.a) && this.b.equals(scrVar.b) && this.c.equals(scrVar.c) && this.d.equals(scrVar.d) && this.e.equals(scrVar.e) && this.f.equals(scrVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ProfileData(firstName=", this.a, ", lastName=", this.b, ", email=");
        rr4.B(sbW, this.c, ", phoneNumber=", this.d, ", locationId=");
        sbW.append(this.e);
        sbW.append(", favoriteActivityUids=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
