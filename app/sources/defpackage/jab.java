package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jab implements kab {
    public final String a;
    public final bpy b;
    public final boolean c;

    public jab(String str, bpy bpyVar, boolean z) {
        this.a = str;
        this.b = bpyVar;
        this.c = z;
    }

    @Override // defpackage.kab
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jab)) {
            return false;
        }
        jab jabVar = (jab) obj;
        return this.a.equals(jabVar.a) && this.b.equals(jabVar.b) && this.c == jabVar.c;
    }

    @Override // defpackage.kab
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Toggle(sectionId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", isEnabled=");
        return u.m(")", sb, this.c);
    }
}
