package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lex {
    public final tfg a;
    public final String b;
    public final tfg c;
    public final tfg d;
    public final int e;
    public final tfg f;
    public final int g;
    public final tfg h;
    public final tfg i;
    public final tfg j;
    public final tfg k;
    public final tfg l;
    public final tfg m;
    public final tfg n;
    public final tfg o;
    public final tfg p;
    public final String q;

    public lex(tfg tfgVar, String str, tfg tfgVar2, tfg tfgVar3, int i, tfg tfgVar4, int i2, tfg tfgVar5, tfg tfgVar6, tfg tfgVar7, tfg tfgVar8, tfg tfgVar9, tfg tfgVar10, tfg tfgVar11, tfg tfgVar12, tfg tfgVar13, String str2) {
        this.a = tfgVar;
        this.b = str;
        this.c = tfgVar2;
        this.d = tfgVar3;
        this.e = i;
        this.f = tfgVar4;
        this.g = i2;
        this.h = tfgVar5;
        this.i = tfgVar6;
        this.j = tfgVar7;
        this.k = tfgVar8;
        this.l = tfgVar9;
        this.m = tfgVar10;
        this.n = tfgVar11;
        this.o = tfgVar12;
        this.p = tfgVar13;
        this.q = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lex)) {
            return false;
        }
        lex lexVar = (lex) obj;
        return this.a.equals(lexVar.a) && this.b.equals(lexVar.b) && this.c.equals(lexVar.c) && this.d.equals(lexVar.d) && this.e == lexVar.e && this.f.equals(lexVar.f) && this.g == lexVar.g && this.h.equals(lexVar.h) && this.i.equals(lexVar.i) && this.j.equals(lexVar.j) && this.k.equals(lexVar.k) && this.l.equals(lexVar.l) && this.m.equals(lexVar.m) && this.n.equals(lexVar.n) && this.o.equals(lexVar.o) && this.p.equals(lexVar.p) && this.q.equals(lexVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(fbu.b(d6e.a(this.g, fbu.b(d6e.a(this.e, fbu.b(fbu.b(fbu.a(this.a.b.hashCode() * 31, 31, this.b), 31, this.c.b), 31, this.d.b), 31), 31, this.f.b), 31), 31, this.h.b), 31, this.i.b), 31, this.j.b), 31, this.k.b), 31, this.l.b), 31, this.m.b), 31, this.n.b), 31, this.o.b), 31, this.p.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(summary=");
        sb.append(this.a);
        sb.append(", disclaimer=");
        sb.append(this.b);
        sb.append(", expectations=");
        sb.append(this.c);
        sb.append(", styles=");
        sb.append(this.d);
        sb.append(", truncatedStyleCount=");
        sb.append(this.e);
        sb.append(", tilesets=");
        sb.append(this.f);
        sb.append(", truncatedTilesetCount=");
        sb.append(this.g);
        sb.append(", stylePacks=");
        sb.append(this.h);
        sb.append(", idDisagreements=");
        sb.append(this.i);
        sb.append(", duplicateStylePacks=");
        sb.append(this.j);
        sb.append(", danglingStylePacks=");
        sb.append(this.k);
        sb.append(", assetsServedOverLocalhost=");
        sb.append(this.l);
        sb.append(", uncappedTilesets=");
        sb.append(this.m);
        sb.append(", orphanedTilesets=");
        sb.append(this.n);
        sb.append(", notCached=");
        sb.append(this.o);
        sb.append(", readErrors=");
        sb.append(this.p);
        sb.append(", plainTextReport=");
        return u.p(sb, this.q, ")");
    }
}
