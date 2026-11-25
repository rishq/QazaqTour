package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zsi extends bti {
    public final List b;
    public final String c;
    public final String d;

    public zsi(String str, String str2, List list) {
        this.b = list;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.bti
    public final List Q() {
        return this.b;
    }

    @Override // defpackage.bti
    public final String R() {
        return this.d;
    }

    @Override // defpackage.bti
    public final String X() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsi)) {
            return false;
        }
        zsi zsiVar = (zsi) obj;
        return this.b.equals(zsiVar.b) && this.c.equals(zsiVar.c) && this.d.equals(zsiVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(contactNames=");
        sb.append(this.b);
        sb.append(", messageString=");
        sb.append(this.c);
        sb.append(", detailMessageString=");
        return u.p(sb, this.d, ")");
    }
}
