package defpackage;

import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tn40 extends pn40 {
    public final /* synthetic */ byte b;
    public final d0f c;
    public final Object d;

    public /* synthetic */ tn40(d0f d0fVar, Object obj, byte b) {
        this.b = b;
        this.c = d0fVar;
        this.d = obj;
    }

    @Override // defpackage.qn40
    public final void f() {
        co40 co40Var;
        byte b = this.b;
        Object obj = this.d;
        d0f d0fVar = this.c;
        switch (b) {
            case 0:
                gc50 gc50Var = (gc50) d0fVar;
                if (gc50Var != null) {
                    gc50Var.O0((sn40) obj);
                }
                break;
            default:
                gc50 gc50Var2 = (gc50) d0fVar;
                if (gc50Var2 != null && (co40Var = (co40) obj) != null) {
                    gc50Var2.O0(co40Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.qn40
    public final void l(zze zzeVar) {
        byte b = this.b;
        d0f d0fVar = this.c;
        switch (b) {
            case 0:
                gc50 gc50Var = (gc50) d0fVar;
                if (gc50Var != null) {
                    gc50Var.N0(zzeVar.e0());
                }
                break;
            default:
                gc50 gc50Var2 = (gc50) d0fVar;
                if (gc50Var2 != null) {
                    gc50Var2.N0(zzeVar.e0());
                }
                break;
        }
    }

    @Override // defpackage.qn40
    public final void v(int i) {
        byte b = this.b;
    }

    private final void b4(int i) {
    }

    private final void c4(int i) {
    }
}
