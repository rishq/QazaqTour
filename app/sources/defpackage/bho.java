package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bho {
    public final String a;
    public final qlo b;
    public final String c;
    public final ti9 d;
    public final npa e;
    public final jge f;
    public final vgo g;
    public final sjo h;

    public bho(String str, qlo qloVar, String str2, ti9 ti9Var, npa npaVar, jge jgeVar, vgo vgoVar, sjo sjoVar) {
        sjoVar.getClass();
        this.a = str;
        this.b = qloVar;
        this.c = str2;
        this.d = ti9Var;
        this.e = npaVar;
        this.f = jgeVar;
        this.g = vgoVar;
        this.h = sjoVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof bho) {
                bho bhoVar = (bho) obj;
                if (this.a.equals(bhoVar.a) && this.b == bhoVar.b) {
                    String str = bhoVar.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (str == null) {
                        zEquals = false;
                    } else {
                        zEquals = str2.equals(str);
                    }
                    if (zEquals && this.d.equals(bhoVar.d) && Intrinsics.f(this.e, bhoVar.e) && this.f.equals(bhoVar.f) && this.g.equals(bhoVar.g) && Intrinsics.f(this.h, bhoVar.h)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        npa npaVar = this.e;
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode2 + (npaVar != null ? npaVar.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String strA = iho.a(this.a);
        String str = this.c;
        return "OverlayDefinition(id=" + strA + ", overlayType=" + this.b + ", parentId=" + (str == null ? "null" : iho.a(str)) + ", display=" + this.d + ", entitlement=" + this.e + ", gating=" + this.f + ", capabilities=" + this.g + ", renderConfig=" + this.h + ")";
    }
}
