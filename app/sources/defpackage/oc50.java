package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alltrails.alltrails.R;
import com.google.android.gms.ads.nativead.NativeAd;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oc50 extends l540 implements ac50 {
    public final HashMap b;
    public final Context c;
    public final WeakReference d;
    public final fc50 e;
    public final pp40 f;
    public ec50 g;

    public oc50(Context context, WeakReference weakReference, fc50 fc50Var, pp40 pp40Var) {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        this.b = new HashMap();
        this.c = context;
        this.d = weakReference;
        this.e = fc50Var;
        this.f = pp40Var;
    }

    public static to f4() {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        return new to((no) new no((byte) 0).g1(bundle));
    }

    public static String g4(Object obj) {
        qbt qbtVarC;
        vd50 vd50Var;
        if (obj instanceof ryi) {
            qbtVarC = ((ryi) obj).h;
        } else {
            vd50 vd50VarI = null;
            if (obj instanceof o640) {
                try {
                    vd50VarI = ((o640) obj).a.d();
                } catch (RemoteException e) {
                    zvz.Y("#007 Could not call remote method.", e);
                }
                qbtVarC = new qbt(vd50VarI);
            } else if (obj instanceof jyg) {
                try {
                    mo40 mo40Var = ((bh40) ((jyg) obj)).b;
                    if (mo40Var != null) {
                        vd50VarI = mo40Var.a();
                    }
                } catch (RemoteException e2) {
                    zvz.Y("#007 Could not call remote method.", e2);
                }
                qbtVarC = new qbt(vd50VarI);
            } else if (obj instanceof sn40) {
                try {
                    jn40 jn40Var = ((sn40) obj).a;
                    if (jn40Var != null) {
                        vd50VarI = jn40Var.i();
                    }
                } catch (RemoteException e3) {
                    zvz.Y("#007 Could not call remote method.", e3);
                }
                qbtVarC = new qbt(vd50VarI);
            } else if (obj instanceof co40) {
                try {
                    jn40 jn40Var2 = ((co40) obj).a;
                    if (jn40Var2 != null) {
                        vd50VarI = jn40Var2.i();
                    }
                } catch (RemoteException e4) {
                    zvz.Y("#007 Could not call remote method.", e4);
                }
                qbtVarC = new qbt(vd50VarI);
            } else if (obj instanceof xo) {
                qbtVarC = ((xo) obj).getResponseInfo();
            } else {
                if (!(obj instanceof NativeAd)) {
                    return "";
                }
                qbtVarC = ((NativeAd) obj).c();
            }
        }
        if (qbtVarC == null || (vd50Var = qbtVarC.a) == null) {
            return "";
        }
        try {
            return vd50Var.h();
        } catch (RemoteException unused) {
            return "";
        }
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        String string = parcel.readString();
        h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
        h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
        m540.b(parcel);
        b1(string, h7gVarN3, h7gVarN4);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ac50
    public final void b1(String str, h7g h7gVar, h7g h7gVar2) {
        Context context = (Context) ngn.E3(h7gVar);
        ViewGroup viewGroup = (ViewGroup) ngn.E3(h7gVar2);
        if (context == null || viewGroup == null) {
            return;
        }
        HashMap map = this.b;
        Object obj = map.get(str);
        if (obj != null) {
            map.remove(str);
        }
        if (obj instanceof xo) {
            xo xoVar = (xo) obj;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setTag("layout");
            pc50.c(linearLayout, -1, -1);
            linearLayout.setGravity(17);
            linearLayout.addView(xoVar);
            xoVar.setTag("ad_view");
            viewGroup.addView(linearLayout);
            return;
        }
        if (obj instanceof NativeAd) {
            NativeAd nativeAd = (NativeAd) obj;
            lll lllVar = new lll(context);
            lllVar.setTag("ad_view_tag");
            pc50.c(lllVar, -1, -1);
            viewGroup.addView(lllVar);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setTag("layout_tag");
            linearLayout2.setOrientation(1);
            pc50.c(linearLayout2, -1, -1);
            linearLayout2.setBackgroundColor(-1);
            lllVar.addView(linearLayout2);
            Resources resourcesB = g470.A.g.b();
            linearLayout2.addView(pc50.b(context, resourcesB == null ? "Headline" : resourcesB.getString(R.string.native_headline), android.R.style.TextAppearance.Small, -9210245, 0.0f, "headline_header_tag"));
            String strB = nativeAd.b();
            if (strB == null) {
                strB = "";
            }
            View viewB = pc50.b(context, strB, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "headline_tag");
            lllVar.setHeadlineView(viewB);
            linearLayout2.addView(viewB);
            linearLayout2.addView(pc50.b(context, resourcesB == null ? "Body" : resourcesB.getString(R.string.native_body), android.R.style.TextAppearance.Small, -9210245, 0.0f, "body_header_tag"));
            String strA = nativeAd.a();
            if (strA == null) {
                strA = "";
            }
            View viewB2 = pc50.b(context, strA, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "body_tag");
            lllVar.setBodyView(viewB2);
            linearLayout2.addView(viewB2);
            linearLayout2.addView(pc50.b(context, resourcesB == null ? "Media View" : resourcesB.getString(R.string.native_media_view), android.R.style.TextAppearance.Small, -9210245, 0.0f, "media_view_header_tag"));
            vsk vskVar = new vsk(context);
            vskVar.setTag("media_view_tag");
            lllVar.setMediaView(vskVar);
            linearLayout2.addView(vskVar);
            lllVar.setNativeAd(nativeAd);
        }
    }

    public final synchronized void b4(String str, String str2, Object obj) {
        this.b.put(str, obj);
        h4(g4(obj), str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized void c4(String str, String str2, String str3) {
        mo moVar;
        byte b = 0;
        byte b2 = 1;
        switch (str2.hashCode()) {
            case -1999289321:
                if (str2.equals("NATIVE")) {
                    Context contextE4 = e4();
                    cn1.y(contextE4, "context cannot be null");
                    n640 n640Var = ua40.f.b;
                    oi40 oi40Var = new oi40();
                    n640Var.getClass();
                    ul40 ul40Var = (ul40) new f140(n640Var, contextE4, str, oi40Var).d(contextE4, false);
                    try {
                        ul40Var.S3(new ve40(new mxt(this, str, str3), (byte) 1));
                        break;
                    } catch (RemoteException e) {
                        zvz.X("Failed to add google native ad listener", e);
                    }
                    try {
                        ul40Var.V0(new r560(new lyg(this, str3)));
                        break;
                    } catch (RemoteException e2) {
                        zvz.X("Failed to set AdListener.", e2);
                    }
                    try {
                        moVar = new mo(contextE4, ul40Var.c());
                        break;
                    } catch (RemoteException e3) {
                        zvz.U("Failed to build AdLoader.", e3);
                        moVar = new mo(contextE4, new lr50(new bs50()));
                    }
                    moVar.a(f4());
                    return;
                }
                return;
            case -1372958932:
                if (str2.equals("INTERSTITIAL")) {
                    jyg.a(e4(), str, f4(), new hc50(this, str, str3));
                    return;
                }
                return;
            case -428325382:
                if (str2.equals("APP_OPEN_AD")) {
                    o640.a(e4(), str, f4(), new gc50(this, str, str3, b));
                    return;
                }
                return;
            case 543046670:
                if (str2.equals("REWARDED")) {
                    sn40.a(e4(), str, f4(), new gc50(this, str, str3, b2));
                    return;
                }
                return;
            case 1854800829:
                if (str2.equals("REWARDED_INTERSTITIAL")) {
                    co40.a(e4(), str, f4(), new gc50(this, str, str3, (byte) 2));
                    return;
                }
                return;
            case 1951953708:
                if (str2.equals("BANNER")) {
                    xo xoVar = new xo(e4());
                    xoVar.setAdSize(wo.h);
                    xoVar.setAdUnitId(str);
                    xoVar.setAdListener(new met(this, str, xoVar, str3));
                    xoVar.a(f4());
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final synchronized void d4(String str, String str2) {
        Object obj;
        try {
            fc50 fc50Var = this.e;
            gt40 gt40Var = fc50Var.e;
            Activity activityE = (gt40Var == null || gt40Var.z()) ? null : fc50Var.e.e();
            if (activityE != null && (obj = this.b.get(str)) != null) {
                qa40 qa40Var = xa40.b9;
                qb40 qb40Var = qb40.d;
                if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue() || (obj instanceof o640) || (obj instanceof jyg) || (obj instanceof sn40) || (obj instanceof co40)) {
                    this.b.remove(str);
                }
                i4(g4(obj), str2);
                if (obj instanceof o640) {
                    o640 o640Var = (o640) obj;
                    try {
                        o640Var.a.c2(new ngn(activityE), o640Var.b);
                    } catch (RemoteException e) {
                        zvz.Y("#007 Could not call remote method.", e);
                    }
                    return;
                }
                if (obj instanceof jyg) {
                    ((jyg) obj).b(activityE);
                    return;
                }
                if (obj instanceof sn40) {
                    sn40 sn40Var = (sn40) obj;
                    jn40 jn40Var = sn40Var.a;
                    bo40 bo40Var = sn40Var.c;
                    if (jn40Var != null) {
                        try {
                            jn40Var.X2(bo40Var);
                            jn40Var.q0(new ngn(activityE));
                        } catch (RemoteException e2) {
                            zvz.Y("#007 Could not call remote method.", e2);
                        }
                    }
                    return;
                }
                if (obj instanceof co40) {
                    co40 co40Var = (co40) obj;
                    jn40 jn40Var2 = co40Var.a;
                    bo40 bo40Var2 = co40Var.c;
                    if (jn40Var2 != null) {
                        try {
                            jn40Var2.X2(bo40Var2);
                            jn40Var2.q0(new ngn(activityE));
                        } catch (RemoteException e3) {
                            zvz.Y("#007 Could not call remote method.", e3);
                        }
                    }
                    return;
                }
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && ((obj instanceof xo) || (obj instanceof NativeAd))) {
                    Intent intent = new Intent();
                    Context contextE4 = e4();
                    intent.setClassName(contextE4, "com.google.android.gms.ads.OutOfContextTestingActivity");
                    intent.putExtra("adUnit", str);
                    m170 m170Var = g470.A.c;
                    m170.p(contextE4, intent);
                    return;
                }
                throw th;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Context e4() {
        Context context = (Context) this.d.get();
        return context == null ? this.c : context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void h4(String str, String str2) {
        try {
            sp40 sp40VarA = this.g.a(str);
            m330 m330Var = new m330(this, str2, false, (byte) 16);
            sp40VarA.k(new d660(sp40VarA, m330Var, 0 == true ? 1 : 0), this.f);
        } catch (NullPointerException e) {
            g470.A.g.h("OutOfContextTester.setAdAsOutOfContext", e);
            this.e.b(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void i4(String str, String str2) {
        try {
            sp40 sp40VarA = this.g.a(str);
            g620 g620Var = new g620(this, str2, false, (byte) 21);
            sp40VarA.k(new d660(sp40VarA, g620Var, 0 == true ? 1 : 0), this.f);
        } catch (NullPointerException e) {
            g470.A.g.h("OutOfContextTester.setAdAsShown", e);
            this.e.b(str2);
        }
    }
}
