package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e7y implements u7y {
    public final long a;
    public final String b;

    public e7y(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7y)) {
            return false;
        }
        e7y e7yVar = (e7y) obj;
        return this.a == e7yVar.a && this.b.equals(e7yVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ConfirmRemoveTagalong(tagalongUserRemoteId=", ", userFirstName=", this.b);
        sbS.append(")");
        return sbS.toString();
    }
}
