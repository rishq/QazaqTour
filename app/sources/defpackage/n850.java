package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n850 extends l540 implements le40 {
    public final String b;
    public final x550 c;
    public final b650 d;
    public final pa50 e;

    public n850(String str, x550 x550Var, b650 b650Var, pa50 pa50Var) {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        this.b = str;
        this.c = x550Var;
        this.d = b650Var;
        this.e = pa50Var;
    }

    @Override // defpackage.le40
    public final String A() {
        String strC;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            strC = b650Var.c("price");
        }
        return strC;
    }

    @Override // defpackage.le40
    public final List I() {
        List list;
        yn50 yn50Var;
        List list2;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            list = b650Var.f;
        }
        if (!list.isEmpty()) {
            synchronized (b650Var) {
                yn50Var = b650Var.g;
            }
            if (yn50Var != null) {
                b650 b650Var2 = this.d;
                synchronized (b650Var2) {
                    list2 = b650Var2.f;
                }
                return list2;
            }
        }
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.le40
    public final String J() {
        String strC;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            strC = b650Var.c("store");
        }
        return strC;
    }

    @Override // defpackage.le40
    public final void R2(Bundle bundle) {
        if (((Boolean) qb40.d.c.a(xa40.Ac)).booleanValue()) {
            x550 x550Var = this.c;
            gt40 gt40VarM = x550Var.k.m();
            if (gt40VarM == null) {
                zvz.T("Video webview is null");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                for (String str : bundle.keySet()) {
                    jSONObject.put(str, bundle.get(str));
                }
                x550Var.j.execute(new z250(gt40VarM, jSONObject, (byte) 1));
            } catch (JSONException e) {
                zvz.U("Error reading event signals", e);
            }
        }
    }

    @Override // defpackage.le40
    public final hd40 a() {
        hd40 hd40Var;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            hd40Var = b650Var.s;
        }
        return hd40Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        List list;
        hd40 hd40Var;
        double d;
        String strC;
        String strC2;
        h7g h7gVar;
        List list2;
        yn50 yn50Var;
        fd40 fd40Var;
        boolean zT;
        int i2 = 0;
        je40 je40Var = null;
        v350 v350Var = null;
        switch (i) {
            case 2:
                String strB = this.d.b();
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 3:
                b650 b650Var = this.d;
                synchronized (b650Var) {
                    list = b650Var.e;
                }
                parcel2.writeNoException();
                parcel2.writeList(list);
                return true;
            case 4:
                String strQ = this.d.q();
                parcel2.writeNoException();
                parcel2.writeString(strQ);
                return true;
            case 5:
                b650 b650Var2 = this.d;
                synchronized (b650Var2) {
                    hd40Var = b650Var2.s;
                }
                parcel2.writeNoException();
                m540.e(parcel2, hd40Var);
                return true;
            case 6:
                String strR = this.d.r();
                parcel2.writeNoException();
                parcel2.writeString(strR);
                return true;
            case 7:
                String strP = this.d.p();
                parcel2.writeNoException();
                parcel2.writeString(strP);
                return true;
            case 8:
                b650 b650Var3 = this.d;
                synchronized (b650Var3) {
                    d = b650Var3.r;
                }
                parcel2.writeNoException();
                parcel2.writeDouble(d);
                return true;
            case 9:
                b650 b650Var4 = this.d;
                synchronized (b650Var4) {
                    strC = b650Var4.c("store");
                }
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 10:
                b650 b650Var5 = this.d;
                synchronized (b650Var5) {
                    strC2 = b650Var5.c("price");
                }
                parcel2.writeNoException();
                parcel2.writeString(strC2);
                return true;
            case 11:
                zf50 zf50VarI = this.d.i();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarI);
                return true;
            case 12:
                String str = this.b;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                this.c.p();
                parcel2.writeNoException();
                return true;
            case 14:
                dd40 dd40VarJ = this.d.j();
                parcel2.writeNoException();
                m540.e(parcel2, dd40VarJ);
                return true;
            case 15:
                Bundle bundle = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                x550 x550Var = this.c;
                synchronized (x550Var) {
                    x550Var.l.f(bundle);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                boolean zI = this.c.i(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(zI ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                x550 x550Var2 = this.c;
                synchronized (x550Var2) {
                    x550Var2.l.p(bundle3);
                }
                parcel2.writeNoException();
                return true;
            case 18:
                h7g h7gVarO = o();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarO);
                return true;
            case 19:
                b650 b650Var6 = this.d;
                synchronized (b650Var6) {
                    h7gVar = b650Var6.q;
                }
                parcel2.writeNoException();
                m540.e(parcel2, h7gVar);
                return true;
            case 20:
                Bundle bundleH = this.d.h();
                parcel2.writeNoException();
                m540.d(parcel2, bundleH);
                return true;
            case 21:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    je40Var = iInterfaceQueryLocalInterface instanceof je40 ? (je40) iInterfaceQueryLocalInterface : new je40(strongBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener", (byte) 3);
                }
                m540.b(parcel);
                c4(je40Var);
                parcel2.writeNoException();
                return true;
            case 22:
                x550 x550Var3 = this.c;
                synchronized (x550Var3) {
                    x550Var3.l.e();
                }
                parcel2.writeNoException();
                return true;
            case 23:
                List listI = I();
                parcel2.writeNoException();
                parcel2.writeList(listI);
                return true;
            case 24:
                b650 b650Var7 = this.d;
                synchronized (b650Var7) {
                    list2 = b650Var7.f;
                }
                if (!list2.isEmpty()) {
                    synchronized (b650Var7) {
                        yn50Var = b650Var7.g;
                    }
                    if (yn50Var != null) {
                        i2 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(i2);
                return true;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                s550 s550VarB4 = yn50.b4(parcel.readStrongBinder());
                m540.b(parcel);
                d4(s550VarB4);
                parcel2.writeNoException();
                return true;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    v350Var = iInterfaceQueryLocalInterface2 instanceof v350 ? (v350) iInterfaceQueryLocalInterface2 : new v350(strongBinder2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener", (byte) 3);
                }
                m540.b(parcel);
                b4(v350Var);
                parcel2.writeNoException();
                return true;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                x550 x550Var4 = this.c;
                synchronized (x550Var4) {
                    x550Var4.l.D();
                }
                parcel2.writeNoException();
                return true;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                x550 x550Var5 = this.c;
                synchronized (x550Var5) {
                    c750 c750Var = x550Var5.u;
                    if (c750Var == null) {
                        zvz.R("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                    } else {
                        x550Var5.j.execute(new m62(x550Var5, c750Var instanceof j650, (byte) 4));
                    }
                }
                parcel2.writeNoException();
                return true;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                z550 z550Var = this.c.C;
                synchronized (z550Var) {
                    fd40Var = z550Var.a;
                }
                parcel2.writeNoException();
                m540.e(parcel2, fd40Var);
                return true;
            case 30:
                x550 x550Var6 = this.c;
                synchronized (x550Var6) {
                    zT = x550Var6.l.t();
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(zT ? 1 : 0);
                return true;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                vd50 vd50VarF = f();
                parcel2.writeNoException();
                m540.e(parcel2, vd50VarF);
                return true;
            case 32:
                na50 na50VarB4 = ix50.b4(parcel.readStrongBinder());
                m540.b(parcel);
                try {
                    if (!na50VarB4.d()) {
                        this.e.b();
                    }
                    break;
                } catch (RemoteException e) {
                    zvz.S("Error in making CSI ping for reporting paid event callback", e);
                }
                x550 x550Var7 = this.c;
                synchronized (x550Var7) {
                    x550Var7.D.b.set(na50VarB4);
                }
                parcel2.writeNoException();
                return true;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                Bundle bundle4 = (Bundle) m540.a(parcel, Bundle.CREATOR);
                m540.b(parcel);
                R2(bundle4);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final void b4(v350 v350Var) {
        x550 x550Var = this.c;
        synchronized (x550Var) {
            x550Var.l.i(v350Var);
        }
    }

    @Override // defpackage.le40
    public final double c() {
        double d;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            d = b650Var.r;
        }
        return d;
    }

    public final void c4(je40 je40Var) {
        x550 x550Var = this.c;
        synchronized (x550Var) {
            x550Var.l.c(je40Var);
        }
    }

    public final void d4(s550 s550Var) {
        x550 x550Var = this.c;
        synchronized (x550Var) {
            x550Var.l.s(s550Var);
        }
    }

    @Override // defpackage.le40
    public final dd40 e() {
        return this.d.j();
    }

    @Override // defpackage.le40
    public final vd50 f() {
        if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue()) {
            return this.c.f;
        }
        return null;
    }

    @Override // defpackage.le40
    public final List f0() {
        List list;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            list = b650Var.e;
        }
        return list;
    }

    @Override // defpackage.le40
    public final zf50 h() {
        return this.d.i();
    }

    @Override // defpackage.le40
    public final h7g m() {
        h7g h7gVar;
        b650 b650Var = this.d;
        synchronized (b650Var) {
            h7gVar = b650Var.q;
        }
        return h7gVar;
    }

    @Override // defpackage.le40
    public final h7g o() {
        return new ngn(this.c);
    }

    @Override // defpackage.le40
    public final String q() {
        return this.d.b();
    }

    @Override // defpackage.le40
    public final String r() {
        return this.d.p();
    }

    @Override // defpackage.le40
    public final String s() {
        return this.d.r();
    }

    @Override // defpackage.le40
    public final String u() {
        return this.d.q();
    }
}
