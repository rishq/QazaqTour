package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hjh extends ojh {
    public final byte a;

    public hjh(byte b) {
        this.a = b;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return Byte.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hjh) && this.a == ((hjh) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
