package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zq00 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ar00 c;

    public /* synthetic */ zq00(ar00 ar00Var, byte b) {
        this.b = b;
        this.c = ar00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qt5 qt5Var;
        String str;
        byte b = this.b;
        ar00 ar00Var = this.c;
        switch (b) {
            case 0:
                ayr ayrVar = ar00Var.m;
                boolean z = ar00Var.r;
                ayrVar.d.a(z);
                ayrVar.e.a(z);
                return;
            default:
                a3d a3dVar = ar00Var.e;
                a3dVar.a();
                Context context = a3dVar.a;
                ar00Var.k = context;
                ar00Var.p = context.getPackageName();
                ar00Var.l = ws5.e();
                ar00Var.m = new ayr(ar00Var.k, new t01(100L, 1L, TimeUnit.MINUTES));
                ar00Var.n = kp1.a();
                Cfor cfor = ar00Var.h;
                ws5 ws5Var = ar00Var.l;
                ws5Var.getClass();
                qt5 qt5Var2 = qt5.g;
                synchronized (qt5.class) {
                    qt5Var = qt5.g;
                    if (qt5Var == null) {
                        qt5Var = new qt5();
                        qt5.g = qt5Var;
                    }
                    break;
                }
                Long l = (Long) ws5Var.a.getRemoteConfigValueOrDefault("fpr_log_source", -1L);
                l.getClass();
                Map map = qt5.h;
                if (!map.containsKey(l) || (str = (String) map.get(l)) == null) {
                    yao yaoVarD = ws5Var.d(qt5Var);
                    str = yaoVarD.b() ? (String) yaoVarD.a() : "FIREPERF";
                } else {
                    ws5Var.c.f("com.google.firebase.perf.LogSourceName", str);
                }
                ar00Var.i = new mbd(cfor, str);
                ConcurrentLinkedQueue concurrentLinkedQueue = ar00Var.c;
                kp1 kp1Var = ar00Var.n;
                WeakReference weakReference = new WeakReference(ar00.t);
                synchronized (kp1Var.g) {
                    kp1Var.g.add(weakReference);
                    break;
                }
                up1 up1VarD = xp1.D();
                ar00Var.o = up1VarD;
                a3d a3dVar2 = ar00Var.e;
                a3dVar2.a();
                String str2 = a3dVar2.c.b;
                up1VarD.k();
                ((xp1) up1VarD.c).H(str2);
                p21 p21VarZ = r21.z();
                String str3 = ar00Var.p;
                p21VarZ.k();
                ((r21) p21VarZ.c).A(str3);
                p21VarZ.k();
                ((r21) p21VarZ.c).B();
                Context context2 = ar00Var.k;
                String str4 = "";
                try {
                    String str5 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                    if (str5 != null) {
                        str4 = str5;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                p21VarZ.k();
                ((r21) p21VarZ.c).C(str4);
                up1VarD.k();
                ((xp1) up1VarD.c).E((r21) p21VarZ.i());
                ar00Var.d.set(true);
                while (!concurrentLinkedQueue.isEmpty()) {
                    lup lupVar = (lup) concurrentLinkedQueue.poll();
                    if (lupVar != null) {
                        ar00Var.j.execute(new z21(ar00Var, lupVar, (byte) 23));
                    }
                }
                return;
        }
    }
}
