package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mai {
    public final tfg a;
    public final iai b;
    public final tfg c;
    public final tfg d;
    public final lai e;

    public mai(tfg tfgVar, iai iaiVar, tfg tfgVar2, tfg tfgVar3, lai laiVar) {
        tfgVar.getClass();
        tfgVar2.getClass();
        tfgVar3.getClass();
        laiVar.getClass();
        this.a = tfgVar;
        this.b = iaiVar;
        this.c = tfgVar2;
        this.d = tfgVar3;
        this.e = laiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mai)) {
            return false;
        }
        mai maiVar = (mai) obj;
        return Intrinsics.f(this.a, maiVar.a) && this.b.equals(maiVar.b) && Intrinsics.f(this.c, maiVar.c) && Intrinsics.f(this.d, maiVar.d) && Intrinsics.f(this.e, maiVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.b(fbu.b((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31, 31, this.c.b), 31, this.d.b);
    }

    public final String toString() {
        return "LineGraphLine(points=" + this.a + ", lineConfiguration=" + this.b + ", sectionStyles=" + this.c + ", markers=" + this.d + ", dividers=" + this.e + ")";
    }
}
