package defpackage;

import com.qazaqtour.debug.drawer.toolboxes.experiments.ExperimentType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class o6b {
    public static final n6b Companion = new n6b();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new g4b(6))};
    public final String a;
    public final ExperimentType b;

    public /* synthetic */ o6b(int i, String str, ExperimentType experimentType) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, m6b.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = experimentType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o6b)) {
            return false;
        }
        o6b o6bVar = (o6b) obj;
        return Intrinsics.f(this.a, o6bVar.a) && this.b == o6bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Details(expKey=" + this.a + ", expType=" + this.b + ")";
    }

    public o6b(String str, ExperimentType experimentType) {
        str.getClass();
        experimentType.getClass();
        this.a = str;
        this.b = experimentType;
    }
}
