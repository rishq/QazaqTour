package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tgp implements ehp {
    public final String a;
    public final ArrayList b;

    public tgp(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        bhp bhpVar = bhp.Gallery;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tgp)) {
            return false;
        }
        tgp tgpVar = (tgp) obj;
        return this.a.equals(tgpVar.a) && this.b.equals(tgpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Guides(title=" + tsi.S(this.a) + ", guides=" + this.b + ")";
    }
}
