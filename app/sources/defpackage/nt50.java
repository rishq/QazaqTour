package defpackage;

import android.net.ConnectivityManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzfq;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nt50 extends l540 {
    public final rt50 b;

    public nt50(rt50 rt50Var) {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
        this.b = rt50Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        es40 es40Var;
        r640 r640Var;
        boolean zG;
        mo40 mo40Var;
        byte b = 3;
        switch (i) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzfq.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    es40Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    es40Var = iInterfaceQueryLocalInterface instanceof es40 ? (es40) iInterfaceQueryLocalInterface : new es40(strongBinder, "com.google.android.gms.ads.internal.client.IAdPreloadCallback", (byte) 3);
                }
                m540.b(parcel);
                c4(arrayListCreateTypedArrayList, es40Var);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                m540.b(parcel);
                boolean zE4 = e4(string);
                parcel2.writeNoException();
                parcel2.writeInt(zE4 ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                m540.b(parcel);
                jn40 jn40VarB4 = b4(string2);
                parcel2.writeNoException();
                m540.e(parcel2, jn40VarB4);
                return true;
            case 4:
                String string3 = parcel.readString();
                m540.b(parcel);
                boolean zD4 = d4(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zD4 ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                m540.b(parcel);
                rt50 rt50Var = this.b;
                synchronized (rt50Var) {
                    r640Var = (r640) rt50Var.c(r640.class, string4, jo.APP_OPEN_AD);
                }
                parcel2.writeNoException();
                m540.e(parcel2, r640Var);
                return true;
            case 6:
                String string5 = parcel.readString();
                m540.b(parcel);
                rt50 rt50Var2 = this.b;
                synchronized (rt50Var2) {
                    zG = rt50Var2.g(string5, jo.INTERSTITIAL);
                }
                parcel2.writeNoException();
                parcel2.writeInt(zG ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                m540.b(parcel);
                rt50 rt50Var3 = this.b;
                synchronized (rt50Var3) {
                    mo40Var = (mo40) rt50Var3.c(mo40.class, string6, jo.INTERSTITIAL);
                }
                parcel2.writeNoException();
                m540.e(parcel2, mo40Var);
                return true;
            case 8:
                ui40 ui40VarB4 = oi40.b4(parcel.readStrongBinder());
                m540.b(parcel);
                rt50 rt50Var4 = this.b;
                rt50Var4.c.e = ui40VarB4;
                if (rt50Var4.f == null) {
                    synchronized (rt50Var4) {
                        if (rt50Var4.f == null) {
                            try {
                                rt50Var4.f = (ConnectivityManager) rt50Var4.e.getSystemService("connectivity");
                            } catch (ClassCastException e) {
                                zvz.X("Failed to get connectivity manager", e);
                            }
                        }
                        break;
                    }
                }
                if (rt50Var4.f != null) {
                    try {
                        rt50Var4.f.registerDefaultNetworkCallback(new vgw(rt50Var4, b));
                    } catch (RuntimeException e2) {
                        zvz.X("Failed to register network callback", e2);
                        rt50Var4.h = new AtomicInteger(((Integer) qb40.d.c.a(xa40.y)).intValue());
                    }
                    break;
                } else {
                    rt50Var4.h = new AtomicInteger(((Integer) qb40.d.c.a(xa40.y)).intValue());
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final jn40 b4(String str) {
        jn40 jn40Var;
        rt50 rt50Var = this.b;
        synchronized (rt50Var) {
            jn40Var = (jn40) rt50Var.c(jn40.class, str, jo.REWARDED);
        }
        return jn40Var;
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
    public final void c4(ArrayList arrayList, es40 es40Var) {
        EnumMap enumMap;
        jo adFormat;
        rt50 rt50Var = this.b;
        synchronized (rt50Var) {
            try {
                ArrayList arrayListD = rt50Var.d(arrayList);
                enumMap = new EnumMap(jo.class);
                Iterator it = arrayListD.iterator();
                while (true) {
                    byte b = 1;
                    if (!it.hasNext()) {
                        qt50 qt50Var = rt50Var.d;
                        rt50Var.g.getClass();
                        qt50Var.c(enumMap, System.currentTimeMillis());
                        g470.A.f.z(new x640(rt50Var, (byte) 1));
                        return;
                    }
                    zzfq zzfqVar = (zzfq) it.next();
                    String str = zzfqVar.b;
                    adFormat = jo.getAdFormat(zzfqVar.c);
                    kt50 kt50VarA = rt50Var.c.a(zzfqVar, es40Var);
                    if (adFormat != null && kt50VarA != null) {
                        AtomicInteger atomicInteger = rt50Var.h;
                        if (atomicInteger != null) {
                            int i = atomicInteger.get();
                            synchronized (kt50VarA) {
                                cn1.p(i >= 5);
                                lt50 lt50Var = kt50VarA.i;
                                synchronized (lt50Var) {
                                    cn1.p(i > 0);
                                    lt50Var.d = i;
                                }
                            }
                        }
                        kt50VarA.n = rt50Var.d;
                        String strA = rt50.a(str, adFormat);
                        synchronized (rt50Var) {
                            synchronized (kt50VarA) {
                                kt50VarA.k.submit(new tt50(kt50VarA, b));
                            }
                            rt50Var.a.put(strA, kt50VarA);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ap30 ap30Var = sp50.b;
        enumMap.put(adFormat, Integer.valueOf(((Integer) (enumMap.containsKey(adFormat) ? enumMap.get(adFormat) : 0)).intValue() + 1));
    }

    public final boolean d4(String str) {
        boolean zG;
        rt50 rt50Var = this.b;
        synchronized (rt50Var) {
            zG = rt50Var.g(str, jo.APP_OPEN_AD);
        }
        return zG;
    }

    public final boolean e4(String str) {
        boolean zG;
        rt50 rt50Var = this.b;
        synchronized (rt50Var) {
            zG = rt50Var.g(str, jo.REWARDED);
        }
        return zG;
    }
}
