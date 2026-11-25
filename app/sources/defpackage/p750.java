package defpackage;

import com.google.android.gms.internal.ads.zzeez;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p750 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y460 b;

    public /* synthetic */ p750(y460 y460Var, byte b) {
        this.a = b;
        this.b = y460Var;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) throws zzeez {
        byte b = this.a;
        y460 y460Var = this.b;
        gt40 gt40Var = (gt40) obj;
        switch (b) {
            case 0:
                if (gt40Var == null || gt40Var.q() == null) {
                    throw new zzeez(1, "Retrieve video view in html5 ad response failed.");
                }
                return y460Var;
            default:
                if (gt40Var != null) {
                    return y460Var;
                }
                throw new zzeez(1, "Retrieve Web View from image ad response failed.");
        }
    }
}
