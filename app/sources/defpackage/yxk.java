package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yxk extends aij {
    public final axk b;
    public final axk c;

    public yxk(axk axkVar, axk axkVar2) {
        axkVar.getClass();
        axkVar2.getClass();
        this.b = axkVar;
        this.c = axkVar2;
    }

    @Override // defpackage.aij
    public final sy0 L(cyk cykVar) {
        return new xk(mri.D(this.b), cykVar.a, mri.D(this.c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxk)) {
            return false;
        }
        yxk yxkVar = (yxk) obj;
        return this.b == yxkVar.b && this.c == yxkVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ActivityShareLayoutToggled(fromLayout=" + this.b + ", toLayout=" + this.c + ")";
    }
}
