package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o2m implements r2m {
    public final int a;
    public final i1r b;

    public o2m(int i, i1r i1rVar) {
        i1rVar.getClass();
        this.a = i;
        this.b = i1rVar;
    }

    @Override // defpackage.r2m
    public final i1r a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2m)) {
            return false;
        }
        o2m o2mVar = (o2m) obj;
        return this.a == o2mVar.a && this.b == o2mVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FreeItems(count=" + this.a + ", badge=" + this.b + ")";
    }
}
