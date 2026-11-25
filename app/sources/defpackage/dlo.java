package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dlo {
    public static final dlo d = new dlo(uiy.Size100, riy.Size400, viy.Size100);
    public static final dlo e = new dlo(uiy.Size50, uiy.Size300, viy.Size50);
    public final uiy a;
    public final yiy b;
    public final yiy c;

    public dlo(uiy uiyVar, yiy yiyVar, viy viyVar) {
        uiyVar.getClass();
        yiyVar.getClass();
        viyVar.getClass();
        this.a = uiyVar;
        this.b = yiyVar;
        this.c = viyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlo)) {
            return false;
        }
        dlo dloVar = (dlo) obj;
        return this.a == dloVar.a && Intrinsics.f(this.b, dloVar.b) && Intrinsics.f(this.c, dloVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "OverlayStyle(statLabel=" + this.a + ", statValue=" + this.b + ", statUnit=" + this.c + ")";
    }
}
