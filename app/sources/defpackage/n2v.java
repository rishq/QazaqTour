package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n2v {
    public final tfx a;
    public final tfx b;
    public final tfx c;

    public n2v(tfx tfxVar, tfx tfxVar2, tfx tfxVar3) {
        py8 py8Var = py8.d;
        cz8 cz8Var = cz8.d;
        this.a = tfxVar;
        this.b = tfxVar2;
        this.c = tfxVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2v)) {
            return false;
        }
        n2v n2vVar = (n2v) obj;
        if (!this.a.equals(n2vVar.a)) {
            return false;
        }
        py8 py8Var = py8.d;
        if (!this.b.equals(n2vVar.b)) {
            return false;
        }
        cz8 cz8Var = cz8.d;
        return this.c.equals(n2vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((cz8.d.hashCode() + ((this.b.hashCode() + ((py8.d.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SearchBoxColors(restingBackgroundColor=" + this.a + ", focusedBackgroundColor=" + py8.d + ", restingBorderColor=" + this.b + ", focusedBorderColor=" + cz8.d + ", actionIconBackgroundColor=" + this.c + ")";
    }
}
