package defpackage;

import com.google.android.gms.measurement.internal.zzo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class go60 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public /* synthetic */ zzo c;
    public /* synthetic */ zn60 d;

    public go60(zn60 zn60Var, zzo zzoVar) {
        this.c = zzoVar;
        this.d = zn60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                zn60 zn60Var = this.d;
                zzo zzoVar = this.c;
                ax60 ax60Var = zn60Var.b;
                ax60Var.e0();
                ax60Var.Y(zzoVar);
                break;
            default:
                ax60 ax60Var2 = this.d.b;
                ax60Var2.e0();
                zzo zzoVar2 = this.c;
                ax60Var2.m().S1();
                ax60Var2.f0();
                cn1.u(zzoVar2.b);
                ax60Var2.i(zzoVar2);
                break;
        }
    }

    public /* synthetic */ go60() {
    }
}
