package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kcl implements e2l {
    public final float a;
    public final jcl b;
    public final jcl c;

    public kcl(float f, jcl jclVar, jcl jclVar2) {
        this.a = f;
        this.b = jclVar;
        this.c = jclVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kcl)) {
            return false;
        }
        kcl kclVar = (kcl) obj;
        return Float.compare(this.a, kclVar.a) == 0 && Objects.equals(this.b, kclVar.b) && Objects.equals(this.c, kclVar.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        jcl jclVar = this.b;
        int iHashCode2 = (iHashCode + (jclVar != null ? jclVar.hashCode() : 0)) * 31;
        jcl jclVar2 = this.c;
        return iHashCode2 + (jclVar2 != null ? jclVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
