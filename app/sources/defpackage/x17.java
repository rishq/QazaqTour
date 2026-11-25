package defpackage;

import com.alltrails.model.MapIdentifier;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x17 {
    public final MapIdentifier a;

    public x17(MapIdentifier mapIdentifier) {
        mapIdentifier.getClass();
        this.a = mapIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x17) && Intrinsics.f(this.a, ((x17) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LoadedMap(identifier=" + this.a + ")";
    }
}
