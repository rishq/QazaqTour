package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oso extends sso {
    public final e1j a;
    public final e1j b;

    public oso(e1j e1jVar, e1j e1jVar2) {
        this.a = e1jVar;
        this.b = e1jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oso)) {
            return false;
        }
        oso osoVar = (oso) obj;
        return this.a.equals(osoVar.a) && Intrinsics.f(this.b, osoVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        e1j e1jVar = this.b;
        return iHashCode + (e1jVar == null ? 0 : e1jVar.hashCode());
    }

    public final String toString() {
        String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.a + "\n                    ";
        e1j e1jVar = this.b;
        if (e1jVar != null) {
            str = str + "|   mediatorLoadStates: " + e1jVar + '\n';
        }
        return ndx.d(str.concat("|)"));
    }
}
