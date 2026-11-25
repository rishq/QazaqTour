package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g850 extends l540 implements IInterface {
    public final String b;
    public final x550 c;
    public final b650 d;

    public g850(String str, x550 x550Var, b650 b650Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
        this.b = str;
        this.c = x550Var;
        this.d = b650Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        List list;
        hd40 hd40Var;
        h7g h7gVar;
        switch (i) {
            case 2:
                ngn ngnVar = new ngn(this.c);
                parcel2.writeNoException();
                m540.e(parcel2, ngnVar);
                return true;
            case 3:
                String strB = this.d.b();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 4:
                b650 b650Var = this.d;
                synchronized (b650Var) {
                    list = b650Var.e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 5:
                String strQ = this.d.q();
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 6:
                b650 b650Var2 = this.d;
                synchronized (b650Var2) {
                    hd40Var = b650Var2.t;
                }
                parcel2.writeNoException();
                m540.e(parcel2, hd40Var);
                return true;
            case 7:
                String strR = this.d.r();
                parcel2.writeNoException();
                parcel2.writeString(strR);
                return true;
            case 8:
                String strP = this.d.p();
                parcel2.writeNoException();
                parcel2.writeString(strP);
                return true;
            case 9:
                Bundle bundleH = this.d.h();
                parcel2.writeNoException();
                m540.d(parcel2, bundleH);
                return true;
            case 10:
                this.c.p();
                parcel2.writeNoException();
                return true;
            case 11:
                zf50 zf50VarI = this.d.i();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarI);
                return true;
            case 12:
                Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                x550 x550Var = this.c;
                synchronized (x550Var) {
                    x550Var.l.f(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                boolean zI = this.c.i(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zI ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                x550 x550Var2 = this.c;
                synchronized (x550Var2) {
                    x550Var2.l.p(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                dd40 dd40VarJ = this.d.j();
                parcel2.writeNoException();
                m540.e(parcel2, dd40VarJ);
                return true;
            case 16:
                b650 b650Var3 = this.d;
                synchronized (b650Var3) {
                    h7gVar = b650Var3.q;
                }
                parcel2.writeNoException();
                m540.e(parcel2, h7gVar);
                return true;
            case 17:
                String str = this.b;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
