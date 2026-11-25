package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eer implements fer {
    public final cpy a;
    public final i1r b;
    public final cer c;

    public eer(cpy cpyVar, i1r i1rVar, cer cerVar) {
        cpyVar.getClass();
        i1rVar.getClass();
        this.a = cpyVar;
        this.b = i1rVar;
        this.c = cerVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eer)) {
            return false;
        }
        eer eerVar = (eer) obj;
        return Intrinsics.f(this.a, eerVar.a) && this.b == eerVar.b && this.c.equals(eerVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Ready(text=" + this.a + ", premiumBadge=" + this.b + ", action=" + this.c + ")";
    }
}
