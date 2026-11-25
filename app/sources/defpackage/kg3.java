package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kg3 extends z66 {
    public final /* synthetic */ byte b = 1;

    public kg3(boolean z) {
        super(Boolean.valueOf(z));
    }

    @Override // defpackage.z66
    public final vmh a(z9l z9lVar) {
        switch (this.b) {
            case 0:
                z9lVar.getClass();
                zkh zkhVarD = z9lVar.d();
                zkhVarD.getClass();
                return zkhVarD.t(l5r.BOOLEAN);
            case 1:
                z9lVar.getClass();
                zkh zkhVarD2 = z9lVar.d();
                zkhVarD2.getClass();
                return zkhVarD2.t(l5r.DOUBLE);
            default:
                z9lVar.getClass();
                zkh zkhVarD3 = z9lVar.d();
                zkhVarD3.getClass();
                return zkhVarD3.t(l5r.FLOAT);
        }
    }

    @Override // defpackage.z66
    public String toString() {
        byte b = this.b;
        Object obj = this.a;
        switch (b) {
            case 1:
                return ((Number) obj).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) obj).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ kg3(Object obj) {
        super(obj);
    }

    public kg3(double d) {
        super(Double.valueOf(d));
    }

    public kg3(float f) {
        super(Float.valueOf(f));
    }
}
