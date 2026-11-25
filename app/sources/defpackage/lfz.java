package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lfz {
    public static final lfz b;
    public final sfg a;

    static {
        ofg ofgVar = sfg.c;
        b = new lfz(cqs.f);
        va20.L(0);
    }

    public lfz(cqs cqsVar) {
        this.a = sfg.u(cqsVar);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            sfg sfgVar = this.a;
            if (i2 >= sfgVar.size()) {
                return false;
            }
            kfz kfzVar = (kfz) sfgVar.get(i2);
            for (boolean z : kfzVar.e) {
                if (z) {
                    if (kfzVar.b.c != i) {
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
        if (obj == null || lfz.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lfz) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
