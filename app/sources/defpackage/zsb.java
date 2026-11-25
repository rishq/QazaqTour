package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zsb implements ftb {
    public final ftb a;

    public zsb(ftb ftbVar) {
        this.a = ftbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zsb) && Intrinsics.f(this.a, ((zsb) obj).a);
    }

    public final int hashCode() {
        ftb ftbVar = this.a;
        if (ftbVar == null) {
            return 0;
        }
        return ftbVar.hashCode();
    }

    public final String toString() {
        return "None(previousSelection=" + this.a + ")";
    }
}
