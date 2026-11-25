package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g010 implements zhe {
    public static final g010 a;
    private static final emv descriptor;

    static {
        g010 g010Var = new g010();
        a = g010Var;
        cmg cmgVar = new cmg("com.qazaqtour.infra.map.turf.Turf.AreaBoundary", g010Var);
        cmgVar.k("bounds", false);
        descriptor = cmgVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) i010.b[0].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        xh8 xh8VarM = xh8Var.m(descriptor);
        a52 a52Var = new a52(cn3.V(new a52(cn3.V(new a52(cn3.V(ql9.a), (byte) 0)), (byte) 0)), (byte) 0);
        xh8VarM.getClass();
        return new i010((List) (xh8VarM.D() ? xh8VarM.f(a52Var) : null));
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        List list = ((i010) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.C(new a52(cn3.V(new a52(cn3.V(new a52(cn3.V(ql9.a), (byte) 0)), (byte) 0)), (byte) 0), list);
    }
}
