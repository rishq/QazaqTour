package defpackage;

import com.google.android.gms.internal.location.zzk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w850 extends vy60 {
    public final /* synthetic */ byte c = 1;
    public final /* synthetic */ hey d;
    public final /* synthetic */ Object e;

    public w850(hey heyVar, ig50 ig50Var) {
        this.d = heyVar;
        this.e = ig50Var;
    }

    @Override // defpackage.b070
    public final void c() {
        switch (this.c) {
            case 0:
                break;
            default:
                ((ig50) this.e).E3();
                break;
        }
    }

    @Override // defpackage.b070
    public final void d1(zzk zzkVar) {
        byte b = this.c;
        hey heyVar = this.d;
        switch (b) {
            case 0:
                e78.R(zzkVar.b, this.e, heyVar);
                break;
            default:
                e78.R(zzkVar.b, null, heyVar);
                break;
        }
    }

    public w850(Boolean bool, hey heyVar) {
        this.e = bool;
        this.d = heyVar;
    }

    private final void n3() {
    }
}
