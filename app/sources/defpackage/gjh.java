package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gjh extends ojh {
    public final boolean a;

    public gjh(boolean z) {
        this.a = z;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gjh) && this.a == ((gjh) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }
}
