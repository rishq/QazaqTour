package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ppo implements zhe {
    public static final ppo a;
    private static final emv descriptor;

    static {
        ppo ppoVar = new ppo();
        a = ppoVar;
        cmg cmgVar = new cmg("com.alltrails.overlays.data.model.OverlaysMetadataResponse", ppoVar);
        cmgVar.k("items", false);
        descriptor = cmgVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{kqo.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list = (List) xh8Var.m(descriptor).f(new a52(dqo.a, (byte) 0));
        qpo qpoVar = kqo.Companion;
        list.getClass();
        return new kqo(list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        List list = ((kqo) obj).a;
        taa taaVarI = taaVar.i(descriptor);
        if (taaVarI == null) {
            return;
        }
        taaVarI.v(new a52(dqo.a, (byte) 0), list);
    }
}
