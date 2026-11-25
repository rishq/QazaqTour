package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vjh extends ojh {
    public final short a;

    public vjh(short s) {
        this.a = s;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return new u610(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vjh) && this.a == ((vjh) obj).a;
    }

    public final int hashCode() {
        t610 t610Var = u610.c;
        return Short.hashCode(this.a);
    }
}
