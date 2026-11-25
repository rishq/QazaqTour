package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class urh {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final t50 d;
    public final boolean e;
    public final ti9 f;
    public final npa g;
    public final jge h;
    public final c43 i;
    public final ash j;

    public urh(String str, String str2, ArrayList arrayList, t50 t50Var, boolean z, ti9 ti9Var, npa npaVar, jge jgeVar, c43 c43Var, ash ashVar) {
        t50Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = t50Var;
        this.e = z;
        this.f = ti9Var;
        this.g = npaVar;
        this.h = jgeVar;
        this.i = c43Var;
        this.j = ashVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof urh)) {
            return false;
        }
        urh urhVar = (urh) obj;
        return this.a.equals(urhVar.a) && this.b.equals(urhVar.b) && this.c.equals(urhVar.c) && Intrinsics.f(this.d, urhVar.d) && this.e == urhVar.e && this.f.equals(urhVar.f) && Intrinsics.f(this.g, urhVar.g) && this.h.equals(urhVar.h) && this.i.equals(urhVar.i) && this.j.equals(urhVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + jg3.b((this.d.hashCode() + jwo.c(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31)) * 31, 31, this.e)) * 31;
        npa npaVar = this.g;
        return this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((iHashCode + (npaVar == null ? 0 : npaVar.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LayerDefinition(id=", csh.a(this.a), ", primaryUid=", c60.a(this.b), ", historicalUids=");
        sbW.append(this.c);
        sbW.append(", supportLevel=");
        sbW.append(this.d);
        sbW.append(", is3dAvailable=");
        sbW.append(this.e);
        sbW.append(", display=");
        sbW.append(this.f);
        sbW.append(", entitlement=");
        sbW.append(this.g);
        sbW.append(", gating=");
        sbW.append(this.h);
        sbW.append(", renderConfig=");
        sbW.append(this.i);
        sbW.append(", download=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
