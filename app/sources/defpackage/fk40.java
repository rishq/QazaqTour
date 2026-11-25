package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbqr;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fk40 extends l540 implements ck40 {
    public static final /* synthetic */ int c = 0;
    public final RtbAdapter b;

    public fk40(RtbAdapter rtbAdapter) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        this.b = rtbAdapter;
    }

    public static final void c4(String str) throws RemoteException {
        zvz.W("Server parameters: ".concat(String.valueOf(str)));
        try {
            new Bundle();
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    bundle.putString(next, jSONObject.getString(next));
                }
            }
        } catch (JSONException e) {
            zvz.U("", e);
            k530.k();
        }
    }

    public static final void d4(zzm zzmVar) {
        if (zzmVar.g) {
            return;
        }
        sp50 sp50Var = ua40.f.a;
        sp50.l();
    }

    public static final void e4(zzm zzmVar, String str) {
        String str2 = zzmVar.v;
        try {
            new JSONObject(str).getString("max_ad_content_rating");
        } catch (JSONException unused) {
        }
    }

    @Override // defpackage.ck40
    public final void G0(String str, String str2, zzm zzmVar, h7g h7gVar, sj40 sj40Var, zi40 zi40Var, zzr zzrVar) throws RemoteException {
        try {
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            new wo(zzrVar.f, zzrVar.c, zzrVar.b);
            try {
                sj40Var.l(new zze(7, rtbAdapter.getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads", null, null));
            } catch (RemoteException e) {
                zvz.U("", e);
            }
        } catch (Throwable th) {
            zvz.U("Adapter failed to render interscroller ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbInterscrollerAd");
            k530.k();
        }
    }

    @Override // defpackage.ck40
    public final void J3(String str, String str2, zzm zzmVar, h7g h7gVar, yj40 yj40Var, zi40 zi40Var) throws RemoteException {
        try {
            vwh vwhVar = new vwh((Object) yj40Var, (byte) 20);
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            rtbAdapter.loadRtbRewardedAd(new jtk(), vwhVar);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render rewarded ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbRewardedAd");
            k530.k();
        }
    }

    @Override // defpackage.ck40
    public final void N1(String str, String str2, zzm zzmVar, ngn ngnVar, qh50 qh50Var, zi40 zi40Var) throws RemoteException {
        s2(str, str2, zzmVar, ngnVar, qh50Var, zi40Var, null);
    }

    @Override // defpackage.ck40
    public final boolean S(h7g h7gVar) {
        return false;
    }

    @Override // defpackage.ck40
    public final void S0(String str, String str2, zzm zzmVar, h7g h7gVar, sj40 sj40Var, zi40 zi40Var, zzr zzrVar) throws RemoteException {
        try {
            qvy qvyVar = new qvy((Object) sj40Var, (byte) 15);
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            new wo(zzrVar.f, zzrVar.c, zzrVar.b);
            rtbAdapter.loadRtbBannerAd(new dtk(), qvyVar);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render banner ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbBannerAd");
            k530.k();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (((java.lang.Boolean) defpackage.qb40.d.c.a(defpackage.xa40.wb)).booleanValue() != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        if (r3.equals("app_open") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r3.equals("interstitial") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r3.equals("rewarded") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r3.equals("native") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        if (r3.equals("banner") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        new java.util.ArrayList().add(new defpackage.hw5());
        r5 = (android.content.Context) defpackage.ngn.E3(r2);
        new defpackage.wo(r6.f, r6.c, r6.b);
        r1.collectSignals(new defpackage.mdu(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r3.equals("rewarded_interstitial") != false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.ck40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0(defpackage.h7g r2, java.lang.String r3, android.os.Bundle r4, android.os.Bundle r5, com.google.android.gms.ads.internal.client.zzr r6, defpackage.ek40 r7) throws android.os.RemoteException {
        /*
            r1 = this;
            igu r4 = new igu     // Catch: java.lang.Throwable -> L38
            r5 = 15
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L38
            com.google.android.gms.ads.mediation.rtb.RtbAdapter r1 = r1.b     // Catch: java.lang.Throwable -> L38
            hw5 r5 = new hw5     // Catch: java.lang.Throwable -> L38
            int r7 = r3.hashCode()     // Catch: java.lang.Throwable -> L38
            switch(r7) {
                case -1396342996: goto L5e;
                case -1052618729: goto L55;
                case -239580146: goto L4c;
                case 604727084: goto L43;
                case 1167692200: goto L3a;
                case 1778294298: goto L1d;
                case 1911491517: goto L14;
                default: goto L12;
            }
        L12:
            goto L8b
        L14:
            java.lang.String r7 = "rewarded_interstitial"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            goto L66
        L1d:
            java.lang.String r7 = "app_open_ad"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            qa40 r3 = defpackage.xa40.wb     // Catch: java.lang.Throwable -> L38
            qb40 r7 = defpackage.qb40.d     // Catch: java.lang.Throwable -> L38
            wa40 r7 = r7.c     // Catch: java.lang.Throwable -> L38
            java.lang.Object r3 = r7.a(r3)     // Catch: java.lang.Throwable -> L38
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L38
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L8b
            goto L66
        L38:
            r1 = move-exception
            goto L93
        L3a:
            java.lang.String r7 = "app_open"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            goto L66
        L43:
            java.lang.String r7 = "interstitial"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            goto L66
        L4c:
            java.lang.String r7 = "rewarded"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            goto L66
        L55:
            java.lang.String r7 = "native"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
            goto L66
        L5e:
            java.lang.String r7 = "banner"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L8b
        L66:
            r5.<init>()     // Catch: java.lang.Throwable -> L38
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L38
            r3.<init>()     // Catch: java.lang.Throwable -> L38
            r3.add(r5)     // Catch: java.lang.Throwable -> L38
            mdu r3 = new mdu     // Catch: java.lang.Throwable -> L38
            java.lang.Object r5 = defpackage.ngn.E3(r2)     // Catch: java.lang.Throwable -> L38
            android.content.Context r5 = (android.content.Context) r5     // Catch: java.lang.Throwable -> L38
            int r5 = r6.f     // Catch: java.lang.Throwable -> L38
            int r7 = r6.c     // Catch: java.lang.Throwable -> L38
            java.lang.String r6 = r6.b     // Catch: java.lang.Throwable -> L38
            wo r0 = new wo     // Catch: java.lang.Throwable -> L38
            r0.<init>(r5, r7, r6)     // Catch: java.lang.Throwable -> L38
            r3.<init>()     // Catch: java.lang.Throwable -> L38
            r1.collectSignals(r3, r4)     // Catch: java.lang.Throwable -> L38
            return
        L8b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = "Internal Error"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L38
            throw r1     // Catch: java.lang.Throwable -> L38
        L93:
            java.lang.String r3 = "Error generating signals for RTB"
            defpackage.zvz.U(r3, r1)
            java.lang.String r3 = "adapter.collectSignals"
            defpackage.si40.b(r2, r1, r3)
            defpackage.k530.k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk40.U0(h7g, java.lang.String, android.os.Bundle, android.os.Bundle, com.google.android.gms.ads.internal.client.zzr, ek40):void");
    }

    @Override // defpackage.ck40
    public final boolean W1(ngn ngnVar) {
        return false;
    }

    @Override // defpackage.ck40
    public final void X3(String str, String str2, zzm zzmVar, h7g h7gVar, yj40 yj40Var, zi40 zi40Var) throws RemoteException {
        try {
            vwh vwhVar = new vwh((Object) yj40Var, (byte) 20);
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            rtbAdapter.loadRtbRewardedInterstitialAd(new jtk(), vwhVar);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render rewarded interstitial ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbRewardedInterstitialAd");
            k530.k();
        }
    }

    @Override // defpackage.ck40
    public final void a3(String str, String str2, zzm zzmVar, h7g h7gVar, uj40 uj40Var, zi40 zi40Var) throws RemoteException {
        try {
            gfz gfzVar = new gfz((Object) uj40Var, (byte) 11);
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            rtbAdapter.loadRtbInterstitialAd(new ftk(), gfzVar);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render interstitial ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbInterstitialAd");
            k530.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [qj40] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r22v10, types: [wj40] */
    /* JADX WARN: Type inference failed for: r22v2, types: [sj40] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4, types: [uj40] */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6, types: [yj40] */
    /* JADX WARN: Type inference failed for: r22v7, types: [wj40] */
    /* JADX WARN: Type inference failed for: r22v8, types: [yj40] */
    /* JADX WARN: Type inference failed for: r22v9, types: [sj40] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [ek40] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r25v0, types: [fk40] */
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        ?? dk40Var;
        ?? tj40Var;
        ?? pj40Var;
        IInterface rj40Var = null;
        if (i == 1) {
            h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
            String string = parcel.readString();
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) m540.a(parcel, creator);
            Bundle bundle2 = (Bundle) m540.a(parcel, creator);
            zzr zzrVar = (zzr) m540.a(parcel, zzr.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                dk40Var = rj40Var;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
                if (iInterfaceQueryLocalInterface instanceof ek40) {
                    rj40Var = (ek40) iInterfaceQueryLocalInterface;
                    dk40Var = rj40Var;
                } else {
                    dk40Var = new dk40(strongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback", (byte) 3);
                }
            }
            m540.b(parcel);
            U0(h7gVarN3, string, bundle, bundle2, zzrVar, dk40Var);
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            d();
            throw null;
        }
        if (i == 3) {
            f();
            throw null;
        }
        if (i == 5) {
            zf50 zf50VarC = c();
            parcel2.writeNoException();
            m540.e(parcel2, zf50VarC);
            return true;
        }
        if (i == 10) {
            ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            parcel2.writeNoException();
            return true;
        }
        if (i == 11) {
            parcel.createStringArray();
            m540.b(parcel);
            parcel2.writeNoException();
            return true;
        }
        switch (i) {
            case 13:
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                zzm zzmVar = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    rj40Var = iInterfaceQueryLocalInterface2 instanceof sj40 ? (sj40) iInterfaceQueryLocalInterface2 : new rj40(strongBinder2);
                }
                ?? r22 = rj40Var;
                zi40 zi40VarB4 = yi40.b4(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) m540.a(parcel, zzr.CREATOR);
                m540.b(parcel);
                S0(string2, string3, zzmVar, h7gVarN4, r22, zi40VarB4, zzrVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                zzm zzmVar2 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    tj40Var = rj40Var;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
                    if (iInterfaceQueryLocalInterface3 instanceof uj40) {
                        rj40Var = (uj40) iInterfaceQueryLocalInterface3;
                        tj40Var = rj40Var;
                    } else {
                        tj40Var = new tj40(strongBinder3, "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback", (byte) 3);
                    }
                }
                zi40 zi40VarB5 = yi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                a3(string4, string5, zzmVar2, h7gVarN5, tj40Var, zi40VarB5);
                parcel2.writeNoException();
                return true;
            case 15:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 16:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                zzm zzmVar3 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    rj40Var = iInterfaceQueryLocalInterface4 instanceof yj40 ? (yj40) iInterfaceQueryLocalInterface4 : new xj40(strongBinder4);
                }
                ?? r23 = rj40Var;
                zi40 zi40VarB6 = yi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                J3(string6, string7, zzmVar3, h7gVarN6, r23, zi40VarB6);
                parcel2.writeNoException();
                return true;
            case 17:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 18:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                zzm zzmVar4 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN7 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    rj40Var = iInterfaceQueryLocalInterface5 instanceof wj40 ? (wj40) iInterfaceQueryLocalInterface5 : new vj40(strongBinder5);
                }
                ?? r24 = rj40Var;
                zi40 zi40VarB7 = yi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                s2(string8, string9, zzmVar4, h7gVarN7, r24, zi40VarB7, null);
                parcel2.writeNoException();
                return true;
            case 19:
                parcel.readString();
                m540.b(parcel);
                parcel2.writeNoException();
                return true;
            case 20:
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                zzm zzmVar5 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN8 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
                    rj40Var = iInterfaceQueryLocalInterface6 instanceof yj40 ? (yj40) iInterfaceQueryLocalInterface6 : new xj40(strongBinder6);
                }
                ?? r25 = rj40Var;
                zi40 zi40VarB8 = yi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                X3(string10, string11, zzmVar5, h7gVarN8, r25, zi40VarB8);
                parcel2.writeNoException();
                return true;
            case 21:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                zzm zzmVar6 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN9 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
                    rj40Var = iInterfaceQueryLocalInterface7 instanceof sj40 ? (sj40) iInterfaceQueryLocalInterface7 : new rj40(strongBinder7);
                }
                ?? r26 = rj40Var;
                zi40 zi40VarB9 = yi40.b4(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) m540.a(parcel, zzr.CREATOR);
                m540.b(parcel);
                G0(string12, string13, zzmVar6, h7gVarN9, r26, zi40VarB9, zzrVar3);
                parcel2.writeNoException();
                return true;
            case 22:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                zzm zzmVar7 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN10 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
                    rj40Var = iInterfaceQueryLocalInterface8 instanceof wj40 ? (wj40) iInterfaceQueryLocalInterface8 : new vj40(strongBinder8);
                }
                ?? r27 = rj40Var;
                zi40 zi40VarB10 = yi40.b4(parcel.readStrongBinder());
                zzben zzbenVar = (zzben) m540.a(parcel, zzben.CREATOR);
                m540.b(parcel);
                s2(string14, string15, zzmVar7, h7gVarN10, r27, zi40VarB10, zzbenVar);
                parcel2.writeNoException();
                return true;
            case 23:
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                zzm zzmVar8 = (zzm) m540.a(parcel, zzm.CREATOR);
                h7g h7gVarN11 = ngn.n3(parcel.readStrongBinder());
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 == null) {
                    pj40Var = rj40Var;
                } else {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback");
                    if (iInterfaceQueryLocalInterface9 instanceof qj40) {
                        rj40Var = (qj40) iInterfaceQueryLocalInterface9;
                        pj40Var = rj40Var;
                    } else {
                        pj40Var = new pj40(strongBinder9, "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback", (byte) 3);
                    }
                }
                zi40 zi40VarB11 = yi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                k3(string16, string17, zzmVar8, h7gVarN11, pj40Var, zi40VarB11);
                parcel2.writeNoException();
                return true;
            case 24:
                ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            default:
                return false;
        }
    }

    public final void b4(zzm zzmVar) {
        if (zzmVar.n.getBundle(this.b.getClass().getName()) != null) {
            return;
        }
        new Bundle();
    }

    @Override // defpackage.ck40
    public final zf50 c() {
        return null;
    }

    @Override // defpackage.ck40
    public final boolean c0(h7g h7gVar) {
        return false;
    }

    @Override // defpackage.ck40
    public final zzbqr d() {
        this.b.getVersionInfo();
        Parcelable.Creator<zzbqr> creator = zzbqr.CREATOR;
        throw null;
    }

    @Override // defpackage.ck40
    public final zzbqr f() {
        this.b.getSDKVersionInfo();
        Parcelable.Creator<zzbqr> creator = zzbqr.CREATOR;
        throw null;
    }

    @Override // defpackage.ck40
    public final void k3(String str, String str2, zzm zzmVar, h7g h7gVar, qj40 qj40Var, zi40 zi40Var) throws RemoteException {
        try {
            yg20 yg20Var = new yg20(qj40Var, (byte) 9);
            RtbAdapter rtbAdapter = this.b;
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            rtbAdapter.loadRtbAppOpenAd(new ctk(), yg20Var);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render app open ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbAppOpenAd");
            k530.k();
        }
    }

    @Override // defpackage.ck40
    public final void s2(String str, String str2, zzm zzmVar, h7g h7gVar, wj40 wj40Var, zi40 zi40Var, zzben zzbenVar) throws RemoteException {
        RtbAdapter rtbAdapter = this.b;
        try {
            vo30 vo30Var = new vo30((Object) wj40Var, (byte) 7);
            c4(str2);
            b4(zzmVar);
            d4(zzmVar);
            e4(zzmVar, str2);
            rtbAdapter.loadRtbNativeAdMapper(new htk(), vo30Var);
        } catch (Throwable th) {
            zvz.U("Adapter failed to render native ad.", th);
            si40.b(h7gVar, th, "adapter.loadRtbNativeAdMapper");
            String message = th.getMessage();
            if (TextUtils.isEmpty(message) || !message.equals("Method is not found")) {
                k530.k();
                return;
            }
            try {
                ug10 ug10Var = new ug10(wj40Var, (byte) 8);
                c4(str2);
                b4(zzmVar);
                d4(zzmVar);
                e4(zzmVar, str2);
                rtbAdapter.loadRtbNativeAd(new htk(), ug10Var);
            } catch (Throwable th2) {
                zvz.U("Adapter failed to render native ad.", th2);
                si40.b(h7gVar, th2, "adapter.loadRtbNativeAd");
                k530.k();
            }
        }
    }

    @Override // defpackage.ck40
    public final void X1(String str) {
    }
}
