package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sjh extends ojh {
    public final byte a;

    public sjh(byte b) {
        this.a = b;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return new v510(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sjh) && this.a == ((sjh) obj).a;
    }

    public final int hashCode() {
        u510 u510Var = v510.c;
        return Byte.hashCode(this.a);
    }
}
