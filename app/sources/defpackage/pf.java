package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pf implements sf {
    public final ArrayList a;
    public final String b;
    public final int c;

    public pf(String str, ArrayList arrayList) {
        str.getClass();
        this.a = arrayList;
        this.b = str;
        this.c = arrayList.size();
    }

    @Override // defpackage.sf
    public final String a() {
        return this.b;
    }

    @Override // defpackage.sf
    public final boolean b() {
        return true;
    }

    @Override // defpackage.sf
    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pf)) {
            return false;
        }
        pf pfVar = (pf) obj;
        return this.a.equals(pfVar.a) && Intrinsics.f(this.b, pfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LocalImages(localPaths=" + this.a + ", staticMapUrl=" + this.b + ")";
    }
}
