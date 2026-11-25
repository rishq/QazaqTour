package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zj5 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zj5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((y1x) obj).a(null);
                break;
            default:
                lly llyVar = (lly) obj;
                if (llyVar != null) {
                    x5i x5iVar = llyVar.d;
                    if (x5iVar != null) {
                        x5iVar.u(tny.b);
                    }
                    x5i x5iVar2 = llyVar.d;
                    if (x5iVar2 != null) {
                        x5iVar2.y(tny.b);
                    }
                }
                break;
        }
    }
}
