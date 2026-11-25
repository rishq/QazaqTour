package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class til {
    public static final mj6 a = al6.N();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final LinkedHashSet d = new LinkedHashSet();
    public static /* synthetic */ Context e;

    static {
        us5 us5Var = vil.a;
    }

    public static void a(ch10 ch10Var, boolean z) {
        ch10Var.getClass();
        j61.J();
        File file = ch10Var.c;
        m7h m7hVar = (m7h) c.remove(file.getAbsolutePath());
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        b.remove(file.getAbsolutePath());
        if (z) {
            lwi.V(ch10Var);
        }
        b();
    }

    public static void b() {
        ln1.f0(a, null, null, new x91(2, null, (byte) 4), 3);
    }

    public static ch10 c(ch10 ch10Var) {
        ch10Var.getClass();
        j61.J();
        File file = ch10Var.c;
        String absolutePath = file.getAbsolutePath();
        LinkedHashMap linkedHashMap = b;
        ch10 ch10VarG0 = (ch10) linkedHashMap.get(absolutePath);
        Continuation continuation = null;
        if ((ch10VarG0 != null ? ch10VarG0.h : null) == null) {
            hh10 hh10Var = (hh10) vil.c.getValue();
            mj6 mj6VarJ = al6.J(pi9.b);
            hh10Var.getClass();
            ch10Var.getClass();
            us5 us5Var = vil.a;
            e6x e6xVarO = al6.O(sh10.a);
            els elsVar = new els();
            File file2 = ch10Var.c;
            elsVar.b = new BufferedInputStream(new FileInputStream(file2));
            dls dlsVar = new dls();
            dlsVar.b = file2.length();
            ch10VarG0 = fti.g0(ch10Var, null, ln1.i(mj6VarJ, null, new gh10(e6xVarO, ch10Var, elsVar, dlsVar, hh10Var, new igu((byte) 7), null), 3), oo3.s(e6xVarO), ModuleDescriptor.MODULE_VERSION);
        }
        linkedHashMap.put(file.getAbsolutePath(), ch10VarG0);
        String absolutePath2 = file.getAbsolutePath();
        LinkedHashMap linkedHashMap2 = c;
        m7h m7hVar = (m7h) linkedHashMap2.get(absolutePath2);
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        linkedHashMap2.put(file.getAbsolutePath(), ln1.f0(a, null, null, new ewj(ch10VarG0, continuation, (byte) 21), 3));
        b();
        return ch10VarG0;
    }
}
