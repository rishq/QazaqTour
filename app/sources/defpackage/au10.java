package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class au10 {
    public final Context a;
    public final mtk b;
    public final mtk c;
    public final mtk d;
    public final mtk e;
    public final mtk f;
    public final mtk g;
    public final mtk h;
    public final mtk i;
    public final mtk j;
    public final mtk k;
    public final mtk l;
    public final mtk m;
    public final mtk n;
    public final mtk o;

    public au10(Context context, xqi xqiVar) {
        context.getClass();
        xqiVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = l3j.E(l3j.J(xqiVar, new Function1(this) { // from class: zt10
            public final /* synthetic */ au10 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strK;
                String strValueOf;
                String strValueOf2;
                byte b2 = b;
                au10 au10Var = this.c;
                switch (b2) {
                    case 0:
                        kx10 kx10Var = (kx10) obj;
                        kx10Var.getClass();
                        Context context2 = au10Var.a;
                        context2.getClass();
                        String string = context2.getString(R.string.user_full_name, kx10Var.d, kx10Var.e);
                        string.getClass();
                        return new fv10(string, doy.c(!StringsKt.T(string)));
                    case 1:
                        kx10 kx10Var2 = (kx10) obj;
                        kx10Var2.getClass();
                        ev10 ev10Var = kx10Var2.v;
                        if (ev10Var == null) {
                            return y9a.b;
                        }
                        ArrayList<wq10> arrayList = ev10Var.b;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        for (wq10 wq10Var : arrayList) {
                            ri1 ri1Var = ri1.a;
                            Context context3 = au10Var.a;
                            ri1Var.getClass();
                            arrayList2.add(new oeg(ri1.a(context3), d6e.j(wq10Var.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                        }
                        return arrayList2;
                    case 2:
                        kx10 kx10Var3 = (kx10) obj;
                        kx10Var3.getClass();
                        Context context4 = au10Var.a;
                        context4.getClass();
                        k8j k8jVar = kx10Var3.h;
                        if (k8jVar == null) {
                            strK = "";
                        } else {
                            Resources resources = context4.getResources();
                            resources.getClass();
                            String city = k8jVar.getCity();
                            String region = k8jVar.getRegion();
                            if (region == null) {
                                region = k8jVar.getRegionName();
                            }
                            strK = bb20.K(resources, city, region, null);
                        }
                        return new dv10(strK, doy.c(!StringsKt.T(strK)));
                    case 3:
                        kx10 kx10Var4 = (kx10) obj;
                        kx10Var4.getClass();
                        Integer num = kx10Var4.i;
                        if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                            return strValueOf;
                        }
                        String string2 = au10Var.a.getString(R.string.long_dash);
                        string2.getClass();
                        return string2;
                    default:
                        kx10 kx10Var5 = (kx10) obj;
                        kx10Var5.getClass();
                        Integer num2 = kx10Var5.j;
                        if (num2 != null && (strValueOf2 = String.valueOf(num2.intValue())) != null) {
                            return strValueOf2;
                        }
                        String string3 = au10Var.a.getString(R.string.long_dash);
                        string3.getClass();
                        return string3;
                }
            }
        }));
        final byte b2 = 2;
        this.c = l3j.E(l3j.J(xqiVar, new Function1(this) { // from class: zt10
            public final /* synthetic */ au10 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strK;
                String strValueOf;
                String strValueOf2;
                byte b3 = b2;
                au10 au10Var = this.c;
                switch (b3) {
                    case 0:
                        kx10 kx10Var = (kx10) obj;
                        kx10Var.getClass();
                        Context context2 = au10Var.a;
                        context2.getClass();
                        String string = context2.getString(R.string.user_full_name, kx10Var.d, kx10Var.e);
                        string.getClass();
                        return new fv10(string, doy.c(!StringsKt.T(string)));
                    case 1:
                        kx10 kx10Var2 = (kx10) obj;
                        kx10Var2.getClass();
                        ev10 ev10Var = kx10Var2.v;
                        if (ev10Var == null) {
                            return y9a.b;
                        }
                        ArrayList<wq10> arrayList = ev10Var.b;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        for (wq10 wq10Var : arrayList) {
                            ri1 ri1Var = ri1.a;
                            Context context3 = au10Var.a;
                            ri1Var.getClass();
                            arrayList2.add(new oeg(ri1.a(context3), d6e.j(wq10Var.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                        }
                        return arrayList2;
                    case 2:
                        kx10 kx10Var3 = (kx10) obj;
                        kx10Var3.getClass();
                        Context context4 = au10Var.a;
                        context4.getClass();
                        k8j k8jVar = kx10Var3.h;
                        if (k8jVar == null) {
                            strK = "";
                        } else {
                            Resources resources = context4.getResources();
                            resources.getClass();
                            String city = k8jVar.getCity();
                            String region = k8jVar.getRegion();
                            if (region == null) {
                                region = k8jVar.getRegionName();
                            }
                            strK = bb20.K(resources, city, region, null);
                        }
                        return new dv10(strK, doy.c(!StringsKt.T(strK)));
                    case 3:
                        kx10 kx10Var4 = (kx10) obj;
                        kx10Var4.getClass();
                        Integer num = kx10Var4.i;
                        if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                            return strValueOf;
                        }
                        String string2 = au10Var.a.getString(R.string.long_dash);
                        string2.getClass();
                        return string2;
                    default:
                        kx10 kx10Var5 = (kx10) obj;
                        kx10Var5.getClass();
                        Integer num2 = kx10Var5.j;
                        if (num2 != null && (strValueOf2 = String.valueOf(num2.intValue())) != null) {
                            return strValueOf2;
                        }
                        String string3 = au10Var.a.getString(R.string.long_dash);
                        string3.getClass();
                        return string3;
                }
            }
        }));
        final byte b3 = 3;
        this.d = l3j.E(l3j.J(xqiVar, new Function1(this) { // from class: zt10
            public final /* synthetic */ au10 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strK;
                String strValueOf;
                String strValueOf2;
                byte b4 = b3;
                au10 au10Var = this.c;
                switch (b4) {
                    case 0:
                        kx10 kx10Var = (kx10) obj;
                        kx10Var.getClass();
                        Context context2 = au10Var.a;
                        context2.getClass();
                        String string = context2.getString(R.string.user_full_name, kx10Var.d, kx10Var.e);
                        string.getClass();
                        return new fv10(string, doy.c(!StringsKt.T(string)));
                    case 1:
                        kx10 kx10Var2 = (kx10) obj;
                        kx10Var2.getClass();
                        ev10 ev10Var = kx10Var2.v;
                        if (ev10Var == null) {
                            return y9a.b;
                        }
                        ArrayList<wq10> arrayList = ev10Var.b;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        for (wq10 wq10Var : arrayList) {
                            ri1 ri1Var = ri1.a;
                            Context context3 = au10Var.a;
                            ri1Var.getClass();
                            arrayList2.add(new oeg(ri1.a(context3), d6e.j(wq10Var.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                        }
                        return arrayList2;
                    case 2:
                        kx10 kx10Var3 = (kx10) obj;
                        kx10Var3.getClass();
                        Context context4 = au10Var.a;
                        context4.getClass();
                        k8j k8jVar = kx10Var3.h;
                        if (k8jVar == null) {
                            strK = "";
                        } else {
                            Resources resources = context4.getResources();
                            resources.getClass();
                            String city = k8jVar.getCity();
                            String region = k8jVar.getRegion();
                            if (region == null) {
                                region = k8jVar.getRegionName();
                            }
                            strK = bb20.K(resources, city, region, null);
                        }
                        return new dv10(strK, doy.c(!StringsKt.T(strK)));
                    case 3:
                        kx10 kx10Var4 = (kx10) obj;
                        kx10Var4.getClass();
                        Integer num = kx10Var4.i;
                        if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                            return strValueOf;
                        }
                        String string2 = au10Var.a.getString(R.string.long_dash);
                        string2.getClass();
                        return string2;
                    default:
                        kx10 kx10Var5 = (kx10) obj;
                        kx10Var5.getClass();
                        Integer num2 = kx10Var5.j;
                        if (num2 != null && (strValueOf2 = String.valueOf(num2.intValue())) != null) {
                            return strValueOf2;
                        }
                        String string3 = au10Var.a.getString(R.string.long_dash);
                        string3.getClass();
                        return string3;
                }
            }
        }));
        final byte b4 = 4;
        this.e = l3j.E(l3j.J(xqiVar, new Function1(this) { // from class: zt10
            public final /* synthetic */ au10 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strK;
                String strValueOf;
                String strValueOf2;
                byte b5 = b4;
                au10 au10Var = this.c;
                switch (b5) {
                    case 0:
                        kx10 kx10Var = (kx10) obj;
                        kx10Var.getClass();
                        Context context2 = au10Var.a;
                        context2.getClass();
                        String string = context2.getString(R.string.user_full_name, kx10Var.d, kx10Var.e);
                        string.getClass();
                        return new fv10(string, doy.c(!StringsKt.T(string)));
                    case 1:
                        kx10 kx10Var2 = (kx10) obj;
                        kx10Var2.getClass();
                        ev10 ev10Var = kx10Var2.v;
                        if (ev10Var == null) {
                            return y9a.b;
                        }
                        ArrayList<wq10> arrayList = ev10Var.b;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        for (wq10 wq10Var : arrayList) {
                            ri1 ri1Var = ri1.a;
                            Context context3 = au10Var.a;
                            ri1Var.getClass();
                            arrayList2.add(new oeg(ri1.a(context3), d6e.j(wq10Var.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                        }
                        return arrayList2;
                    case 2:
                        kx10 kx10Var3 = (kx10) obj;
                        kx10Var3.getClass();
                        Context context4 = au10Var.a;
                        context4.getClass();
                        k8j k8jVar = kx10Var3.h;
                        if (k8jVar == null) {
                            strK = "";
                        } else {
                            Resources resources = context4.getResources();
                            resources.getClass();
                            String city = k8jVar.getCity();
                            String region = k8jVar.getRegion();
                            if (region == null) {
                                region = k8jVar.getRegionName();
                            }
                            strK = bb20.K(resources, city, region, null);
                        }
                        return new dv10(strK, doy.c(!StringsKt.T(strK)));
                    case 3:
                        kx10 kx10Var4 = (kx10) obj;
                        kx10Var4.getClass();
                        Integer num = kx10Var4.i;
                        if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                            return strValueOf;
                        }
                        String string2 = au10Var.a.getString(R.string.long_dash);
                        string2.getClass();
                        return string2;
                    default:
                        kx10 kx10Var5 = (kx10) obj;
                        kx10Var5.getClass();
                        Integer num2 = kx10Var5.j;
                        if (num2 != null && (strValueOf2 = String.valueOf(num2.intValue())) != null) {
                            return strValueOf2;
                        }
                        String string3 = au10Var.a.getString(R.string.long_dash);
                        string3.getClass();
                        return string3;
                }
            }
        }));
        mtk mtkVarE = l3j.E(l3j.J(xqiVar, new m710((byte) 28)));
        this.f = mtkVarE;
        this.g = l3j.E(l3j.J(mtkVarE, new m710((byte) 29)));
        this.h = l3j.E(l3j.J(xqiVar, new m710((byte) 21)));
        this.i = l3j.E(l3j.J(xqiVar, new m710((byte) 22)));
        this.j = l3j.E(l3j.J(xqiVar, new m710((byte) 23)));
        this.k = l3j.E(l3j.J(xqiVar, new m710(this, (byte) 24)));
        final byte b5 = 1;
        this.l = l3j.E(l3j.J(xqiVar, new Function1(this) { // from class: zt10
            public final /* synthetic */ au10 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String strK;
                String strValueOf;
                String strValueOf2;
                byte b6 = b5;
                au10 au10Var = this.c;
                switch (b6) {
                    case 0:
                        kx10 kx10Var = (kx10) obj;
                        kx10Var.getClass();
                        Context context2 = au10Var.a;
                        context2.getClass();
                        String string = context2.getString(R.string.user_full_name, kx10Var.d, kx10Var.e);
                        string.getClass();
                        return new fv10(string, doy.c(!StringsKt.T(string)));
                    case 1:
                        kx10 kx10Var2 = (kx10) obj;
                        kx10Var2.getClass();
                        ev10 ev10Var = kx10Var2.v;
                        if (ev10Var == null) {
                            return y9a.b;
                        }
                        ArrayList<wq10> arrayList = ev10Var.b;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                        for (wq10 wq10Var : arrayList) {
                            ri1 ri1Var = ri1.a;
                            Context context3 = au10Var.a;
                            ri1Var.getClass();
                            arrayList2.add(new oeg(ri1.a(context3), d6e.j(wq10Var.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
                        }
                        return arrayList2;
                    case 2:
                        kx10 kx10Var3 = (kx10) obj;
                        kx10Var3.getClass();
                        Context context4 = au10Var.a;
                        context4.getClass();
                        k8j k8jVar = kx10Var3.h;
                        if (k8jVar == null) {
                            strK = "";
                        } else {
                            Resources resources = context4.getResources();
                            resources.getClass();
                            String city = k8jVar.getCity();
                            String region = k8jVar.getRegion();
                            if (region == null) {
                                region = k8jVar.getRegionName();
                            }
                            strK = bb20.K(resources, city, region, null);
                        }
                        return new dv10(strK, doy.c(!StringsKt.T(strK)));
                    case 3:
                        kx10 kx10Var4 = (kx10) obj;
                        kx10Var4.getClass();
                        Integer num = kx10Var4.i;
                        if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                            return strValueOf;
                        }
                        String string2 = au10Var.a.getString(R.string.long_dash);
                        string2.getClass();
                        return string2;
                    default:
                        kx10 kx10Var5 = (kx10) obj;
                        kx10Var5.getClass();
                        Integer num2 = kx10Var5.j;
                        if (num2 != null && (strValueOf2 = String.valueOf(num2.intValue())) != null) {
                            return strValueOf2;
                        }
                        String string3 = au10Var.a.getString(R.string.long_dash);
                        string3.getClass();
                        return string3;
                }
            }
        }));
        this.m = l3j.E(l3j.J(xqiVar, new m710((byte) 25)));
        this.n = l3j.E(l3j.J(xqiVar, new m710((byte) 26)));
        this.o = l3j.E(l3j.J(xqiVar, new m710((byte) 27)));
    }
}
