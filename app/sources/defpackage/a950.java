package defpackage;

import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a950 implements yf40 {
    public final n150 b;
    public final zzbvb c;
    public final String d;
    public final String e;

    public a950(n150 n150Var, fp50 fp50Var) {
        this.b = n150Var;
        this.c = fp50Var.l;
        this.d = fp50Var.j;
        this.e = fp50Var.k;
    }

    @Override // defpackage.yf40
    public final void T(zzbvb zzbvbVar) {
        int i;
        String str;
        zzbvb zzbvbVar2 = this.c;
        if (zzbvbVar2 != null) {
            zzbvbVar = zzbvbVar2;
        }
        if (zzbvbVar != null) {
            str = zzbvbVar.b;
            i = zzbvbVar.c;
        } else {
            i = 1;
            str = "";
        }
        qm40 qm40Var = new qm40(str, i);
        n150 n150Var = this.b;
        n150Var.getClass();
        n150Var.R1(new hys(qm40Var, this.d, this.e, (byte) 28));
    }

    @Override // defpackage.yf40
    public final void n() {
        this.b.R1(new sju((byte) 20));
    }

    @Override // defpackage.yf40
    public final void p() {
        this.b.R1(new igu((byte) 20));
    }
}
