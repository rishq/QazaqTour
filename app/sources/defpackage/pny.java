package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class pny {
    public static Boolean a;

    public static final vge a(vcw vcwVar, eo4 eo4Var, int i) {
        if (eo4Var == null || oua.f(eo4Var)) {
            return null;
        }
        int size = eo4Var.K().size() + i;
        if (eo4Var.g()) {
            List listSubList = vcwVar.R().subList(i, size);
            eh8 eh8VarH = eo4Var.h();
            return new vge(eo4Var, listSubList, a(vcwVar, eh8VarH instanceof eo4 ? (eo4) eh8VarH : null, size));
        }
        if (size != vcwVar.R().size()) {
            w69.n(eo4Var);
        }
        return new vge(eo4Var, vcwVar.R().subList(i, vcwVar.R().size()), (vge) null);
    }

    public static final List b(eo4 eo4Var) {
        List parameters;
        Object next;
        y210 y210VarF;
        List listK = eo4Var.K();
        listK.getClass();
        if (!eo4Var.g() && !(eo4Var.h() instanceof cw3)) {
            return listK;
        }
        int i = y69.a;
        a29 a29Var = a29.u;
        List listR = zlv.r(zlv.k(new p1d(zlv.q(zlv.g(vlv.e(eo4Var, a29Var), 1), hbw.t), true, hbw.u), hbw.v));
        Iterator it = zlv.g(vlv.e(eo4Var, a29Var), 1).iterator();
        do {
            parameters = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof x9l));
        x9l x9lVar = (x9l) next;
        if (x9lVar != null && (y210VarF = x9lVar.f()) != null) {
            parameters = y210VarF.getParameters();
        }
        if (parameters == null) {
            parameters = y9a.b;
        }
        if (listR.isEmpty() && parameters.isEmpty()) {
            List listK2 = eo4Var.K();
            listK2.getClass();
            return listK2;
        }
        ArrayList<t310> arrayListS0 = CollectionsKt.s0(listR, parameters);
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListS0));
        for (t310 t310Var : arrayListS0) {
            t310Var.getClass();
            arrayList.add(new d94(t310Var, eo4Var, listK.size()));
        }
        return CollectionsKt.s0(listK, arrayList);
    }

    public static boolean c(Context context) {
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            b71.d().a("No perf logcat meta data found " + e.getMessage());
            return false;
        }
    }

    public static int d(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j < -2147483648L ? Level.ALL_INT : (int) j;
    }

    public static String e(int i) {
        if (i == 1) {
            return "Clip";
        }
        if (i == 2) {
            return "Ellipsis";
        }
        if (i == 5) {
            return "MiddleEllipsis";
        }
        if (i == 3) {
            return "Visible";
        }
        return i == 4 ? "StartEllipsis" : "Invalid";
    }

    public static void f(Object obj, Enum r2) {
        if (r2 != null) {
            return;
        }
        k530.j(d6e.B("null value in entry: ", obj.toString(), "=null"));
    }
}
