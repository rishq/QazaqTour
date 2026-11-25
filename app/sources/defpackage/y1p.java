package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y1p implements zhe {
    public static final y1p a;
    private static final emv descriptor;

    static {
        y1p y1pVar = new y1p();
        a = y1pVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.parser.PaintJson", y1pVar, 1);
        qjqVar.k("fill-color", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(y8h.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        w8h w8hVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            w8hVar = (w8h) ((ut3) zk5VarB).l(emvVar, 0, y8h.a);
        } else {
            w8h w8hVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    w8hVar2 = (w8h) zk5VarB.l(emvVar, 0, y8h.a);
                    i2 = 1;
                }
            }
            w8hVar = w8hVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new a2p(i, w8hVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        a2p a2pVar = (a2p) obj;
        a2pVar.getClass();
        w8h w8hVar = a2pVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || w8hVar != null) {
            bl5VarB.q(emvVar, 0, y8h.a, w8hVar);
        }
        bl5VarB.a(emvVar);
    }
}
