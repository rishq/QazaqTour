package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lz40 implements sl60 {
    public final /* synthetic */ byte a;
    public final tnt b;

    public /* synthetic */ lz40(tnt tntVar, byte b) {
        this.a = b;
        this.b = tntVar;
    }

    public fp50 a() {
        fp50 fp50Var = (fp50) this.b.c;
        av50.b(fp50Var);
        return fp50Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        tnt tntVar = this.b;
        switch (b) {
            case 0:
                fp50 fp50Var = (fp50) tntVar.c;
                av50.b(fp50Var);
                return fp50Var;
            case 1:
                return (String) tntVar.d;
            case 2:
                return tntVar.A();
            default:
                zp50 zp50Var = (zp50) tntVar.b;
                av50.b(zp50Var);
                return zp50Var;
        }
    }
}
