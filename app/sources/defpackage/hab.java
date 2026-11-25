package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hab implements kab {
    public final String a;
    public final bpy b;
    public final ArrayList c;

    public hab(String str, bpy bpyVar, ArrayList arrayList) {
        this.a = str;
        this.b = bpyVar;
        this.c = arrayList;
    }

    @Override // defpackage.kab
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hab)) {
            return false;
        }
        hab habVar = (hab) obj;
        return this.a.equals(habVar.a) && this.b.equals(habVar.b) && this.c.equals(habVar.c);
    }

    @Override // defpackage.kab
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentedGroup(sectionId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", groups=");
        return jwo.k(")", sb, this.c);
    }
}
