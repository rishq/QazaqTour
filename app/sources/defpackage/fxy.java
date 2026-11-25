package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fxy extends x0 {
    public final StringBuilder d;
    public String e;
    public final StringBuilder f;
    public final StringBuilder g;
    public boolean h;

    public fxy() {
        super((byte) 15);
        this.d = new StringBuilder();
        this.e = null;
        this.f = new StringBuilder();
        this.g = new StringBuilder();
        this.h = false;
        this.c = kxy.Doctype;
    }

    @Override // defpackage.x0
    public final String toString() {
        return "<!doctype " + this.d.toString() + ">";
    }

    @Override // defpackage.x0
    public final void x1() {
        x0.y1(this.d);
        this.e = null;
        x0.y1(this.f);
        x0.y1(this.g);
        this.h = false;
    }
}
