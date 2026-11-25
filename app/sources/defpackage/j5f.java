package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j5f implements m5f {
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final boolean d;

    public j5f(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, boolean z) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5f)) {
            return false;
        }
        j5f j5fVar = (j5f) obj;
        return this.a.equals(j5fVar.a) && this.b.equals(j5fVar.b) && this.c.equals(j5fVar.c) && this.d == j5fVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b(fbu.b(fbu.b(Integer.hashCode(3) * 31, 31, this.a.b), 31, this.b.b), 31, this.c.b);
    }

    public final String toString() {
        return "BaseMaps(columns=3, prominent=" + this.a + ", overflow=" + this.b + ", trailing=" + this.c + ", startsExpanded=" + this.d + ")";
    }
}
