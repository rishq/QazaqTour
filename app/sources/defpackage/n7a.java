package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n7a {
    public final Pair a;

    public /* synthetic */ n7a(Pair pair) {
        this.a = pair;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n7a) {
            return this.a.equals(((n7a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Event(value=" + this.a + ")";
    }
}
