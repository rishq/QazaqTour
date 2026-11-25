package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m850 extends l540 implements vd40 {
    public final Context b;
    public final b650 c;
    public n650 d;
    public x550 e;

    public m850(Context context, b650 b650Var, n650 n650Var, x550 x550Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        this.b = context;
        this.c = b650Var;
        this.d = n650Var;
        this.e = x550Var;
    }

    @Override // defpackage.vd40
    public final boolean S(h7g h7gVar) {
        n650 n650Var;
        gt40 gt40Var;
        Object objE3 = ngn.E3(h7gVar);
        if (!(objE3 instanceof ViewGroup) || (n650Var = this.d) == null || !n650Var.c((ViewGroup) objE3, false)) {
            return false;
        }
        b650 b650Var = this.c;
        synchronized (b650Var) {
            gt40Var = b650Var.j;
        }
        gt40Var.U0(new ug10(this, (byte) 12));
        return true;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        fd40 fd40Var;
        String str;
        obw obwVar;
        obw obwVar2;
        List<String> arrayList;
        obw obwVar3;
        obw obwVar4;
        x550 x550Var;
        fd40 fd40Var2 = null;
        int i2 = 0;
        switch (i) {
            case 1:
                String string = parcel.readString();
                m540.b(parcel);
                b650 b650Var = this.c;
                synchronized (b650Var) {
                    obwVar = b650Var.w;
                }
                String str2 = (String) obwVar.get(string);
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 2:
                String string2 = parcel.readString();
                m540.b(parcel);
                b650 b650Var2 = this.c;
                synchronized (b650Var2) {
                    obwVar2 = b650Var2.v;
                }
                hd40 hd40Var = (hd40) obwVar2.get(string2);
                parcel2.writeNoException();
                m540.e(parcel2, hd40Var);
                return true;
            case 3:
                b650 b650Var3 = this.c;
                try {
                    synchronized (b650Var3) {
                        obwVar3 = b650Var3.v;
                    }
                    synchronized (b650Var3) {
                        obwVar4 = b650Var3.w;
                    }
                    String[] strArr = new String[obwVar3.d + obwVar4.d];
                    int i3 = 0;
                    for (int i4 = 0; i4 < obwVar3.d; i4++) {
                        strArr[i3] = (String) obwVar3.h(i4);
                        i3++;
                    }
                    while (i2 < obwVar4.d) {
                        strArr[i3] = (String) obwVar4.h(i2);
                        i3++;
                        i2++;
                    }
                    arrayList = Arrays.asList(strArr);
                } catch (NullPointerException e) {
                    g470.A.g.h("InternalNativeCustomTemplateAdShim.getAvailableAssetNames", e);
                    arrayList = new ArrayList<>();
                }
                parcel2.writeNoException();
                parcel2.writeStringList(arrayList);
                return true;
            case 4:
                String strA = this.c.a();
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 5:
                String string3 = parcel.readString();
                m540.b(parcel);
                x550 x550Var2 = this.e;
                if (x550Var2 != null) {
                    synchronized (x550Var2) {
                        x550Var2.l.h(string3);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                x550 x550Var3 = this.e;
                if (x550Var3 != null) {
                    synchronized (x550Var3) {
                        if (!x550Var3.w) {
                            x550Var3.l.A();
                        }
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                zf50 zf50VarI = this.c.i();
                parcel2.writeNoException();
                m540.e(parcel2, zf50VarI);
                return true;
            case 8:
                x550 x550Var4 = this.e;
                if (x550Var4 != null) {
                    x550Var4.p();
                }
                this.e = null;
                this.d = null;
                parcel2.writeNoException();
                return true;
            case 9:
                h7g h7gVarH = h();
                parcel2.writeNoException();
                m540.e(parcel2, h7gVarH);
                return true;
            case 10:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                boolean zC0 = c0(h7gVarN3);
                parcel2.writeNoException();
                parcel2.writeInt(zC0 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                b650 b650Var4 = this.c;
                x550 x550Var5 = this.e;
                if ((x550Var5 == null || x550Var5.n.c()) && b650Var4.l() != null && b650Var4.m() == null) {
                    i2 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(i2);
                return true;
            case 13:
                b650 b650Var5 = this.c;
                lg50 lg50VarO = b650Var5.o();
                if (lg50VarO != null) {
                    u4u u4uVar = g470.A.v;
                    u4u.k(lg50VarO.a);
                    if (b650Var5.l() != null) {
                        b650Var5.l().c("onSdkLoaded", new j52(0));
                    }
                    i2 = 1;
                } else {
                    zvz.W("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = m540.a;
                parcel2.writeInt(i2);
                return true;
            case 14:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Object objE3 = ngn.E3(h7gVarN4);
                if ((objE3 instanceof View) && this.c.o() != null && (x550Var = this.e) != null) {
                    x550Var.e((View) objE3);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                try {
                    b650 b650Var6 = this.c;
                    synchronized (b650Var6) {
                        str = b650Var6.y;
                    }
                    if (Objects.equals(str, "Google")) {
                        zvz.W("Illegal argument specified for omid partner name.");
                    } else if (TextUtils.isEmpty(str)) {
                        zvz.W("Not starting OMID session. OM partner name has not been configured.");
                    } else {
                        x550 x550Var6 = this.e;
                        if (x550Var6 != null) {
                            x550Var6.r(str, false);
                        }
                    }
                } catch (NullPointerException e2) {
                    g470.A.g.h("InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement", e2);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                try {
                    z550 z550Var = this.e.C;
                    synchronized (z550Var) {
                        fd40Var = z550Var.a;
                    }
                    fd40Var2 = fd40Var;
                } catch (NullPointerException e3) {
                    g470.A.g.h("InternalNativeCustomTemplateAdShim.getMediaContent", e3);
                }
                parcel2.writeNoException();
                m540.e(parcel2, fd40Var2);
                return true;
            case 17:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                boolean zS = S(h7gVarN5);
                parcel2.writeNoException();
                parcel2.writeInt(zS ? 1 : 0);
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.vd40
    public final boolean c0(h7g h7gVar) {
        n650 n650Var;
        Object objE3 = ngn.E3(h7gVar);
        if (!(objE3 instanceof ViewGroup) || (n650Var = this.d) == null || !n650Var.c((ViewGroup) objE3, true)) {
            return false;
        }
        this.c.m().U0(new ug10(this, (byte) 12));
        return true;
    }

    @Override // defpackage.vd40
    public final String e() {
        return this.c.a();
    }

    @Override // defpackage.vd40
    public final h7g h() {
        return new ngn(this.b);
    }
}
