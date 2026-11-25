package defpackage;

import com.alltrails.greylock.infra.environment.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d0n {
    public final String a;
    public final a b;

    public d0n(String str, a aVar) {
        str.getClass();
        aVar.getClass();
        this.a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0n)) {
            return false;
        }
        d0n d0nVar = (d0n) obj;
        return Intrinsics.f(this.a, d0nVar.a) && Intrinsics.f(this.b, d0nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "EnvironmentSwitcher(customHost=" + this.a + ", currentEnvironment=" + this.b + ")";
    }
}
