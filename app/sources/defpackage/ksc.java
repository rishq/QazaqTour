package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.a;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.agesignals.AgeSignalsException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ksc {
    public final tfj a;
    public final v2y b;

    public ksc(tfj tfjVar, Context context) {
        tfjVar.getClass();
        this.a = tfjVar;
        this.b = myh.b(new zs4(context, (byte) 4));
    }

    public final Object a(mf10 mf10Var) {
        w470 w470VarC;
        int i;
        d74 d74Var = new d74(1, ozg.b(mf10Var));
        d74Var.q();
        Object value = this.b.getValue();
        value.getClass();
        fb20 fb20Var = new fb20((byte) 23);
        q560 q560Var = ((t740) value).a;
        mx60 mx60Var = q560Var.b;
        if (mx60Var != null) {
            Context context = q560Var.a;
            x860 x860Var = a170.a;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 64);
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                i = (applicationInfo != null && applicationInfo.enabled && a170.a(packageInfo.signatures)) ? packageInfo.versionCode : 0;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (i < 82380000) {
                x860 x860Var2 = q560.c;
                Object[] objArr = {-6};
                x860Var2.getClass();
                if (Log.isLoggable("PlayCore", 6)) {
                    Log.e("PlayCore", x860.f(x860Var2.c, "onError(%d)", objArr));
                }
                w470VarC = Tasks.c(new AgeSignalsException(-6));
            } else {
                hey heyVar = new hey();
                mx60Var.a().post(new qf50(mx60Var, heyVar, heyVar, new qf50(q560Var, heyVar, heyVar, fb20Var)));
                w470VarC = heyVar.a;
            }
        } else {
            x860 x860Var3 = q560.c;
            Object[] objArr2 = {-2};
            x860Var3.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", x860.f(x860Var3.c, "onError(%d)", objArr2));
            }
            w470VarC = Tasks.c(new AgeSignalsException(-2));
        }
        z340 z340Var = new z340(new z5(this, d74Var, (byte) 11), (byte) 24);
        w470VarC.getClass();
        w470VarC.addOnSuccessListener(jey.a, z340Var);
        w470VarC.addOnFailureListener(new ijc(this, d74Var));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }
}
