package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c04 implements c5c, lq10 {
    public final /* synthetic */ byte b;
    public final zgl c;

    public c04(zgl zglVar) {
        this.b = (byte) 1;
        this.c = zglVar;
        er2 er2Var = bey.U0;
        Class cls = (Class) zglVar.b(er2Var, null);
        if (cls != null && !cls.equals(h4r.class)) {
            ea20.i("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        zglVar.n(mq10.g1, oq10.PREVIEW);
        zglVar.n(er2Var, h4r.class);
        er2 er2Var2 = bey.T0;
        if (zglVar.b(er2Var2, null) == null) {
            zglVar.n(er2Var2, h4r.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
        er2 er2Var3 = dcg.E0;
        if (((Integer) zglVar.b(er2Var3, -1)).intValue() == -1) {
            zglVar.n(er2Var3, 2);
        }
    }

    @Override // defpackage.lq10
    public mq10 N() {
        return new k4r(ebo.i(this.c));
    }

    public void a(CaptureRequest.Key key, Object obj, jq5 jq5Var) {
        this.c.l(d04.n0(key), jq5Var, obj);
    }

    @Override // defpackage.c5c
    public final zgl r() {
        switch (this.b) {
            case 0:
                throw null;
            default:
                return this.c;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c04(byte b) {
        this(zgl.j());
        this.b = b;
        switch (b) {
            case 1:
                break;
            default:
                this.c = zgl.j();
                break;
        }
    }
}
