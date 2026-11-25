package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jru {
    public final a6x a;
    public final mr4 b;
    public final usu c;
    public final ybp d;
    public final zt9 e;
    public final vhi f;
    public final i550 g;
    public final ofy h;
    public final io6 i;

    public jru(a6x a6xVar, mr4 mr4Var, usu usuVar, ybp ybpVar, zt9 zt9Var, vhi vhiVar, i550 i550Var, ofy ofyVar, io6 io6Var) {
        ybpVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.a = a6xVar;
        this.b = mr4Var;
        this.c = usuVar;
        this.d = ybpVar;
        this.e = zt9Var;
        this.f = vhiVar;
        this.g = i550Var;
        this.h = ofyVar;
        this.i = io6Var;
    }

    public final void a() {
        a6x a6xVar = this.a;
        dru druVar = ((tsu) a6xVar.U4()).g;
        if (druVar != null) {
            boolean z = druVar instanceof zqu;
            i550 i550Var = this.g;
            if (z) {
                i550Var.s(yl0.RemoveDownloadedArea, wl0.KeepAreaDownload);
            } else if (druVar instanceof tqu) {
                i550Var.s(yl0.DownloadInProgress, wl0.ProceedWithAreaDownload);
            }
        }
        a6xVar.I4(new gru(this, (byte) 0));
    }

    public final void b(Function1 function1) {
        this.a.I4(new gru(this, (byte) 0));
        ln1.f0(this.b, null, null, new gmq((Object) this, false, (Object) function1, (Continuation) null, (byte) 26), 3);
    }

    public final void c(dru druVar) {
        i550 i550Var = this.g;
        kx50 kx50Var = (kx50) i550Var.d;
        hz0 hz0Var = (hz0) i550Var.c;
        if (druVar instanceof zqu) {
            hz0Var.b(new c02(yl0.RemoveDownloadedArea, kx50Var.m().a.getAnalyticsValue()));
        } else if (druVar instanceof tqu) {
            hz0Var.b(new c02(yl0.DownloadInProgress, kx50Var.m().a.getAnalyticsValue()));
        }
        this.a.I4(new lgt(this, druVar, (byte) 26));
    }
}
