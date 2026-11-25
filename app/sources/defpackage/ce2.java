package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ce2 implements vpi, nyq {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ ce2(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        hpk hpkVar;
        hl8 hl8Var = (hl8) obj;
        ll8 ll8Var = hl8Var.b;
        if (hl8Var == ll8Var.j && (hpkVar = ll8Var.n) != null) {
            ipk ipkVar = (ipk) hpkVar.c;
            ipkVar.s2 = true;
            vd2 vd2Var = ipkVar.g2;
            Handler handler = vd2Var.a;
            if (handler != null) {
                handler.post(new rd2(vd2Var, this.c, (byte) 0));
            }
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        byte b = this.b;
        long j = this.c;
        urt urtVar = (urt) obj;
        switch (b) {
            case 1:
                urtVar.getClass();
                return urtVar.d == j;
            default:
                urtVar.getClass();
                return urtVar.d == j;
        }
    }
}
