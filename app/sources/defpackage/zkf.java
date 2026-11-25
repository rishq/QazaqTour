package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zkf implements alf {
    public final apy a;
    public final riy b;
    public final int c;

    public zkf(apy apyVar, riy riyVar, int i) {
        riyVar.getClass();
        this.a = apyVar;
        this.b = riyVar;
        this.c = i;
    }

    @Override // defpackage.alf
    public final int a() {
        return this.c;
    }

    @Override // defpackage.alf
    public final riy b() {
        return this.b;
    }

    @Override // defpackage.alf
    public final float c() {
        return 72.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkf)) {
            return false;
        }
        zkf zkfVar = (zkf) obj;
        return this.a.equals(zkfVar.a) && this.b == zkfVar.b && this.c == zkfVar.c;
    }

    @Override // defpackage.alf
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String strE = pny.e(this.c);
        StringBuilder sb = new StringBuilder("StandardSize(title=");
        sb.append(this.a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textOverflow=");
        return u.p(sb, strE, ")");
    }
}
