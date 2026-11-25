package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ant implements dnt {
    public final long a;
    public final b610 b;

    public ant(long j, b610 b610Var) {
        b610Var.getClass();
        this.a = j;
        this.b = b610Var;
    }

    @Override // defpackage.dnt
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ant)) {
            return false;
        }
        ant antVar = (ant) obj;
        return this.a == antVar.a && this.b == antVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ReviewTextChanged(remoteId=" + this.a + ", translationMode=" + this.b + ")";
    }
}
