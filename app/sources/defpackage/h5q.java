package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5q {
    public final boolean a;
    public final List b;
    public final Set c;
    public final u4q d;

    public h5q(boolean z, List list, Set set, u4q u4qVar) {
        list.getClass();
        set.getClass();
        u4qVar.getClass();
        this.a = z;
        this.b = list;
        this.c = set;
        this.d = u4qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5q)) {
            return false;
        }
        h5q h5qVar = (h5q) obj;
        return this.a == h5qVar.a && Intrinsics.f(this.b, h5qVar.b) && Intrinsics.f(this.c, h5qVar.c) && Intrinsics.f(this.d, h5qVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.c(this.c, fbu.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "PetTaggingViewState(petProfilesEnabled=" + this.a + ", taggedPets=" + this.b + ", editablePetIds=" + this.c + ", sheet=" + this.d + ")";
    }
}
