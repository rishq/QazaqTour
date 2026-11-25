package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kt5 {
    public final ExecutorService a = szr.r(false);
    public final ExecutorService b = szr.r(true);
    public final zgx c = new zgx(1);
    public final ga30 d;
    public final un8 e;

    public kt5(s0f s0fVar) {
        ga30 fa30Var = (w830) s0fVar.c;
        if (fa30Var == null) {
            String str = ga30.a;
            fa30Var = new fa30();
        }
        this.d = fa30Var;
        this.e = new un8((byte) 1);
    }
}
