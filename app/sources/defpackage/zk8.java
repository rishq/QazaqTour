package defpackage;

import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zk8 implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fz0 c;
    public final /* synthetic */ a d;

    public /* synthetic */ zk8(fz0 fz0Var, a aVar, ci8 ci8Var, byte b) {
        this.b = b;
        this.c = fz0Var;
        this.d = aVar;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        a aVar = this.d;
        fz0 fz0Var = this.c;
        gz0 gz0Var = (gz0) obj;
        switch (b) {
            case 0:
                gz0Var.n(fz0Var, aVar);
                break;
            default:
                gz0Var.O(fz0Var, aVar);
                break;
        }
    }
}
