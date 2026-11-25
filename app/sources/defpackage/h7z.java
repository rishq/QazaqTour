package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.amplitude.experiment.evaluation.CycleException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h7z {
    public static View a(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final void b(rk5 rk5Var, Integer num, Function2 function2) {
        wce wceVar = (wce) rk5Var;
        if (wceVar.U()) {
            wceVar.b(num, function2);
        }
    }

    public static final void c(Context context) {
        context.getClass();
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        databasePath.getClass();
        if (databasePath.exists()) {
            tgj.d().a(m830.a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            databasePath2.getClass();
            File file = new File(sh1.a.a(context), "androidx.work.workdb");
            String[] strArr = m830.b;
            int iA = rjk.a(strArr.length);
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : sjk.i(linkedHashMap, new Pair(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        tgj.d().g(m830.a, "Over-writing contents of " + file3);
                    }
                    tgj.d().a(m830.a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static final List d(String str, LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet) {
        sva svaVar = (sva) linkedHashMap.get(str);
        if (svaVar == null) {
            return null;
        }
        Set<String> set = svaVar.d;
        String str2 = svaVar.a;
        Set set2 = set;
        if (set2 == null || set2.isEmpty()) {
            linkedHashMap.remove(str2);
            return a.c(svaVar);
        }
        linkedHashSet.add(str2);
        ArrayList arrayList = new ArrayList();
        for (String str3 : set) {
            if (linkedHashSet.contains(str3)) {
                throw new CycleException(linkedHashSet);
            }
            List listD = d(str3, linkedHashMap, linkedHashSet);
            if (listD != null) {
                arrayList.addAll(listD);
            }
        }
        arrayList.add(svaVar);
        linkedHashSet.remove(str2);
        linkedHashMap.remove(str2);
        return arrayList;
    }

    public static final void e(rk5 rk5Var, Function1 function1) {
        ((wce) rk5Var).b(Unit.a, new s5p(function1, (byte) 19));
    }

    public static final void f(rk5 rk5Var, Object obj, Function2 function2) {
        wce wceVar = (wce) rk5Var;
        if (wceVar.U() || !Intrinsics.f(wceVar.o0(), obj)) {
            wceVar.R0(obj);
            wceVar.b(obj, function2);
        }
    }

    public static final ArrayList g(HashMap map, Set set) {
        set.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        ArrayList arrayList = new ArrayList();
        Set setQ0 = set;
        if (setQ0.isEmpty()) {
            setQ0 = CollectionsKt.Q0(linkedHashMap.keySet());
        }
        Iterator it = setQ0.iterator();
        while (it.hasNext()) {
            List listD = d((String) it.next(), linkedHashMap, new LinkedHashSet());
            if (listD != null) {
                arrayList.addAll(listD);
            }
        }
        return arrayList;
    }

    public static final void h(rk5 rk5Var, Object obj, Function2 function2) {
        wce wceVar = (wce) rk5Var;
        boolean zU = wceVar.U();
        if (zU || !Intrinsics.f(wceVar.o0(), obj)) {
            wceVar.R0(obj);
            if (zU) {
                return;
            }
            wceVar.b(obj, function2);
        }
    }
}
