package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zm40 {
    public static final zm40 b;
    public final o160 a;

    static {
        m160 m160Var = o160.c;
        b = new zm40(g260.f);
        int i = vi50.a;
        Integer.toString(0, 36);
    }

    public zm40(g260 g260Var) {
        this.a = o160.t(g260Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            o160 o160Var = this.a;
            if (i2 >= o160Var.size()) {
                return false;
            }
            hm40 hm40Var = (hm40) o160Var.get(i2);
            for (boolean z : hm40Var.e) {
                if (z) {
                    if (hm40Var.b.c != i) {
                        break;
                    }
                    return true;
                }
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zm40.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zm40) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
