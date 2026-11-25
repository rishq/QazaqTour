package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p1x implements q1x {
    public final ArrayList a;

    public p1x(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.q1x
    public final boolean a() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p1x) && this.a.equals(((p1x) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return coi.j("Stacked(stampShareItems=", ", hasTransparency=false)", this.a);
    }
}
