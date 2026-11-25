package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lbi implements mbi {
    public final tfg a;
    public final ufx b;

    public lbi(tfg tfgVar, ufx ufxVar) {
        ufxVar.getClass();
        this.a = tfgVar;
        this.b = ufxVar;
    }

    @Override // defpackage.obi
    public final tfg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lbi)) {
            return false;
        }
        lbi lbiVar = (lbi) obj;
        return this.a.equals(lbiVar.a) && Intrinsics.f(this.b, lbiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "DenaliColor(sections=" + this.a + ", color=" + this.b + ")";
    }
}
