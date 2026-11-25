package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zv7 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dw7 c;

    public zv7(dw7 dw7Var, int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        this.b = (byte) 2;
        this.c = dw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        dw7 dw7Var = this.c;
        switch (b) {
            case 0:
                dw7Var.c.getClass();
                break;
            case 1:
                dw7Var.c.getClass();
                break;
            case 2:
                dw7Var.c.getClass();
                break;
            default:
                dw7Var.c.getClass();
                break;
        }
    }

    public /* synthetic */ zv7(dw7 dw7Var, Bundle bundle, byte b) {
        this.b = b;
        this.c = dw7Var;
    }
}
