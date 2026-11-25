package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f750 implements sl60 {
    public final /* synthetic */ byte a;
    public final tnt b;

    public /* synthetic */ f750(tnt tntVar, byte b) {
        this.a = b;
        this.b = tntVar;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        tnt tntVar = this.b;
        switch (b) {
            case 0:
                return (bj40) tntVar.d;
            case 1:
                return (cj40) tntVar.c;
            default:
                return (ej40) tntVar.b;
        }
    }
}
