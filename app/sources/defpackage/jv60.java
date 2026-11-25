package defpackage;

import android.content.ComponentName;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jv60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hv60 c;

    public /* synthetic */ jv60(hv60 hv60Var, byte b) {
        this.b = b;
        this.c = hv60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        hv60 hv60Var = this.c;
        switch (b) {
            case 0:
                ou60 ou60Var = hv60Var.d;
                ou60Var.f = null;
                ou60Var.l2();
                break;
            default:
                ou60 ou60Var2 = hv60Var.d;
                ComponentName componentName = new ComponentName(((ln60) ou60Var2.c).b, "com.google.android.gms.measurement.AppMeasurementService");
                ou60Var2.S1();
                if (ou60Var2.f != null) {
                    ou60Var2.f = null;
                    ou60Var2.j().p.a(componentName, "Disconnected from device MeasurementService");
                    ou60Var2.S1();
                    ou60Var2.g2();
                }
                break;
        }
    }
}
