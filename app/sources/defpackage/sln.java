package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sln implements tln {
    public final File a;
    public final vie b;

    public sln(File file, vie vieVar) {
        file.getClass();
        this.a = file;
        this.b = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sln)) {
            return false;
        }
        sln slnVar = (sln) obj;
        return Intrinsics.f(this.a, slnVar.a) && Intrinsics.f(this.b, slnVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vie vieVar = this.b;
        return iHashCode + (vieVar == null ? 0 : vieVar.hashCode());
    }

    public final String toString() {
        return "TakePicture(outputFile=" + this.a + ", location=" + this.b + ")";
    }
}
