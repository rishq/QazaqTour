package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xto {
    public final f7w a;
    public final f7w b;
    public final float c;
    public final int d;
    public final f7w e;

    public xto(f7w f7wVar, f7w f7wVar2, float f, int i, f7w f7wVar3) {
        f7wVar.getClass();
        f7wVar2.getClass();
        f7wVar3.getClass();
        this.a = f7wVar;
        this.b = f7wVar2;
        this.c = f;
        this.d = i;
        this.e = f7wVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xto)) {
            return false;
        }
        xto xtoVar = (xto) obj;
        return this.a == xtoVar.a && this.b == xtoVar.b && Float.compare(this.c, xtoVar.c) == 0 && this.d == xtoVar.d && this.e == xtoVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + d6e.a(this.d, h18.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), 31);
    }

    public final String toString() {
        return "PageFrame(lower=" + this.a + ", upper=" + this.b + ", travel=" + this.c + ", top=" + this.d + ", drawState=" + this.e + ")";
    }
}
