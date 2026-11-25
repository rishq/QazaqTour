package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k3q {
    private final List<String> uris;

    public k3q(List<String> list) {
        list.getClass();
        this.uris = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ k3q copy$default(k3q k3qVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = k3qVar.uris;
        }
        return k3qVar.copy(list);
    }

    public final List<String> component1() {
        return this.uris;
    }

    public final k3q copy(List<String> list) {
        list.getClass();
        return new k3q(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k3q) && Intrinsics.f(this.uris, ((k3q) obj).uris);
    }

    public final List<String> getUris() {
        return this.uris;
    }

    public int hashCode() {
        return this.uris.hashCode();
    }

    public String toString() {
        return yjx.j("PersonalContactEntry(uris=", ")", this.uris);
    }
}
