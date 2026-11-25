package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mml {
    public final yol a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public mml(yol yolVar, boolean z, Object obj, boolean z2, boolean z3) {
        if (!yolVar.a && z) {
            wg3.l(yolVar.b().concat(" does not allow nullable values"));
            throw null;
        }
        if (!z && z2 && obj == null) {
            bwm.t("Argument with type ", yolVar.b(), " has null value but is not nullable.");
            throw null;
        }
        this.a = yolVar;
        this.b = z;
        this.e = obj;
        this.c = z2 || z3;
        this.d = z3;
    }

    public final yol a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mml.class != obj.getClass()) {
            return false;
        }
        mml mmlVar = (mml) obj;
        if (this.b != mmlVar.b || this.c != mmlVar.c || !this.a.equals(mmlVar.a)) {
            return false;
        }
        Object obj2 = mmlVar.e;
        Object obj3 = this.e;
        if (obj3 != null) {
            return obj3.equals(obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        Object obj = this.e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(tos.a.b(mml.class).A());
        sb.append(" Type: " + this.a);
        sb.append(" Nullable: " + this.b);
        if (this.c) {
            sb.append(" DefaultValue: " + this.e);
        }
        return sb.toString();
    }
}
