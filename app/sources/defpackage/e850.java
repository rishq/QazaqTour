package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e850 extends l540 implements IInterface {
    public final String b;
    public final x550 c;
    public final b650 d;

    public e850(String str, x550 x550Var, b650 b650Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        this.b = str;
        this.c = x550Var;
        this.d = b650Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        List list;
        hd40 hd40Var;
        double d;
        String strC;
        String strC2;
        h7g h7gVar;
        x550 x550Var = this.c;
        b650 b650Var = this.d;
        switch (i) {
            case 2:
                ngn ngnVar = new ngn(x550Var);
                parcel2.writeNoException();
                m540.e(parcel2, ngnVar);
                return true;
            case 3:
                String strB = b650Var.b();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 4:
                synchronized (b650Var) {
                    list = b650Var.e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String strQ = b650Var.q();
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 6:
                synchronized (b650Var) {
                    hd40Var = b650Var.s;
                }
                parcel2.writeNoException();
                m540.e(parcel2, hd40Var);
                return true;
            case 7:
                String strR = b650Var.r();
                parcel2.writeNoException();
                parcel2.writeString(strR);
                return true;
            case 8:
                synchronized (b650Var) {
                    d = b650Var.r;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d);
                return true;
            case 9:
                synchronized (b650Var) {
                    strC = b650Var.c("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 10:
                synchronized (b650Var) {
                    strC2 = b650Var.c("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(strC2);
                return true;
            case 11:
                Bundle bundleH = b650Var.h();
                parcel2.writeNoException();
                m540.d(parcel2, bundleH);
                return true;
            case 12:
                x550Var.p();
                parcel2.writeNoException();
                return true;
            case 13:
                zf50 zf50VarI = b650Var.i();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarI);
                return true;
            case 14:
                Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                synchronized (x550Var) {
                    x550Var.l.f(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                boolean zI = x550Var.i(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zI ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                synchronized (x550Var) {
                    x550Var.l.p(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 17:
                dd40 dd40VarJ = b650Var.j();
                parcel2.writeNoException();
                m540.e(parcel2, dd40VarJ);
                return true;
            case 18:
                synchronized (b650Var) {
                    h7gVar = b650Var.q;
                }
                parcel2.writeNoException();
                m540.e(parcel2, h7gVar);
                return true;
            case 19:
                String str = this.b;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
