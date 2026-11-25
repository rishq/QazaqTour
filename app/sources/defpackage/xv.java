package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xv {
    public final ArrayList a;
    public final tyt b;
    public final t1u c;

    public xv(ArrayList arrayList, tyt tytVar, t1u t1uVar) {
        t1uVar.getClass();
        this.a = arrayList;
        this.b = tytVar;
        this.c = t1uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv)) {
            return false;
        }
        xv xvVar = (xv) obj;
        return this.a.equals(xvVar.a) && this.b.equals(xvVar.b) && Intrinsics.f(this.c, xvVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Success(updatedRouteHandleLocations=" + this.a + ", updatedRouteData=" + this.b + ", updatedRouteMetadata=" + this.c + ")";
    }
}
