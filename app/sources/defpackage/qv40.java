package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzr;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qv40 extends l540 {
    public static final /* synthetic */ int r = 0;
    public final Context b;
    public final VersionInfoParcel c;
    public final o950 d;
    public final pg50 e;
    public final cj50 f;
    public final pb50 g;
    public final qo40 h;
    public final s950 i;
    public final ec50 j;
    public final rp1 k;
    public final is50 l;
    public final mq50 m;
    public final xz40 n;
    public final pa50 o;
    public boolean p;
    public final Long q;

    public qv40(Context context, VersionInfoParcel versionInfoParcel, o950 o950Var, pg50 pg50Var, cj50 cj50Var, pb50 pb50Var, qo40 qo40Var, s950 s950Var, ec50 ec50Var, rp1 rp1Var, is50 is50Var, mq50 mq50Var, xz40 xz40Var, pa50 pa50Var) {
        super("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
        this.b = context;
        this.c = versionInfoParcel;
        this.d = o950Var;
        this.e = pg50Var;
        this.f = cj50Var;
        this.g = pb50Var;
        this.h = qo40Var;
        this.i = s950Var;
        this.j = ec50Var;
        this.k = rp1Var;
        this.l = is50Var;
        this.m = mq50Var;
        this.n = xz40Var;
        this.o = pa50Var;
        this.p = false;
        g470.A.getClass();
        this.q = Long.valueOf(SystemClock.elapsedRealtime());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) throws RemoteException {
        float fA;
        boolean z;
        final byte b = 2;
        final byte b2 = 3;
        final byte b3 = 1;
        a6e a6eVar = null;
        v750 x650Var = null;
        Object og40Var = null;
        final byte b4 = 0;
        switch (i) {
            case 1:
                synchronized (this) {
                    if (this.p) {
                        zvz.W("Mobile ads is initialized already.");
                    } else {
                        xa40.a(this.b);
                        Context context = this.b;
                        VersionInfoParcel versionInfoParcel = this.c;
                        g470 g470Var = g470.A;
                        g470Var.g.f(context, versionInfoParcel);
                        this.n.c();
                        g470Var.i.J(this.b);
                        this.p = true;
                        this.g.b();
                        cj50 cj50Var = this.f;
                        cj50Var.getClass();
                        g470Var.g.d().c.add(new bj50(cj50Var, (byte) 1));
                        cj50Var.f.execute(new bj50(cj50Var, (byte) 0));
                        qa40 qa40Var = xa40.V3;
                        qb40 qb40Var = qb40.d;
                        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                            s950 s950Var = this.i;
                            if (!s950Var.f.getAndSet(true)) {
                                g470Var.g.d().c.add(new p950(s950Var, (byte) 1));
                            }
                            s950Var.c.execute(new p950(s950Var, (byte) 0));
                        }
                        this.j.c();
                        if (((Boolean) qb40Var.c.a(xa40.R8)).booleanValue()) {
                            qp40.a.execute(new Runnable(this) { // from class: pv40
                                public final /* synthetic */ qv40 c;

                                {
                                    this.c = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z2;
                                    String str;
                                    String strB;
                                    vc40 vc40Var;
                                    byte b5 = b4;
                                    qv40 qv40Var = this.c;
                                    switch (b5) {
                                        case 0:
                                            g470 g470Var2 = g470.A;
                                            mp60 mp60VarD = g470Var2.g.d();
                                            mp60VarD.l();
                                            synchronized (mp60VarD.a) {
                                                z2 = mp60VarD.y;
                                                break;
                                            }
                                            if (z2) {
                                                mp60 mp60VarD2 = g470Var2.g.d();
                                                mp60VarD2.l();
                                                synchronized (mp60VarD2.a) {
                                                    str = mp60VarD2.z;
                                                    break;
                                                }
                                                if (g470Var2.m.f(qv40Var.b, str, qv40Var.c.b)) {
                                                    return;
                                                }
                                                g470Var2.g.d().r(false);
                                                g470Var2.g.d().q("");
                                                return;
                                            }
                                            return;
                                        case 1:
                                            cb60.O(qv40Var.b, true);
                                            return;
                                        case 2:
                                            gb40 gb40Var = g470.A.l;
                                            Context context2 = qv40Var.b;
                                            pa50 pa50Var = qv40Var.o;
                                            if (gb40Var.c.getAndSet(true)) {
                                                return;
                                            }
                                            gb40Var.d = context2;
                                            gb40Var.e = pa50Var;
                                            if (gb40Var.g != null || context2 == null || (strB = ew7.b(context2)) == null) {
                                                return;
                                            }
                                            ew7.a(context2, strB, gb40Var);
                                            return;
                                        default:
                                            xl40 xl40Var = new xl40("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                            rp1 rp1Var = qv40Var.k;
                                            rp1Var.getClass();
                                            try {
                                                try {
                                                    IBinder iBinderB = zs40.d(rp1Var.b).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                                    if (iBinderB == null) {
                                                        vc40Var = null;
                                                    } else {
                                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                                        vc40Var = iInterfaceQueryLocalInterface instanceof vc40 ? (vc40) iInterfaceQueryLocalInterface : new vc40(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", (byte) 3);
                                                    }
                                                    Parcel parcelL0 = vc40Var.l0();
                                                    m540.e(parcelL0, xl40Var);
                                                    vc40Var.E1(1, parcelL0);
                                                    return;
                                                } catch (Exception e) {
                                                    throw new zzr(e);
                                                }
                                            } catch (RemoteException e2) {
                                                zvz.W("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                                return;
                                            } catch (zzr e3) {
                                                zvz.W("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                                return;
                                            }
                                    }
                                }
                            });
                        }
                        if (((Boolean) qb40Var.c.a(xa40.Ca)).booleanValue()) {
                            qp40.a.execute(new Runnable(this) { // from class: pv40
                                public final /* synthetic */ qv40 c;

                                {
                                    this.c = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z2;
                                    String str;
                                    String strB;
                                    vc40 vc40Var;
                                    byte b5 = b2;
                                    qv40 qv40Var = this.c;
                                    switch (b5) {
                                        case 0:
                                            g470 g470Var2 = g470.A;
                                            mp60 mp60VarD = g470Var2.g.d();
                                            mp60VarD.l();
                                            synchronized (mp60VarD.a) {
                                                z2 = mp60VarD.y;
                                                break;
                                            }
                                            if (z2) {
                                                mp60 mp60VarD2 = g470Var2.g.d();
                                                mp60VarD2.l();
                                                synchronized (mp60VarD2.a) {
                                                    str = mp60VarD2.z;
                                                    break;
                                                }
                                                if (g470Var2.m.f(qv40Var.b, str, qv40Var.c.b)) {
                                                    return;
                                                }
                                                g470Var2.g.d().r(false);
                                                g470Var2.g.d().q("");
                                                return;
                                            }
                                            return;
                                        case 1:
                                            cb60.O(qv40Var.b, true);
                                            return;
                                        case 2:
                                            gb40 gb40Var = g470.A.l;
                                            Context context2 = qv40Var.b;
                                            pa50 pa50Var = qv40Var.o;
                                            if (gb40Var.c.getAndSet(true)) {
                                                return;
                                            }
                                            gb40Var.d = context2;
                                            gb40Var.e = pa50Var;
                                            if (gb40Var.g != null || context2 == null || (strB = ew7.b(context2)) == null) {
                                                return;
                                            }
                                            ew7.a(context2, strB, gb40Var);
                                            return;
                                        default:
                                            xl40 xl40Var = new xl40("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                            rp1 rp1Var = qv40Var.k;
                                            rp1Var.getClass();
                                            try {
                                                try {
                                                    IBinder iBinderB = zs40.d(rp1Var.b).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                                    if (iBinderB == null) {
                                                        vc40Var = null;
                                                    } else {
                                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                                        vc40Var = iInterfaceQueryLocalInterface instanceof vc40 ? (vc40) iInterfaceQueryLocalInterface : new vc40(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", (byte) 3);
                                                    }
                                                    Parcel parcelL0 = vc40Var.l0();
                                                    m540.e(parcelL0, xl40Var);
                                                    vc40Var.E1(1, parcelL0);
                                                    return;
                                                } catch (Exception e) {
                                                    throw new zzr(e);
                                                }
                                            } catch (RemoteException e2) {
                                                zvz.W("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                                return;
                                            } catch (zzr e3) {
                                                zvz.W("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                                return;
                                            }
                                    }
                                }
                            });
                        }
                        if (((Boolean) qb40Var.c.a(xa40.T2)).booleanValue()) {
                            qp40.a.execute(new Runnable(this) { // from class: pv40
                                public final /* synthetic */ qv40 c;

                                {
                                    this.c = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z2;
                                    String str;
                                    String strB;
                                    vc40 vc40Var;
                                    byte b5 = b3;
                                    qv40 qv40Var = this.c;
                                    switch (b5) {
                                        case 0:
                                            g470 g470Var2 = g470.A;
                                            mp60 mp60VarD = g470Var2.g.d();
                                            mp60VarD.l();
                                            synchronized (mp60VarD.a) {
                                                z2 = mp60VarD.y;
                                                break;
                                            }
                                            if (z2) {
                                                mp60 mp60VarD2 = g470Var2.g.d();
                                                mp60VarD2.l();
                                                synchronized (mp60VarD2.a) {
                                                    str = mp60VarD2.z;
                                                    break;
                                                }
                                                if (g470Var2.m.f(qv40Var.b, str, qv40Var.c.b)) {
                                                    return;
                                                }
                                                g470Var2.g.d().r(false);
                                                g470Var2.g.d().q("");
                                                return;
                                            }
                                            return;
                                        case 1:
                                            cb60.O(qv40Var.b, true);
                                            return;
                                        case 2:
                                            gb40 gb40Var = g470.A.l;
                                            Context context2 = qv40Var.b;
                                            pa50 pa50Var = qv40Var.o;
                                            if (gb40Var.c.getAndSet(true)) {
                                                return;
                                            }
                                            gb40Var.d = context2;
                                            gb40Var.e = pa50Var;
                                            if (gb40Var.g != null || context2 == null || (strB = ew7.b(context2)) == null) {
                                                return;
                                            }
                                            ew7.a(context2, strB, gb40Var);
                                            return;
                                        default:
                                            xl40 xl40Var = new xl40("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                            rp1 rp1Var = qv40Var.k;
                                            rp1Var.getClass();
                                            try {
                                                try {
                                                    IBinder iBinderB = zs40.d(rp1Var.b).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                                    if (iBinderB == null) {
                                                        vc40Var = null;
                                                    } else {
                                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                                        vc40Var = iInterfaceQueryLocalInterface instanceof vc40 ? (vc40) iInterfaceQueryLocalInterface : new vc40(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", (byte) 3);
                                                    }
                                                    Parcel parcelL0 = vc40Var.l0();
                                                    m540.e(parcelL0, xl40Var);
                                                    vc40Var.E1(1, parcelL0);
                                                    return;
                                                } catch (Exception e) {
                                                    throw new zzr(e);
                                                }
                                            } catch (RemoteException e2) {
                                                zvz.W("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                                return;
                                            } catch (zzr e3) {
                                                zvz.W("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                                return;
                                            }
                                    }
                                }
                            });
                        }
                        if (((Boolean) qb40Var.c.a(xa40.v4)).booleanValue()) {
                            if (((Boolean) qb40Var.c.a(xa40.w4)).booleanValue()) {
                                qp40.a.execute(new Runnable(this) { // from class: pv40
                                    public final /* synthetic */ qv40 c;

                                    {
                                        this.c = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z2;
                                        String str;
                                        String strB;
                                        vc40 vc40Var;
                                        byte b5 = b;
                                        qv40 qv40Var = this.c;
                                        switch (b5) {
                                            case 0:
                                                g470 g470Var2 = g470.A;
                                                mp60 mp60VarD = g470Var2.g.d();
                                                mp60VarD.l();
                                                synchronized (mp60VarD.a) {
                                                    z2 = mp60VarD.y;
                                                    break;
                                                }
                                                if (z2) {
                                                    mp60 mp60VarD2 = g470Var2.g.d();
                                                    mp60VarD2.l();
                                                    synchronized (mp60VarD2.a) {
                                                        str = mp60VarD2.z;
                                                        break;
                                                    }
                                                    if (g470Var2.m.f(qv40Var.b, str, qv40Var.c.b)) {
                                                        return;
                                                    }
                                                    g470Var2.g.d().r(false);
                                                    g470Var2.g.d().q("");
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                cb60.O(qv40Var.b, true);
                                                return;
                                            case 2:
                                                gb40 gb40Var = g470.A.l;
                                                Context context2 = qv40Var.b;
                                                pa50 pa50Var = qv40Var.o;
                                                if (gb40Var.c.getAndSet(true)) {
                                                    return;
                                                }
                                                gb40Var.d = context2;
                                                gb40Var.e = pa50Var;
                                                if (gb40Var.g != null || context2 == null || (strB = ew7.b(context2)) == null) {
                                                    return;
                                                }
                                                ew7.a(context2, strB, gb40Var);
                                                return;
                                            default:
                                                xl40 xl40Var = new xl40("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                                rp1 rp1Var = qv40Var.k;
                                                rp1Var.getClass();
                                                try {
                                                    try {
                                                        IBinder iBinderB = zs40.d(rp1Var.b).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                                        if (iBinderB == null) {
                                                            vc40Var = null;
                                                        } else {
                                                            IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                                            vc40Var = iInterfaceQueryLocalInterface instanceof vc40 ? (vc40) iInterfaceQueryLocalInterface : new vc40(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", (byte) 3);
                                                        }
                                                        Parcel parcelL0 = vc40Var.l0();
                                                        m540.e(parcelL0, xl40Var);
                                                        vc40Var.E1(1, parcelL0);
                                                        return;
                                                    } catch (Exception e) {
                                                        throw new zzr(e);
                                                    }
                                                } catch (RemoteException e2) {
                                                    zvz.W("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e2.getMessage())));
                                                    return;
                                                } catch (zzr e3) {
                                                    zvz.W("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e3.getMessage())));
                                                    return;
                                                }
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 2:
                float f = parcel.readFloat();
                m540.b(parcel);
                synchronized (this) {
                    kr30 kr30Var = g470.A.h;
                    synchronized (kr30Var) {
                        kr30Var.b = f;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                String string = parcel.readString();
                m540.b(parcel);
                synchronized (this) {
                    xa40.a(this.b);
                    if (!TextUtils.isEmpty(string)) {
                        if (((Boolean) qb40.d.c.a(xa40.T3)).booleanValue()) {
                            g470.A.j.P(this.b, this.c, true, null, string, null, null, this.l, null, null);
                        }
                    }
                    break;
                }
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zF = m540.f(parcel);
                m540.b(parcel);
                synchronized (this) {
                    kr30 kr30Var2 = g470.A.h;
                    synchronized (kr30Var2) {
                        kr30Var2.a = zF;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 5:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                String string2 = parcel.readString();
                m540.b(parcel);
                if (h7gVarN3 == null) {
                    zvz.T("Wrapped context is null. Failed to open debug menu.");
                } else {
                    Context context2 = (Context) ngn.E3(h7gVarN3);
                    if (context2 == null) {
                        zvz.T("Context is null. Failed to open debug menu.");
                    } else {
                        v340 v340Var = new v340(context2);
                        v340Var.d = string2;
                        v340Var.e = this.c.b;
                        v340Var.b();
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                String string3 = parcel.readString();
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Context context3 = this.b;
                xa40.a(context3);
                String strF = "";
                if (((Boolean) qb40.d.c.a(xa40.a4)).booleanValue()) {
                    try {
                        m170 m170Var = g470.A.c;
                        strF = m170.F(context3);
                    } catch (RemoteException | RuntimeException e) {
                        g470.A.g.h("NonagonMobileAdsSettingManager_AppId", e);
                    }
                    break;
                }
                String str = true == TextUtils.isEmpty(strF) ? string3 : strF;
                if (!TextUtils.isEmpty(str)) {
                    qa40 qa40Var2 = xa40.T3;
                    qb40 qb40Var2 = qb40.d;
                    boolean zBooleanValue = ((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue();
                    qa40 qa40Var3 = xa40.R0;
                    boolean zBooleanValue2 = zBooleanValue | ((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue();
                    if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                        a6eVar = new a6e(this, (Runnable) ngn.E3(h7gVarN4), (byte) 27);
                        zBooleanValue2 = true;
                    }
                    a6e a6eVar2 = a6eVar;
                    if (zBooleanValue2) {
                        g470.A.j.P(this.b, this.c, true, null, str, null, a6eVar2, this.l, this.o, this.q);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                synchronized (this) {
                    fA = g470.A.h.a();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(fA);
                return true;
            case 8:
                synchronized (this) {
                    kr30 kr30Var3 = g470.A.h;
                    synchronized (kr30Var3) {
                        z = kr30Var3.a;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader = m540.a;
                parcel2.writeInt(z ? 1 : 0);
                return true;
            case 9:
                String str2 = this.c.b;
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 10:
                String string4 = parcel.readString();
                m540.b(parcel);
                this.f.b(string4);
                parcel2.writeNoException();
                return true;
            case 11:
                ui40 ui40VarB4 = oi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                this.m.H(ui40VarB4);
                parcel2.writeNoException();
                return true;
            case 12:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
                    og40Var = iInterfaceQueryLocalInterface instanceof pg40 ? (pg40) iInterfaceQueryLocalInterface : new og40(strongBinder, "com.google.android.gms.ads.internal.initialization.IInitializationCallback", (byte) 3);
                }
                m540.b(parcel);
                pb50 pb50Var = this.g;
                pb50Var.getClass();
                pb50Var.e.b.k(new l650(pb50Var, og40Var, b), pb50Var.j);
                parcel2.writeNoException();
                return true;
            case 13:
                ArrayList arrayListA = this.g.a();
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayListA);
                return true;
            case 14:
                m540.b(parcel);
                qo40 qo40Var = this.h;
                Context context4 = this.b;
                qo40Var.getClass();
                ((io40) ((rl60) ko40.K(context4).d).g()).a(-1, System.currentTimeMillis());
                if (((Boolean) qb40.d.c.a(xa40.r0)).booleanValue() && qo40Var.h(context4) && qo40.j(context4)) {
                    synchronized (qo40Var.i) {
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 15:
                this.g.q = false;
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener");
                    x650Var = iInterfaceQueryLocalInterface2 instanceof v750 ? (v750) iInterfaceQueryLocalInterface2 : new x650(strongBinder2, "com.google.android.gms.ads.internal.client.IOnAdInspectorClosedListener", (byte) 3);
                }
                m540.b(parcel);
                this.j.d(x650Var, dc50.zzb);
                parcel2.writeNoException();
                return true;
            case 17:
                boolean zF2 = m540.f(parcel);
                m540.b(parcel);
                Context context5 = this.b;
                try {
                    kx50.O(context5).P(zF2);
                    if (!zF2) {
                        try {
                            if (!context5.getSharedPreferences("query_info_shared_prefs", 0).edit().clear().commit()) {
                                throw new IOException("Failed to remove query_info_shared_prefs");
                            }
                        } catch (IOException e2) {
                            g470.A.g.h("clearStorageOnGpidPubDisable_scar", e2);
                        }
                    }
                    parcel2.writeNoException();
                    return true;
                } catch (IOException e3) {
                    throw new RemoteException(e3.getMessage());
                }
            case 18:
                String string5 = parcel.readString();
                m540.b(parcel);
                if (((Boolean) qb40.d.c.a(xa40.c9)).booleanValue()) {
                    g470.A.g.g = string5;
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
