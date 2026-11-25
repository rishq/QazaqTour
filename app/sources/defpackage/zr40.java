package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zr40 extends x0 {
    public final gt40 d;
    public final ds40 e;
    public final String f;
    public final String[] g;

    public zr40(gt40 gt40Var, ds40 ds40Var, String str, String[] strArr) {
        super((byte) 18);
        this.d = gt40Var;
        this.e = ds40Var;
        this.f = str;
        this.g = strArr;
        g470.A.y.c.add(this);
    }

    @Override // defpackage.x0
    public final void A1() {
        try {
            this.e.q(this.f, this.g);
        } finally {
            m170.l.post(new o340(this, (byte) 12));
        }
    }

    @Override // defpackage.x0
    public final lpi B1() {
        return (((Boolean) qb40.d.c.a(xa40.V1)).booleanValue() && (this.e instanceof ms40)) ? qp40.f.b(new mh9(this, (byte) 9)) : super.B1();
    }
}
