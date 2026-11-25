package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ioh {
    public final tfg a;
    public final bgg b;
    public final boolean c;
    public final poh d;
    public final tfg e;
    public final tfg f;

    public ioh(tfg tfgVar, bgg bggVar, boolean z) {
        this.a = tfgVar;
        this.b = bggVar;
        this.c = z;
        this.d = z ? new ooh(tfgVar, bggVar) : noh.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : tfgVar.b) {
            if (this.b.b.contains(((joh) obj).a)) {
                arrayList.add(obj);
            }
        }
        tfg tfgVarC0 = isg.c0(arrayList);
        this.e = tfgVarC0;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVarC0));
        for (joh johVar : tfgVarC0.b) {
            arrayList2.add(new wor(johVar.a, johVar.c));
        }
        this.f = isg.c0(arrayList2);
    }

    public static ioh a(ioh iohVar, tfg tfgVar, bgg bggVar, boolean z, int i) {
        if ((i & 1) != 0) {
            tfgVar = iohVar.a;
        }
        if ((i & 2) != 0) {
            bggVar = iohVar.b;
        }
        if ((i & 4) != 0) {
            z = iohVar.c;
        }
        iohVar.getClass();
        return new ioh(tfgVar, bggVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ioh)) {
            return false;
        }
        ioh iohVar = (ioh) obj;
        return this.a.equals(iohVar.a) && this.b.equals(iohVar.b) && this.c == iohVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.c(this.b.b, this.a.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LandBoundariesViewState(allLandManagers=");
        sb.append(this.a);
        sb.append(", selectedLandManagerIds=");
        sb.append(this.b);
        sb.append(", showLandManagerSelectionSheet=");
        return u.m(")", sb, this.c);
    }
}
