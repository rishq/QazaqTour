package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nbr {
    public final String a;
    public final String b;
    public final boolean c;

    public nbr(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = (str.equals("") || str2.equals("")) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nbr)) {
            return false;
        }
        nbr nbrVar = (nbr) obj;
        return this.a.equals(nbrVar.a) && this.b.equals(nbrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return u.k("ProcessStateSummary(sessionPartId=", this.a, ", userSessionId=", this.b, ")");
    }
}
