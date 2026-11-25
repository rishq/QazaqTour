package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s7x implements g, kt40, zz50, mx9 {
    public static final /* synthetic */ s7x b = new s7x();

    public static String c(s320 s320Var) {
        s320Var.getClass();
        int i = t320.a[s320Var.ordinal()];
        if (i == 1) {
            return s320.Custom.getSystemName();
        }
        if (i == 2) {
            return s320.BuiltIn.getSystemName();
        }
        k530.a();
        return null;
    }

    public static s320 f(String str) {
        str.getClass();
        s320 s320Var = s320.Custom;
        if (str.equals(s320Var.getSystemName())) {
            return s320Var;
        }
        s320 s320Var2 = s320.BuiltIn;
        if (str.equals(s320Var2.getSystemName())) {
            return s320Var2;
        }
        lr6.h("Unsupported user list type ".concat(str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
  0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // defpackage.mx9
    public lx9 a(Context context, String str, kx9 kx9Var) {
        lx9 lx9Var = new lx9();
        lx9Var.a = kx9Var.c(context, str);
        int i = 1;
        int iB = kx9Var.b(context, str, true);
        lx9Var.b = iB;
        int i2 = lx9Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (iB == 0) {
                i = 0;
            } else if (i2 >= iB) {
                i = -1;
            }
        } else if (i2 >= iB) {
            i = -1;
        }
        lx9Var.c = i;
        return lx9Var;
    }

    public i410 b(y210 y210Var, List list) {
        y210Var.getClass();
        list.getClass();
        List parameters = y210Var.getParameters();
        parameters.getClass();
        t310 t310Var = (t310) CollectionsKt.f0(parameters);
        if (t310Var != null) {
            byte b2 = 1;
            if (t310Var.G()) {
                List parameters2 = y210Var.getParameters();
                parameters2.getClass();
                List list2 = parameters2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((t310) it.next()).f());
                }
                Map mapL = sjk.l(CollectionsKt.U0(arrayList, list));
                mapL.getClass();
                return new s2x(mapL, b2);
            }
        }
        return new rig((t310[]) parameters.toArray(new t310[0]), (c410[]) list.toArray(new c410[0]), false);
    }

    @Override // defpackage.zz50
    public /* synthetic */ Iterator d(fe20 fe20Var, CharSequence charSequence) {
        return new xz50(charSequence);
    }

    @Override // defpackage.kt40
    public /* synthetic */ void e(zg50 zg50Var, rpi rpiVar, boolean z, hey heyVar) {
        zg50Var.i(rpiVar, z, heyVar);
    }
}
