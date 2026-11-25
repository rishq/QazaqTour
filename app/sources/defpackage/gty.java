package defpackage;

import android.os.StatFs;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gty implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qty c;

    public /* synthetic */ gty(qty qtyVar, byte b) {
        this.b = b;
        this.c = qtyVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws q2 {
        byte b = this.b;
        qty qtyVar = this.c;
        switch (b) {
            case 0:
                if (uq50.p(qtyVar.e)) {
                    return qtyVar.d().z().a();
                }
                throw new q2((byte) 10);
            case 1:
                StatFs statFs = new StatFs(qtyVar.b);
                y.e(qtyVar.d, cy3.i(statFs.getAvailableBytes(), "Found ", " free space for storage path ", qtyVar.b));
                return Long.valueOf(statFs.getAvailableBytes());
            default:
                return (Map) khg.x0(qtyVar.d().z().a, true, false, new ij((byte) 19));
        }
    }
}
