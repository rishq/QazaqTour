package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.alltrails.infra.db.database.content.DatabaseContent;
import com.mapbox.bindgen.RecordUtils;
import io.ktor.util.collections.CopyOnWriteHashMap;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class sh5 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, CopyOnWriteHashMap copyOnWriteHashMap, Object obj, HashMap map) {
        while (!atomicReferenceFieldUpdater.compareAndSet(copyOnWriteHashMap, obj, map)) {
            if (atomicReferenceFieldUpdater.get(copyOnWriteHashMap) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ int B(ji6 ji6Var) {
        if (ji6Var == null) {
            return -1;
        }
        if (ji6Var instanceof goi) {
            return 0;
        }
        if (ji6Var instanceof ki6) {
            return 1;
        }
        if (ji6Var instanceof mi6) {
            return 2;
        }
        return ji6Var instanceof li6 ? 4 : -2;
    }

    public static /* synthetic */ int C(qob qobVar) {
        return 1;
    }

    public static /* synthetic */ int D(Context context) {
        if (context == null) {
            return -1;
        }
        if (context instanceof mk1) {
            return 0;
        }
        return context instanceof ContextWrapper ? 1 : -2;
    }

    public static int a(Integer num, f2s f2sVar, j72 j72Var) {
        int iIntValue = num.intValue();
        f2sVar.getClass();
        j72Var.getClass();
        return iIntValue;
    }

    public static dc8 b(DatabaseContent databaseContent) {
        databaseContent.getClass();
        dc8 dc8VarZ = databaseContent.z();
        cn3.D(dc8VarZ);
        return dc8VarZ;
    }

    public static uvh c(wce wceVar, o7l o7lVar, wa1 wa1Var, float f, boolean z) {
        h7z.f(wceVar, o7lVar, wa1Var);
        return new uvh(f, z);
    }

    public static dor d(p28 p28Var, lx7 lx7Var, wz7 wz7Var, int i) {
        return gdw.a(new kx7(p28Var, lx7Var, wz7Var, i));
    }

    public static dor e(p28 p28Var, tx7 tx7Var, lx7 lx7Var, int i) {
        return gdw.a(new kx7(p28Var, tx7Var, lx7Var, i, (byte) 0));
    }

    public static dor f(p28 p28Var, zx7 zx7Var, cy7 cy7Var, int i) {
        return gdw.a(new kx7(p28Var, zx7Var, cy7Var, i, (byte) 2));
    }

    public static dor g(p28 p28Var, qy7 qy7Var, int i) {
        return il9.b(new rx7(p28Var, qy7Var, i, (byte) 8));
    }

    public static dor h(p28 p28Var, az7 az7Var, int i) {
        return gdw.a(new rx7(p28Var, az7Var, i, (byte) 14));
    }

    public static dor i(p28 p28Var, zz7 zz7Var, int i) {
        return il9.b(new rx7(p28Var, zz7Var, i, (byte) 26));
    }

    public static dor j(p28 p28Var, zz7 zz7Var, xy7 xy7Var, int i) {
        return gdw.a(new kx7(p28Var, zz7Var, xy7Var, i, (byte) 7));
    }

    public static dor k(p28 p28Var, zz7 zz7Var, lz7 lz7Var, int i) {
        return gdw.a(new kx7(p28Var, zz7Var, lz7Var, i, (byte) 5));
    }

    public static dor l(p28 p28Var, p08 p08Var, int i) {
        return gdw.a(new e08(p28Var, p08Var, i, (byte) 3));
    }

    public static dor m(p28 p28Var, y08 y08Var, int i) {
        return gdw.a(new x08(p28Var, y08Var, i));
    }

    public static dor n(p28 p28Var, y08 y08Var, d18 d18Var, int i) {
        return gdw.a(new kx7(p28Var, y08Var, d18Var, i, (byte) 8));
    }

    public static n o(p28 p28Var) {
        p28Var.getClass();
        return new n();
    }

    public static String p(Context context, int i, String str) {
        str.getClass();
        String string = context.getString(i);
        string.getClass();
        return string;
    }

    public static String q(String str, cpy cpyVar, String str2) {
        return str + cpyVar + str2;
    }

    public static StringBuilder r(boolean z, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(z);
        sb.append(str4);
        return sb;
    }

    public static void s(int i, String str, int i2, ConfirmationDialogFragment confirmationDialogFragment) {
        Bundle bundle = new Bundle(i);
        bundle.putInt(str, i2);
        confirmationDialogFragment.setArguments(bundle);
    }

    public static void t(long j, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(j);
    }

    public static /* synthetic */ void u(ji6 ji6Var) {
        if (ji6Var == null) {
            return;
        }
        rbc.f();
    }

    public static void v(Integer num, ic1 ic1Var, nml nmlVar) {
        num.getClass();
        ic1Var.getClass();
        nmlVar.getClass();
    }

    public static void w(StringBuilder sb, cpy cpyVar, String str, cpy cpyVar2, String str2) {
        sb.append(cpyVar);
        sb.append(str);
        sb.append(cpyVar2);
        sb.append(str2);
    }

    public static void x(StringBuilder sb, Integer num, String str, Integer num2, String str2) {
        sb.append(num);
        sb.append(str);
        sb.append(num2);
        sb.append(str2);
    }

    public static void y(StringBuilder sb, String str, String str2) {
        sb.append(RecordUtils.fieldToString(str));
        sb.append(str2);
    }

    public static /* synthetic */ boolean z(fn5 fn5Var, Object obj, fn5 fn5Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fn5.b;
        while (!atomicReferenceFieldUpdater.compareAndSet(fn5Var, obj, fn5Var2)) {
            if (atomicReferenceFieldUpdater.get(fn5Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
