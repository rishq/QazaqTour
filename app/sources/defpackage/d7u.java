package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d7u implements e7u {
    public final int a;
    public final vr7 b;

    public d7u(int i, vr7 vr7Var) {
        this.a = i;
        this.b = vr7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7u)) {
            return false;
        }
        d7u d7uVar = (d7u) obj;
        return this.a == d7uVar.a && this.b.equals(d7uVar.b);
    }

    @Override // defpackage.e7u
    public final int getIndex() {
        return this.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ReplacePath(index=" + this.a + ", path=" + this.b + ")";
    }
}
