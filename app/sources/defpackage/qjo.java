package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qjo implements pjo {
    public final ysy a;
    public final String b;
    public final tio c;

    public qjo(ysy ysyVar, String str, tio tioVar) {
        this.a = ysyVar;
        this.b = str;
        this.c = tioVar;
    }

    @Override // defpackage.pjo
    public final xio a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qjo)) {
            return false;
        }
        qjo qjoVar = (qjo) obj;
        return this.a.equals(qjoVar.a) && this.b.equals(qjoVar.b) && Double.compare(0.55d, 0.55d) == 0 && this.c.equals(qjoVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + jg3.a(0.55d, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "TimeScrubbedWeatherRaster(tiles=" + this.a + ", layerId=" + this.b + ", designedOpacity=0.55, parameterSpec=" + this.c + ")";
    }
}
