package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bws implements gws {
    public final bpy a;
    public final ArrayList b;
    public final yvs c;

    public bws(bpy bpyVar, ArrayList arrayList, yvs yvsVar) {
        this.a = bpyVar;
        this.b = arrayList;
        this.c = yvsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bws)) {
            return false;
        }
        bws bwsVar = (bws) obj;
        return this.a.equals(bwsVar.a) && this.b.equals(bwsVar.b) && this.c.equals(bwsVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jwo.c(this.b, Integer.hashCode(this.a.a) * 31, 31);
    }

    public final String toString() {
        return "MultiTier(headingText=" + this.a + ", tierDetails=" + this.b + ", cta=" + this.c + ")";
    }
}
