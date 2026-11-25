package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dor b;

    public /* synthetic */ f18(dor dorVar, byte b) {
        this.a = b;
        this.b = dorVar;
    }

    public final zdk a(mr4 mr4Var, Set set) {
        byte b = this.a;
        dor dorVar = this.b;
        switch (b) {
            case 0:
                sx7 sx7Var = (sx7) ((e08) dorVar).d;
                g18 g18Var = (g18) sx7Var.v.get();
                sx7Var.getClass();
                return new zdk(mr4Var, set, g18Var, new pv5(new nv5()));
            default:
                j18 j18Var = (j18) ((e08) dorVar).d;
                g18 g18Var2 = (g18) j18Var.X.get();
                j18Var.getClass();
                return new zdk(mr4Var, set, g18Var2, new pv5(new nv5()));
        }
    }
}
