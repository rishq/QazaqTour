package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ooh implements poh {
    public final tfg a;
    public final bgg b;
    public final boolean c;
    public final boolean d;

    public ooh(tfg tfgVar, bgg bggVar) {
        this.a = tfgVar;
        this.b = bggVar;
        Set set = bggVar.b;
        this.c = set.size() == tfgVar.b.size();
        this.d = set.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ooh)) {
            return false;
        }
        ooh oohVar = (ooh) obj;
        return this.a.equals(oohVar.a) && this.b.equals(oohVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Show(managers=" + this.a + ", selectedIds=" + this.b + ")";
    }
}
