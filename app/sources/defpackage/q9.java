package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q9 {
    public final cpy a;
    public final yiy b;

    public q9(cpy cpyVar, uiy uiyVar) {
        cpyVar.getClass();
        uiyVar.getClass();
        this.a = cpyVar;
        this.b = uiyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        return Intrinsics.f(this.a, q9Var.a) && Intrinsics.f(this.b, q9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AccordionTextContent(text=" + this.a + ", style=" + this.b + ")";
    }
}
