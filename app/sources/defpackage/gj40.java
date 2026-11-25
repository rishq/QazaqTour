package defpackage;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gj40 implements zsk {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zi40 c;
    public final /* synthetic */ lj40 d;

    public /* synthetic */ gj40(lj40 lj40Var, zi40 zi40Var, byte b) {
        this.b = b;
        this.c = zi40Var;
        this.d = lj40Var;
    }

    @Override // defpackage.zsk
    public final void t(uc50 uc50Var) {
        byte b = this.b;
        lj40 lj40Var = this.d;
        zi40 zi40Var = this.c;
        switch (b) {
            case 0:
                try {
                    String canonicalName = lj40Var.b.getClass().getCanonicalName();
                    int i = uc50Var.c;
                    String str = (String) uc50Var.d;
                    zvz.R(canonicalName + "failed to loaded mediation ad: ErrorCode = " + i + ". ErrorMessage = " + str + ". ErrorDomain = " + ((String) uc50Var.e));
                    zi40Var.E0(uc50Var.o());
                    zi40Var.B0(i, str);
                    zi40Var.y(i);
                } catch (RemoteException e) {
                    zvz.U("", e);
                }
                break;
            default:
                try {
                    String canonicalName2 = lj40Var.b.getClass().getCanonicalName();
                    int i2 = uc50Var.c;
                    String str2 = (String) uc50Var.d;
                    zvz.R(canonicalName2 + "failed to load mediation ad: ErrorCode = " + i2 + ". ErrorMessage = " + str2 + ". ErrorDomain = " + ((String) uc50Var.e));
                    zi40Var.E0(uc50Var.o());
                    zi40Var.B0(i2, str2);
                    zi40Var.y(i2);
                } catch (RemoteException e2) {
                    zvz.U("", e2);
                    return;
                }
                break;
        }
    }
}
