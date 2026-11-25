package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wuo extends xuo {
    public final boolean a;
    public final boolean b;
    public final ArrayList c;
    public final String d;
    public final u8v e;

    public wuo(boolean z, boolean z2, ArrayList arrayList, String str, u8v u8vVar) {
        this.a = z;
        this.b = z2;
        this.c = arrayList;
        this.d = str;
        this.e = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wuo)) {
            return false;
        }
        wuo wuoVar = (wuo) obj;
        return this.a == wuoVar.a && this.b == wuoVar.b && this.c.equals(wuoVar.c) && this.d.equals(wuoVar.d) && Intrinsics.f(this.e, wuoVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(jwo.c(this.c, jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        u8v u8vVar = this.e;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        String strA = a9v.a(this.d);
        StringBuilder sbE = phd.e("TrailList(ranked=", this.a, ", showMap=", this.b, ", trails=");
        sbE.append(this.c);
        sbE.append(", sectionId=");
        sbE.append(strA);
        sbE.append(", eventProperties=");
        sbE.append(this.e);
        sbE.append(")");
        return sbE.toString();
    }
}
