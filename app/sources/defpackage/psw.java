package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class psw {
    public final ovb a;
    public final boolean b;
    public final boolean c;

    public psw(ovb ovbVar, int i) {
        boolean z = (i & 2) == 0;
        boolean z2 = (i & 4) == 0;
        ovbVar.getClass();
        this.a = ovbVar;
        this.b = z;
        this.c = z2;
    }

    public final ovb a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof psw)) {
            return false;
        }
        psw pswVar = (psw) obj;
        return this.a == pswVar.a && this.b == pswVar.b && this.c == pswVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SortUpdate(sort=");
        sb.append(this.a);
        sb.append(", isFromSearchConfig=");
        sb.append(this.b);
        sb.append(", isSilent=");
        return u.m(")", sb, this.c);
    }
}
