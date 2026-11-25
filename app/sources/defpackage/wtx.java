package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wtx implements s96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wtx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.s96
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kv2 kv2Var = (kv2) obj;
                for (Map.Entry entry : ((Map) obj2).entrySet()) {
                    int i = kv2Var.b - ((fu2) entry.getKey()).f;
                    if (((fu2) entry.getKey()).g) {
                        i = -i;
                    }
                    int i2 = io00.i(i);
                    otx otxVar = (otx) entry.getValue();
                    otxVar.getClass();
                    egj.b0(new ra6(otxVar, i2, -1));
                }
                break;
            case 1:
                v90 v90Var = (v90) obj2;
                chj.D("SurfaceViewImpl", "Safe to release surface.");
                if (v90Var != null) {
                    v90Var.h();
                }
                break;
            default:
                ((tw3) obj2).a((jv2) obj);
                break;
        }
    }
}
