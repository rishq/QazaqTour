package defpackage;

import com.google.android.gms.measurement.internal.zzo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class no60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zzo c;
    public final /* synthetic */ zn60 d;

    public /* synthetic */ no60(zn60 zn60Var, zzo zzoVar, byte b) {
        this.b = b;
        this.c = zzoVar;
        this.d = zn60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        zzo zzoVar = this.c;
        zn60 zn60Var = this.d;
        switch (b) {
            case 0:
                ax60 ax60Var = zn60Var.b;
                ax60Var.e0();
                ax60Var.S(zzoVar);
                break;
            default:
                ax60 ax60Var2 = zn60Var.b;
                ax60Var2.e0();
                ax60Var2.U(zzoVar);
                break;
        }
    }
}
