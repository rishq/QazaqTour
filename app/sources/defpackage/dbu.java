package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dbu implements e710, hh30, v47, vs30, xh60, b260, iys, sf50, a350 {
    public static final /* synthetic */ dbu c = new dbu(16);
    public final /* synthetic */ byte b;

    public /* synthetic */ dbu(byte b) {
        this.b = b;
    }

    public static s0f c(ll20 ll20Var, il20 il20Var, hw6 hw6Var) {
        ll20Var.getClass();
        il20Var.getClass();
        hw6Var.getClass();
        return new s0f(ll20Var, il20Var, hw6Var);
    }

    public static s0f e(ol20 ol20Var, il20 il20Var, int i) {
        if ((i & 2) != 0) {
            ol20Var.getClass();
            il20Var = ol20Var instanceof ijf ? ((ijf) ol20Var).getDefaultViewModelProviderFactory() : qs8.a;
        }
        ol20Var.getClass();
        hw6 defaultViewModelCreationExtras = ol20Var instanceof ijf ? ((ijf) ol20Var).getDefaultViewModelCreationExtras() : fw6.b;
        ol20Var.getClass();
        il20Var.getClass();
        defaultViewModelCreationExtras.getClass();
        return new s0f(ol20Var.getViewModelStore(), il20Var, defaultViewModelCreationExtras);
    }

    public static TrailDetailsRecordingListFragment g(long j, int i, ezz ezzVar, boolean z) {
        ezzVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_TRAIL_REMOTE_ID", j);
        if (i == 0) {
            i = Integer.MAX_VALUE;
        }
        bundle.putInt("MAX_RECORDINGS_KEY", i);
        bundle.putInt("NAVIGATION_SOURCE_KEY", ezzVar.ordinal());
        bundle.putBoolean("UGC_EXPERIMENT_ENABLED_KEY", z);
        TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = new TrailDetailsRecordingListFragment();
        trailDetailsRecordingListFragment.setArguments(bundle);
        return trailDetailsRecordingListFragment;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        int i;
        switch (this.b) {
            case 20:
                ((y050) obj).p();
                return;
            case 21:
                jj50 jj50Var = (jj50) obj;
                synchronized (jj50Var) {
                    boolean zD = jj50Var.c.d();
                    ao50 ao50Var = jj50Var.c;
                    if (zD) {
                        ao50Var.c();
                        return;
                    }
                    u250 u250Var = ao50Var.j;
                    c250 c250Var = ao50Var.h;
                    synchronized (u250Var) {
                        i = u250Var.c;
                    }
                    c250Var.W1(i);
                    return;
                }
            default:
                ((yf40) obj).n();
                return;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 14:
                rw60.c.get();
                Boolean bool = (Boolean) xw60.a.a();
                bool.getClass();
                return bool;
            case 15:
                pz60.c.get();
                Boolean bool2 = (Boolean) rz60.i.a();
                bool2.getClass();
                return bool2;
            case 16:
            case 17:
            case 20:
            case 21:
            case 22:
            case 23:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                ex60.c.get();
                Boolean bool3 = (Boolean) vx60.a.a();
                bool3.getClass();
                return bool3;
            case 18:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.U.a()).longValue());
            case 19:
                n070.c.get();
                Boolean bool4 = (Boolean) p070.a.a();
                bool4.getClass();
                return bool4;
            case 24:
                cw60.c.get();
                Long l = (Long) fw60.y.a();
                l.getClass();
                return l;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.s.a()).longValue());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.A.a();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ay60.c.get();
                Boolean bool5 = (Boolean) cy60.b.a();
                bool5.getClass();
                return bool5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    public List f(tfg tfgVar, fcv fcvVar, int i) {
        int i2;
        ?? arrayList;
        tfgVar.getClass();
        fcvVar.getClass();
        int i3 = t4u.a[fcvVar.ordinal()];
        if (i3 == 1) {
            i2 = i;
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            i2 = i - 1;
        }
        r0u r0uVar = (r0u) CollectionsKt.W(i2, tfgVar);
        if (r0uVar == null || r0uVar.g) {
            arrayList = tfgVar;
        } else {
            arrayList = new ArrayList(jz4.q(10, tfgVar));
            int i4 = 0;
            for (Object obj : tfgVar) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                r0u r0uVarA = (r0u) obj;
                if (i4 == i2) {
                    r0uVarA = r0u.a(r0uVarA, null, null, null, null, true, false, null, 447);
                }
                arrayList.add(r0uVarA);
                i4 = i5;
            }
        }
        if (arrayList == tfgVar) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public List h(List list, fcv fcvVar, int i) {
        int i2;
        ?? arrayList;
        list.getClass();
        fcvVar.getClass();
        int i3 = t4u.a[fcvVar.ordinal()];
        if (i3 == 1) {
            i2 = i;
        } else {
            if (i3 != 2) {
                k530.a();
                return null;
            }
            i2 = i - 1;
        }
        r0u r0uVar = (r0u) CollectionsKt.W(i2, list);
        if (r0uVar == null || !r0uVar.g) {
            arrayList = list;
        } else {
            List list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            int i4 = 0;
            for (Object obj : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                r0u r0uVarA = (r0u) obj;
                if (i4 == i2) {
                    r0uVarA = r0u.a(r0uVarA, null, null, null, null, false, false, null, 447);
                }
                arrayList.add(r0uVarA);
                i4 = i5;
            }
        }
        if (arrayList == list) {
            return null;
        }
        return arrayList;
    }

    public ExecutorService i(v24 v24Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), v24Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return Executors.unconfigurableExecutorService(threadPoolExecutor);
    }

    @Override // defpackage.sf50
    public a270 l(String str) {
        new ec9(str, (byte) 4).start();
        return a270.zza;
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        d270 d270Var = (d270) ((zg50) mh1Var).getService();
        w850 w850Var = new w850((Boolean) null, heyVar);
        Parcel parcelE1 = d270Var.E1();
        int i = rq40.a;
        parcelE1.writeStrongBinder(w850Var);
        d270Var.n3(67, parcelE1);
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        ue3Var.getClass();
        return ue3Var.b(jLongValue) ? b710.a : c710.a;
    }

    public /* synthetic */ dbu(Object obj, byte b) {
        this.b = b;
    }

    @Override // defpackage.hh30
    public /* synthetic */ Object a() {
        return new hm30("IntegrityService");
    }
}
