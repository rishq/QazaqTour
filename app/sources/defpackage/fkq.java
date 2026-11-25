package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fkq implements hkq {
    public final int b;
    public final ekq c;
    public final String d;

    public fkq(int i, ekq ekqVar, String str) {
        str.getClass();
        this.b = i;
        this.c = ekqVar;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fkq)) {
            return false;
        }
        fkq fkqVar = (fkq) obj;
        return this.b == fkqVar.b && this.c.equals(fkqVar.c) && Intrinsics.f(this.d, fkqVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Integer.hashCode(this.b) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(titleRes=");
        sb.append(this.b);
        sb.append(", menuImage=");
        sb.append(this.c);
        sb.append(", topicKey=");
        return u.p(sb, this.d, ")");
    }
}
