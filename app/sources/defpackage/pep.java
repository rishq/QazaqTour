package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pep implements qep {
    public final php a;
    public final int b;

    public pep(php phpVar, int i) {
        phpVar.getClass();
        this.a = phpVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pep)) {
            return false;
        }
        pep pepVar = (pep) obj;
        return Intrinsics.f(this.a, pepVar.a) && this.b == pepVar.b;
    }

    @Override // defpackage.qep
    public final php f() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InProgress(parkParameters=" + this.a + ", progressPercent=" + this.b + ")";
    }
}
