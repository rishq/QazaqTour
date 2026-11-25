package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tjh extends ojh {
    public final int a;

    public tjh(int i) {
        this.a = i;
    }

    @Override // defpackage.ojh
    public final Object a() {
        return new f610(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tjh) && this.a == ((tjh) obj).a;
    }

    public final int hashCode() {
        e610 e610Var = f610.c;
        return Integer.hashCode(this.a);
    }
}
