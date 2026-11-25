package defpackage;

import com.google.android.filament.IndirectLight;
import com.google.android.filament.Skybox;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rsa {
    public final IndirectLight a;
    public final Skybox b;

    public rsa(IndirectLight indirectLight, Skybox skybox) {
        this.a = indirectLight;
        this.b = skybox;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rsa)) {
            return false;
        }
        rsa rsaVar = (rsa) obj;
        return Intrinsics.f(this.a, rsaVar.a) && Intrinsics.f(this.b, rsaVar.b);
    }

    public final int hashCode() {
        IndirectLight indirectLight = this.a;
        int iHashCode = (indirectLight == null ? 0 : indirectLight.hashCode()) * 31;
        Skybox skybox = this.b;
        return (iHashCode + (skybox != null ? skybox.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "Environment(indirectLight=" + this.a + ", skybox=" + this.b + ", sphericalHarmonics=null)";
    }
}
