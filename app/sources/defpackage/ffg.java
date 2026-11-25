package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ffg extends bt8 {
    public final /* synthetic */ byte o = 0;
    public final Object p;

    public ffg(Surface surface) {
        super(bt8.k, 0);
        this.p = surface;
    }

    @Override // defpackage.bt8
    public final lpi f() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case 0:
                return k4q.T((Surface) obj);
            default:
                return ((cux) obj).f;
        }
    }

    public ffg(Surface surface, Size size, int i) {
        super(size, i);
        this.p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffg(cux cuxVar, Size size) {
        super(size, 34);
        this.p = cuxVar;
    }
}
