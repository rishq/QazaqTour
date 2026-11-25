package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jqb implements sqb {
    public final oqb b;
    public final kqb c;

    public jqb(oqb oqbVar, kqb kqbVar) {
        kqbVar.getClass();
        this.b = oqbVar;
        this.c = kqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jqb)) {
            return false;
        }
        jqb jqbVar = (jqb) obj;
        return this.b.equals(jqbVar.b) && Intrinsics.f(this.c, jqbVar.c);
    }

    @Override // defpackage.sqb
    public final boolean f() {
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "BoundedPlace(place=" + this.b + ", boundingBox=" + this.c + ")";
    }
}
