package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x3j {
    public final f8j a;
    public final id20 b;
    public final imk c;
    public final imk d;

    public x3j(f8j f8jVar, id20 id20Var, imk imkVar, imk imkVar2) {
        this.a = f8jVar;
        this.b = id20Var;
        this.c = imkVar;
        this.d = imkVar2;
    }

    public final id20 a(id20 id20Var) {
        id20Var.getClass();
        return szi.c0(this.c.h(szi.c0(id20Var.v(this.b))));
    }

    public final id20 b(id20 id20Var) {
        id20Var.getClass();
        return szi.c0(this.b.x(szi.c0(this.d.h(id20Var))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3j)) {
            return false;
        }
        x3j x3jVar = (x3j) obj;
        return this.a.equals(x3jVar.a) && this.b.equals(x3jVar.b) && this.c.equals(x3jVar.c) && this.d.equals(x3jVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LocalCartesianFrame(location=" + this.a + ", originTranslation=" + this.b + ", rotationMatrix=" + this.c + ", inverseRotationMatrix=" + this.d + ")";
    }
}
