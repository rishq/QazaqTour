package defpackage;

import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class met extends ko {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ String c;
    public final /* synthetic */ i23 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public met(AdManagerAdView adManagerAdView, uhl uhlVar, ket ketVar, String str) {
        this.d = adManagerAdView;
        this.e = uhlVar;
        this.f = ketVar;
        this.c = str;
    }

    @Override // defpackage.ko
    public void b(ryi ryiVar) {
        switch (this.b) {
            case 1:
                ((oc50) this.f).h4(oc50.g4(ryiVar), (String) this.e);
                break;
        }
    }

    @Override // defpackage.ko
    public void c() {
        switch (this.b) {
            case 0:
                ((ket) this.f).g();
                break;
        }
    }

    @Override // defpackage.ko, defpackage.pq30
    public void f0() {
        switch (this.b) {
            case 0:
                uhl uhlVar = (uhl) this.e;
                ((ket) this.f).d(new po(b0f.m((qbt) uhlVar.getValue()), this.c, b0f.g((qbt) uhlVar.getValue())));
                break;
        }
    }

    @Override // defpackage.ko
    public final void g() {
        byte b = this.b;
        Object obj = this.e;
        i23 i23Var = this.d;
        switch (b) {
            case 0:
                ((uhl) obj).setValue(((AdManagerAdView) i23Var).getResponseInfo());
                break;
            default:
                String str = this.c;
                ((oc50) this.f).b4(str, (String) obj, (xo) i23Var);
                break;
        }
    }

    public met(oc50 oc50Var, String str, xo xoVar, String str2) {
        this.c = str;
        this.d = xoVar;
        this.e = str2;
        this.f = oc50Var;
    }
}
