package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbtn;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzfcj;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ce50 extends l540 implements cm40 {
    public final Context b;
    public final pp40 c;
    public final vwh d;
    public final av40 e;
    public final ArrayDeque f;
    public final is50 g;

    public ce50(Context context, pp40 pp40Var, u4u u4uVar, av40 av40Var, vwh vwhVar, ArrayDeque arrayDeque, is50 is50Var) {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
        xa40.a(context);
        this.b = context;
        this.c = pp40Var;
        this.d = vwhVar;
        this.e = av40Var;
        this.f = arrayDeque;
        this.g = is50Var;
    }

    public static qr50 g4(qr50 qr50Var, wr50 wr50Var, fi40 fi40Var, hs50 hs50Var, ds50 ds50Var) {
        ii40 ii40VarA = fi40Var.a("AFMA_getAdDictionary", ei40.b, new xpu((byte) 25));
        gs50.b(qr50Var, ds50Var);
        qr50 qr50VarC = wr50Var.a(qr50Var, ur50.BUILD_URL).G(ii40VarA).C();
        if (!((Boolean) xb40.c.e()).booleanValue()) {
            return qr50VarC;
        }
        a660 a660VarR = a660.r(qr50VarC);
        f000 f000Var = new f000((Object) hs50Var, (Object) ds50Var, (byte) 23);
        a660VarR.k(new d660(a660VarR, f000Var, (byte) 0), qp40.g);
        return qr50VarC;
    }

    public static qr50 h4(zzbud zzbudVar, wr50 wr50Var, gi40 gi40Var) {
        df40 df40Var = new df40(gi40Var, zzbudVar, (byte) 7);
        return wr50Var.a(ha50.e(zzbudVar.b), ur50.GMS_SIGNALS).G(df40Var).F(new onu((byte) 25)).C();
    }

    public static void i4(lpi lpiVar, fm40 fm40Var, zzbud zzbudVar) {
        y460 y460VarH = ha50.h(lpiVar, new ry30((byte) 9), qp40.a);
        m330 m330Var = new m330(zzbudVar, fm40Var, (byte) 17);
        y460VarH.k(new d660(y460VarH, m330Var, (byte) 0), qp40.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Object[] objArr = 0;
        fm40 dm40Var = null;
        gm40 gm40Var = null;
        fm40 dm40Var2 = null;
        fm40 dm40Var3 = null;
        fm40 dm40Var4 = null;
        switch (i) {
            case 1:
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                }
                m540.b(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzbud zzbudVar = (zzbud) m540.a(parcel, zzbud.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    dm40Var = iInterfaceQueryLocalInterface instanceof fm40 ? (fm40) iInterfaceQueryLocalInterface : new dm40(strongBinder2);
                }
                m540.b(parcel);
                i3(zzbudVar, dm40Var);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbud zzbudVar2 = (zzbud) m540.a(parcel, zzbud.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    dm40Var4 = iInterfaceQueryLocalInterface2 instanceof fm40 ? (fm40) iInterfaceQueryLocalInterface2 : new dm40(strongBinder3);
                }
                m540.b(parcel);
                v3(zzbudVar2, dm40Var4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbud zzbudVar3 = (zzbud) m540.a(parcel, zzbud.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    dm40Var3 = iInterfaceQueryLocalInterface3 instanceof fm40 ? (fm40) iInterfaceQueryLocalInterface3 : new dm40(strongBinder4);
                }
                m540.b(parcel);
                e1(zzbudVar3, dm40Var3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    dm40Var2 = iInterfaceQueryLocalInterface4 instanceof fm40 ? (fm40) iInterfaceQueryLocalInterface4 : new dm40(strongBinder5);
                }
                m540.b(parcel);
                t2(string, dm40Var2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzbtn zzbtnVar = (zzbtn) m540.a(parcel, zzbtn.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    gm40Var = iInterfaceQueryLocalInterface5 instanceof gm40 ? (gm40) iInterfaceQueryLocalInterface5 : new gm40(strongBinder6, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener", (byte) 3);
                }
                m540.b(parcel);
                if (!((Boolean) tc40.a.e()).booleanValue()) {
                    try {
                        Parcel parcelL0 = gm40Var.l0();
                        parcelL0.writeString("");
                        m540.c(parcelL0, zzbtnVar);
                        gm40Var.E1(1, parcelL0);
                    } catch (RemoteException e) {
                        zvz.O("Service can't call client", e);
                    }
                    break;
                } else {
                    this.e.getClass();
                    String str = zzbtnVar.b;
                    f660 f660Var = f660.c;
                    f660Var.k(new d660(f660Var, new f000(gm40Var, zzbtnVar, z, (byte) 20), objArr == true ? 1 : 0), qp40.g);
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public final lpi b4(final zzbud zzbudVar, int i) {
        if (!((Boolean) jc40.a.e()).booleanValue()) {
            return ha50.d(new Exception("Split request is disabled."));
        }
        zzfcj zzfcjVar = zzbudVar.j;
        if (zzfcjVar == null) {
            return ha50.d(new Exception("Pool configuration missing from request."));
        }
        if (zzfcjVar.e == 0 || zzfcjVar.f == 0) {
            return ha50.d(new Exception("Caching is disabled."));
        }
        euw euwVar = g470.A.p;
        VersionInfoParcel versionInfoParcelZ = VersionInfoParcel.Z();
        Context context = this.b;
        fi40 fi40VarE = euwVar.E(context, versionInfoParcelZ, this.g);
        av40 av40Var = this.e;
        av40Var.getClass();
        gi40 gi40Var = new gi40(av40Var.b, new kz2(zzbudVar, i, (byte) 15));
        wr50 wr50Var = (wr50) ((rl60) gi40Var.f).g();
        final qr50 qr50VarH4 = h4(zzbudVar, wr50Var, gi40Var);
        hs50 hs50Var = (hs50) ((rl60) gi40Var.e).g();
        final ds50 ds50VarA = cs50.a(9, context);
        final qr50 qr50VarG4 = g4(qr50VarH4, wr50Var, fi40VarE, hs50Var, ds50VarA);
        ur50 ur50Var = ur50.GET_URL_AND_CACHE_KEY;
        List listAsList = Arrays.asList(qr50VarH4, qr50VarG4);
        Callable callable = new Callable() { // from class: yd50
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ce50 ce50Var = this.b;
                qr50 qr50Var = qr50VarG4;
                qr50 qr50Var2 = qr50VarH4;
                zzbud zzbudVar2 = zzbudVar;
                ds50 ds50Var = ds50VarA;
                String str = ((mm40) qr50Var.d.get()).i;
                ae50 ae50Var = new ae50((mm40) qr50Var.d.get(), (JSONObject) qr50Var2.d.get(), zzbudVar2.i, ds50Var);
                synchronized (ce50Var) {
                    synchronized (ce50Var) {
                        int iIntValue = ((Long) jc40.b.e()).intValue();
                        while (ce50Var.f.size() >= iIntValue) {
                            ce50Var.f.removeFirst();
                        }
                    }
                    return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
                }
                ce50Var.f.addLast(ae50Var);
                return new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
            }
        };
        m160 m160Var = o160.c;
        listAsList.getClass();
        o160 o160VarT = o160.t(listAsList);
        pa40 pa40Var = new pa40((byte) 8);
        pp40 pp40Var = qp40.g;
        x560 x560Var = new x560(o160VarT, true, false);
        x560Var.q = new w560(x560Var, pa40Var, pp40Var);
        x560Var.w();
        pp40 pp40Var2 = wr50Var.a;
        x560 x560Var2 = new x560(o160VarT, true, false);
        x560Var2.q = new w560(x560Var2, callable, pp40Var2);
        x560Var2.w();
        return new sb60(wr50Var, ur50Var, (String) null, x560Var, listAsList, x560Var2).C();
    }

    public final qr50 c4(zzbud zzbudVar, int i) {
        ae50 ae50VarF4;
        boolean z;
        qr50 qr50VarC;
        euw euwVar = g470.A.p;
        VersionInfoParcel versionInfoParcelZ = VersionInfoParcel.Z();
        is50 is50Var = this.g;
        Context context = this.b;
        fi40 fi40VarE = euwVar.E(context, versionInfoParcelZ, is50Var);
        av40 av40Var = this.e;
        av40Var.getClass();
        gi40 gi40Var = new gi40(av40Var.b, new kz2(zzbudVar, i, (byte) 15));
        ii40 ii40VarA = fi40VarE.a("google.afma.response.normalize", be50.d, ei40.c);
        if (((Boolean) jc40.a.e()).booleanValue()) {
            ae50VarF4 = f4(zzbudVar.i);
            if (ae50VarF4 == null) {
                zvz.N("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzbudVar.k;
            ae50VarF4 = null;
            if (str != null && !str.isEmpty()) {
                zvz.N("Request contained a PoolKey but split request is disabled.");
            }
        }
        ds50 ds50VarA = ae50VarF4 == null ? cs50.a(9, context) : ae50VarF4.d;
        hs50 hs50Var = (hs50) ((rl60) gi40Var.e).g();
        hs50Var.d(zzbudVar.b.getStringArrayList("ad_types"));
        pe50 pe50Var = new pe50(zzbudVar.h, hs50Var, ds50VarA);
        fe50 fe50Var = new fe50(context, zzbudVar.c.b);
        wr50 wr50Var = (wr50) ((rl60) gi40Var.f).g();
        ds50 ds50VarA2 = cs50.a(11, context);
        byte b = 10;
        if (ae50VarF4 == null) {
            qr50 qr50VarH4 = h4(zzbudVar, wr50Var, gi40Var);
            pp40 pp40Var = wr50Var.a;
            qr50 qr50VarG4 = g4(qr50VarH4, wr50Var, fi40VarE, hs50Var, ds50VarA);
            ds50 ds50VarA3 = cs50.a(10, context);
            ur50 ur50Var = ur50.HTTP;
            List listAsList = Arrays.asList(qr50VarG4, qr50VarH4);
            yq30 yq30Var = new yq30(qr50VarG4, zzbudVar, qr50VarH4, (byte) 6);
            m160 m160Var = o160.c;
            listAsList.getClass();
            o160 o160VarT = o160.t(listAsList);
            pa40 pa40Var = new pa40((byte) 8);
            pp40 pp40Var2 = qp40.g;
            x560 x560Var = new x560(o160VarT, true, false);
            x560Var.q = new w560(x560Var, pa40Var, pp40Var2);
            x560Var.w();
            x560 x560Var2 = new x560(o160VarT, true, false);
            x560Var2.q = new w560(x560Var2, yq30Var, pp40Var);
            x560Var2.w();
            z = false;
            qr50 qr50VarC2 = new sb60(wr50Var, ur50Var, (String) null, x560Var, listAsList, x560Var2).F(pe50Var).F(new ug10(ds50VarA3, (byte) 18)).F(fe50Var).C();
            gs50.d(qr50VarC2, hs50Var, ds50VarA3, false);
            gs50.b(qr50VarC2, ds50VarA2);
            ur50 ur50Var2 = ur50.PRE_PROCESS;
            List listAsList2 = Arrays.asList(qr50VarH4, qr50VarG4, qr50VarC2);
            uo60 uo60Var = new uo60(zzbudVar, qr50VarC2, qr50VarH4, qr50VarG4);
            m160 m160Var2 = o160.c;
            listAsList2.getClass();
            o160 o160VarT2 = o160.t(listAsList2);
            pa40 pa40Var2 = new pa40((byte) 8);
            pp40 pp40Var3 = qp40.g;
            x560 x560Var3 = new x560(o160VarT2, true, false);
            x560Var3.q = new w560(x560Var3, pa40Var2, pp40Var3);
            x560Var3.w();
            x560 x560Var4 = new x560(o160VarT2, true, false);
            x560Var4.q = new w560(x560Var4, uo60Var, pp40Var);
            x560Var4.w();
            qr50VarC = new sb60(wr50Var, ur50Var2, (String) null, x560Var3, listAsList2, x560Var4).G(ii40VarA).C();
        } else {
            z = false;
            oe50 oe50Var = new oe50(ae50VarF4.b, ae50VarF4.a);
            ds50 ds50VarA4 = cs50.a(10, context);
            qr50 qr50VarC3 = wr50Var.a(ha50.e(oe50Var), ur50.HTTP).F(pe50Var).F(new ug10(ds50VarA4, (byte) 18)).F(fe50Var).C();
            gs50.d(qr50VarC3, hs50Var, ds50VarA4, false);
            f660 f660VarE = ha50.e(ae50VarF4);
            gs50.b(qr50VarC3, ds50VarA2);
            ur50 ur50Var3 = ur50.PRE_PROCESS;
            List listAsList3 = Arrays.asList(qr50VarC3, f660VarE);
            y240 y240Var = new y240(qr50VarC3, f660VarE, b);
            m160 m160Var3 = o160.c;
            listAsList3.getClass();
            o160 o160VarT3 = o160.t(listAsList3);
            pa40 pa40Var3 = new pa40((byte) 8);
            pp40 pp40Var4 = qp40.g;
            x560 x560Var5 = new x560(o160VarT3, true, false);
            x560Var5.q = new w560(x560Var5, pa40Var3, pp40Var4);
            x560Var5.w();
            pp40 pp40Var5 = wr50Var.a;
            x560 x560Var6 = new x560(o160VarT3, true, false);
            x560Var6.q = new w560(x560Var6, y240Var, pp40Var5);
            x560Var6.w();
            qr50VarC = new sb60(wr50Var, ur50Var3, (String) null, x560Var5, listAsList3, x560Var6).G(ii40VarA).C();
        }
        gs50.d(qr50VarC, hs50Var, ds50VarA2, z);
        return qr50VarC;
    }

    public final lpi d4(zzbud zzbudVar, int i) {
        euw euwVar = g470.A.p;
        VersionInfoParcel versionInfoParcelZ = VersionInfoParcel.Z();
        is50 is50Var = this.g;
        Context context = this.b;
        fi40 fi40VarE = euwVar.E(context, versionInfoParcelZ, is50Var);
        if (!((Boolean) nc40.a.e()).booleanValue()) {
            return ha50.d(new Exception("Signal collection disabled."));
        }
        av40 av40Var = this.e;
        av40Var.getClass();
        kz2 kz2Var = new kz2(zzbudVar, i, (byte) 15);
        av40 av40Var2 = av40Var.b;
        rl60 rl60VarB = rl60.b(new bn50(av40Var2.p, (byte) 4));
        mn50 mn50Var = new mn50(kz2Var, (byte) 1);
        mn50 mn50Var2 = new mn50(kz2Var, (byte) 2);
        mn50 mn50Var3 = new mn50(kz2Var, (byte) 4);
        iu40 iu40Var = av40Var2.g;
        rl60 rl60Var = av40Var2.d;
        ar40 ar40Var = new ar40((wl60) iu40Var, (wl60) rl60Var, (wl60) mn50Var, (wl60) mn50Var2, (wl60) mn50Var3, (byte) 17);
        bn50 bn50Var = new bn50(iu40Var, (byte) 0);
        mn50 mn50Var4 = new mn50(kz2Var, (byte) 0);
        sf40 sf40Var = new sf40(mn50Var4, (byte) 21);
        iy40 iy40Var = new iy40(rl60Var, iu40Var, (byte) 14);
        i650 i650Var = new i650((byte) 26);
        mn50 mn50Var5 = new mn50(kz2Var, (byte) 3);
        mn50 mn50Var6 = new mn50(kz2Var, (byte) 6);
        rl60 rl60Var2 = av40Var2.O;
        da50 da50Var = new da50(rl60Var2, mn50Var5, mn50Var3, mn50Var4, rl60Var, mn50Var6, mn50Var6);
        bi40 bi40Var = new bi40((sl60) mn50Var4, (wl60) rl60Var2, (wl60) rl60Var, (byte) 26);
        mn50 mn50Var7 = new mn50(kz2Var, (byte) 5);
        rl60 rl60VarB2 = rl60.b(k4q.f);
        rl60 rl60VarB3 = rl60.b(hvo.k);
        rl60 rl60VarB4 = rl60.b(c5q.i);
        rl60 rl60VarB5 = rl60.b(p9q.T);
        int i2 = ul60.b;
        LinkedHashMap linkedHashMapB = zu50.b(4);
        ur50 ur50Var = ur50.GMS_SIGNALS;
        av50.a(ur50Var, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var, rl60VarB2);
        ur50 ur50Var2 = ur50.BUILD_URL;
        av50.a(ur50Var2, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var2, rl60VarB3);
        ur50 ur50Var3 = ur50.HTTP;
        av50.a(ur50Var3, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var3, rl60VarB4);
        ur50 ur50Var4 = ur50.PRE_PROCESS;
        av50.a(ur50Var4, Action.KEY_ATTRIBUTE);
        linkedHashMapB.put(ur50Var4, rl60VarB5);
        byte b = 8;
        rl60 rl60VarB6 = rl60.b(new bi40((sl60) mn50Var7, (wl60) av40Var2.g, (wl60) new ul60(linkedHashMapB), b));
        int i3 = xl60.c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(rl60VarB6);
        rl60 rl60VarB7 = rl60.b(new kl50(av40Var2.d, new x050(new xl60(list, arrayList), (byte) 24)));
        Context context2 = av40Var2.a.b;
        av50.b(context2);
        Object objG = av40Var2.K0.g();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        String string = ((zzbud) kz2Var.d).b.getString("ms");
        if (string == null) {
            string = "";
        }
        ck50 ck50Var = new ck50(pp40Var, string, (byte) 6);
        pp40 pp40Var2 = qp40.a;
        av50.b(pp40Var2);
        List list2 = zzbudVar.f;
        av50.b(list2);
        ck50 ck50Var2 = new ck50(pp40Var2, list2, (byte) 7);
        pl60 pl60VarA = rl60.a(ar40Var);
        pl60 pl60VarA2 = rl60.a(bn50Var);
        rl60.a(sf40Var);
        pl60 pl60VarA3 = rl60.a(iy40Var);
        pl60 pl60VarA4 = rl60.a(i650Var);
        rl60.a(da50Var);
        pl60 pl60VarA5 = rl60.a(bi40Var);
        av50.b(pp40Var2);
        hs50 hs50Var = (hs50) rl60VarB.g();
        pa50 pa50Var = (pa50) av40Var2.x.g();
        HashSet hashSet = new HashSet();
        hashSet.add((dn50) objG);
        hashSet.add(ck50Var);
        hashSet.add(ck50Var2);
        qa40 qa40Var = xa40.w5;
        wa40 wa40Var = qb40.d.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            hashSet.add((om50) pl60VarA.g());
        }
        if (((Boolean) wa40Var.a(xa40.x5)).booleanValue()) {
            hashSet.add((om50) pl60VarA2.g());
        }
        if (((Boolean) wa40Var.a(xa40.z5)).booleanValue()) {
            hashSet.add((om50) pl60VarA3.g());
        }
        if (((Boolean) wa40Var.a(xa40.A5)).booleanValue()) {
            hashSet.add((om50) pl60VarA4.g());
        }
        if (((Boolean) wa40Var.a(xa40.V2)).booleanValue()) {
            hashSet.add((om50) pl60VarA5.g());
        }
        ngu nguVar = new ngu(context2, pp40Var2, hashSet, hs50Var, pa50Var);
        ii40 ii40VarA = fi40VarE.a("google.afma.request.getSignals", ei40.b, ei40.c);
        ds50 ds50VarA = cs50.a(22, context);
        wr50 wr50Var = (wr50) rl60VarB7.g();
        ur50 ur50Var5 = ur50.GET_SIGNALS;
        Bundle bundle = zzbudVar.b;
        sb60 sb60VarG = wr50Var.a(ha50.e(bundle), ur50Var5).F(new ug10(ds50VarA, (byte) 18)).G(new df40(nguVar, zzbudVar, b));
        qr50 qr50VarC = ((wr50) sb60VarG.h).a(sb60VarG.C(), ur50.JS_SIGNALS).G(ii40VarA).C();
        hs50 hs50Var2 = (hs50) rl60VarB.g();
        hs50Var2.d(bundle.getStringArrayList("ad_types"));
        hs50Var2.f(bundle.getBundle("extras"));
        byte b2 = 1;
        gs50.d(qr50VarC, hs50Var2, ds50VarA, true);
        if (((Boolean) cc40.f.e()).booleanValue()) {
            vwh vwhVar = this.d;
            Objects.requireNonNull(vwhVar);
            qr50VarC.k(new kd50(vwhVar, b2), this.c);
        }
        return qr50VarC;
    }

    @Override // defpackage.cm40
    public final void e1(zzbud zzbudVar, fm40 fm40Var) {
        i4(b4(zzbudVar, Binder.getCallingUid()), fm40Var, zzbudVar);
    }

    public final lpi e4(String str) {
        if (((Boolean) jc40.a.e()).booleanValue()) {
            return f4(str) == null ? ha50.d(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : ha50.e(new zd50());
        }
        return ha50.d(new Exception("Split request is disabled."));
    }

    public final synchronized ae50 f4(String str) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ae50 ae50Var = (ae50) it.next();
            if (ae50Var.c.equals(str)) {
                it.remove();
                return ae50Var;
            }
        }
        return null;
    }

    @Override // defpackage.cm40
    public final void i3(zzbud zzbudVar, fm40 fm40Var) {
        Bundle bundle;
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && (bundle = zzbudVar.n) != null) {
            n830.k(g470.A, bundle, fa50.SERVICE_CONNECTED.zza());
        }
        qr50 qr50VarC4 = c4(zzbudVar, Binder.getCallingUid());
        i4(qr50VarC4, fm40Var, zzbudVar);
        if (((Boolean) cc40.e.e()).booleanValue()) {
            vwh vwhVar = this.d;
            Objects.requireNonNull(vwhVar);
            qr50VarC4.k(new kd50((Object) vwhVar, (byte) 1), this.c);
        }
    }

    @Override // defpackage.cm40
    public final void t2(String str, fm40 fm40Var) {
        i4(e4(str), fm40Var, null);
    }

    @Override // defpackage.cm40
    public final void v3(zzbud zzbudVar, fm40 fm40Var) {
        Bundle bundle;
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue() && (bundle = zzbudVar.n) != null) {
            n830.k(g470.A, bundle, fa50.SERVICE_CONNECTED.zza());
        }
        i4(d4(zzbudVar, Binder.getCallingUid()), fm40Var, zzbudVar);
    }
}
