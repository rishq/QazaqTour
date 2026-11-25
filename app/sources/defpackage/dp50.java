package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbuw;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp50 extends l540 {
    public final ap50 b;
    public final vo50 c;
    public final aq50 d;
    public b950 e;
    public boolean f;

    public dp50(ap50 ap50Var, vo50 vo50Var, aq50 aq50Var) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
        this.f = false;
        this.b = ap50Var;
        this.c = vo50Var;
        this.d = aq50Var;
    }

    public final synchronized void L3(h7g h7gVar) {
        cn1.t("destroy must be called on the main UI thread.");
        Context context = null;
        this.c.c.set(null);
        if (this.e != null) {
            if (h7gVar != null) {
                context = (Context) ngn.E3(h7gVar);
            }
            m150 m150Var = this.e.c;
            m150Var.getClass();
            m150Var.R1(new ho3(context, (byte) 3));
        }
    }

    public final synchronized void R0(h7g h7gVar) {
        cn1.t("resume must be called on the main UI thread.");
        if (this.e != null) {
            Context context = h7gVar == null ? null : (Context) ngn.E3(h7gVar);
            m150 m150Var = this.e.c;
            m150Var.getClass();
            m150Var.R1(new sr1(context));
        }
    }

    public final synchronized void Y2(h7g h7gVar) {
        cn1.t("pause must be called on the main UI thread.");
        if (this.e != null) {
            Context context = h7gVar == null ? null : (Context) ngn.E3(h7gVar);
            m150 m150Var = this.e.c;
            m150Var.getClass();
            m150Var.R1(new i51(context, (char) 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x022d A[Catch: all -> 0x0221, TryCatch #1 {all -> 0x0221, blocks: (B:148:0x0202, B:152:0x021a, B:158:0x0224, B:159:0x022d, B:161:0x0233, B:165:0x0247), top: B:173:0x0202, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0233 A[Catch: all -> 0x0221, TRY_LEAVE, TryCatch #1 {all -> 0x0221, blocks: (B:148:0x0202, B:152:0x021a, B:158:0x0224, B:159:0x022d, B:161:0x0233, B:165:0x0247), top: B:173:0x0202, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0245 A[DONT_GENERATE] */
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        String str;
        zp40 zp40Var;
        Bundle bundle;
        gt40 gt40Var;
        b950 b950Var;
        tm40 tm40Var = null;
        r050Var = null;
        r050 r050Var = null;
        sm40 sm40Var = null;
        byte b = 1;
        if (i == 1) {
            zzbuw zzbuwVar = (zzbuw) m540.a(parcel, zzbuw.CREATOR);
            m540.b(parcel);
            synchronized (this) {
                try {
                    cn1.t("loadAd must be called on the main UI thread.");
                    String str2 = zzbuwVar.c;
                    String str3 = (String) qb40.d.c.a(xa40.g5);
                    if (str3 == null || str2 == null) {
                        if (c4()) {
                            if (!((Boolean) qb40.d.c.a(xa40.i5)).booleanValue()) {
                            }
                        }
                        wo50 wo50Var = new wo50();
                        this.e = null;
                        ap50 ap50Var = this.b;
                        ap50Var.h.o.b = (byte) 1;
                        ap50Var.a(zzbuwVar.b, zzbuwVar.c, wo50Var, new vo30((Object) this, (byte) 19));
                    } else {
                        try {
                            if (!Pattern.matches(str3, str2)) {
                                if (c4()) {
                                    if (!((Boolean) qb40.d.c.a(xa40.i5)).booleanValue()) {
                                    }
                                }
                                wo50 wo50Var2 = new wo50();
                                this.e = null;
                                ap50 ap50Var2 = this.b;
                                ap50Var2.h.o.b = (byte) 1;
                                ap50Var2.a(zzbuwVar.b, zzbuwVar.c, wo50Var2, new vo30((Object) this, (byte) 19));
                            }
                        } catch (RuntimeException e) {
                            g470.A.g.h("NonagonUtil.isPatternMatched", e);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            synchronized (this) {
                b4(null);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 3) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                tm40Var = iInterfaceQueryLocalInterface instanceof tm40 ? (tm40) iInterfaceQueryLocalInterface : new tm40(strongBinder);
            }
            m540.b(parcel);
            cn1.t("setRewardedVideoAdListener can only be called from the UI thread.");
            this.c.f.set(tm40Var);
            parcel2.writeNoException();
            return true;
        }
        if (i == 34) {
            boolean zF = m540.f(parcel);
            m540.b(parcel);
            synchronized (this) {
                cn1.t("setImmersiveMode must be called on the main UI thread.");
                this.f = zF;
            }
            parcel2.writeNoException();
            return true;
        }
        int i2 = 0;
        switch (i) {
            case 5:
                cn1.t("isLoaded must be called on the main UI thread.");
                boolean zC4 = c4();
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(zC4 ? 1 : 0);
                return true;
            case 6:
                Y2(null);
                parcel2.writeNoException();
                return true;
            case 7:
                R0(null);
                parcel2.writeNoException();
                return true;
            case 8:
                L3(null);
                parcel2.writeNoException();
                return true;
            case 9:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Y2(h7gVarN3);
                parcel2.writeNoException();
                return true;
            case 10:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                R0(h7gVarN4);
                parcel2.writeNoException();
                return true;
            case 11:
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                L3(h7gVarN5);
                parcel2.writeNoException();
                return true;
            case 12:
                synchronized (this) {
                    b950 b950Var2 = this.e;
                    str = b950Var2 != null ? b950Var2.f.b : null;
                    break;
                }
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                String string = parcel.readString();
                m540.b(parcel);
                synchronized (this) {
                    cn1.t("setUserId must be called on the main UI thread.");
                    this.d.a = string;
                }
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 == null) {
                    zp40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zp40Var = iInterfaceQueryLocalInterface2 instanceof zp40 ? (zp40) iInterfaceQueryLocalInterface2 : new zp40(strongBinder2, "com.google.android.gms.ads.internal.client.IAdMetadataListener", (byte) 3);
                }
                m540.b(parcel);
                cn1.t("setAdMetadataListener can only be called from the UI thread.");
                vo50 vo50Var = this.c;
                if (zp40Var == null) {
                    vo50Var.c.set(null);
                } else {
                    vo50Var.c.set(new bp50(this, zp40Var, b));
                }
                parcel2.writeNoException();
                return true;
            case 15:
                cn1.t("getAdMetadata can only be called from the UI thread.");
                b950 b950Var3 = this.e;
                if (b950Var3 != null) {
                    t150 t150Var = b950Var3.o;
                    synchronized (t150Var) {
                        bundle = new Bundle(t150Var.d);
                    }
                } else {
                    bundle = new Bundle();
                }
                parcel2.writeNoException();
                m540.d(parcel2, bundle);
                return true;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                    sm40Var = iInterfaceQueryLocalInterface3 instanceof sm40 ? (sm40) iInterfaceQueryLocalInterface3 : new sm40(strongBinder3, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener", (byte) 3);
                }
                m540.b(parcel);
                cn1.t("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
                this.c.h.set(sm40Var);
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.readString();
                m540.b(parcel);
                parcel2.writeNoException();
                return true;
            case 18:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                b4(h7gVarN6);
                parcel2.writeNoException();
                return true;
            case 19:
                String string2 = parcel.readString();
                m540.b(parcel);
                synchronized (this) {
                    cn1.t("#008 Must be called on the main UI thread.: setCustomData");
                    this.d.b = string2;
                }
                parcel2.writeNoException();
                return true;
            case 20:
                b950 b950Var4 = this.e;
                if (b950Var4 != null && (gt40Var = (gt40) b950Var4.k.get()) != null && !gt40Var.v0()) {
                    i2 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = m540.a;
                parcel2.writeInt(i2);
                return true;
            case 21:
                synchronized (this) {
                    if (((Boolean) qb40.d.c.a(xa40.r6)).booleanValue() && (b950Var = this.e) != null) {
                        r050Var = b950Var.f;
                    }
                    break;
                }
                parcel2.writeNoException();
                m540.e(parcel2, r050Var);
                return true;
            default:
                return false;
        }
    }

    public final synchronized void b4(h7g h7gVar) {
        try {
            cn1.t("showAd must be called on the main UI thread.");
            if (this.e != null) {
                Activity activity = null;
                if (h7gVar != null) {
                    Object objE3 = ngn.E3(h7gVar);
                    if (objE3 instanceof Activity) {
                        activity = (Activity) objE3;
                    }
                }
                this.e.b(activity, this.f);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean c4() {
        b950 b950Var = this.e;
        return (b950Var == null || b950Var.p.c.get()) ? false : true;
    }
}
