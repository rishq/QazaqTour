package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ijh extends ojh {
    public final char a;

    public ijh(char c) {
        this.a = c;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return Character.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ijh) && this.a == ((ijh) obj).a;
    }

    public final int hashCode() {
        return Character.hashCode(this.a);
    }
}
