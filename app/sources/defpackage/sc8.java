package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sc8 implements uc8 {
    public final String a;
    public final String b;
    public final long c;

    public sc8(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // defpackage.uc8
    public final void a(ed8 ed8Var) {
        cqa cqaVarA;
        id8 id8Var = ed8Var.b;
        LinkedHashMap linkedHashMap = ed8Var.m;
        boolean zIsEmpty = linkedHashMap.isEmpty();
        long j = this.c;
        if (!zIsEmpty) {
            cqa cqaVarG = ed8Var.g(j);
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ed8Var.q((xd) it.next(), cqaVarG.a, j, true);
            }
            linkedHashMap.clear();
        }
        cqa cqaVar = ed8Var.k;
        if (cqaVar != null) {
            cqaVarA = cqa.a(cqaVar, j);
            id8Var.g(cqaVarA);
        } else {
            cqaVarA = null;
        }
        ed8Var.k = cqaVarA;
        String str = this.a;
        ed8Var.l = str;
        cqa cqaVarP = ed8Var.p(j, str, this.b);
        id8Var.g(cqaVarP);
        ed8Var.t(cqaVarP, j);
        ed8Var.k = cqaVarP;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sc8)) {
            return false;
        }
        sc8 sc8Var = (sc8) obj;
        return this.a.equals(sc8Var.a) && this.b.equals(sc8Var.b) && this.c == sc8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d6e.r(rr4.w("RotateSession(newAppState=", this.a, ", startMode=", this.b, ", timestamp="), ")", this.c);
    }
}
