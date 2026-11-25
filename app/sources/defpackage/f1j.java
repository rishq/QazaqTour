package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f1j {
    public final String a;
    public final a61 b;
    public final Function1 c;
    public final Function1 d;
    public final Function0 e;
    public final LinkedHashMap f = new LinkedHashMap();
    public boolean g;

    public f1j(String str, a61 a61Var, Function1 function1, Function1 function2, ui7 ui7Var) {
        this.a = str;
        this.b = a61Var;
        this.c = function1;
        this.d = function2;
        this.e = ui7Var;
    }

    public static void b(f1j f1jVar) {
        LinkedHashMap linkedHashMap = f1jVar.f;
        f1jVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Pair pair = null;
            try {
                String str = (String) f1jVar.d.invoke(entry.getValue());
                if (str != null) {
                    pair = new Pair(entry.getKey(), str);
                }
            } catch (Exception unused) {
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapL = sjk.l(arrayList);
        a61 a61Var = f1jVar.b;
        String str2 = f1jVar.a;
        mapL.getClass();
        synchronized (a61Var) {
            try {
                SharedPreferences.Editor editorEdit = a61Var.a.getSharedPreferences(str2, 0).edit();
                editorEdit.clear();
                for (Map.Entry entry2 : mapL.entrySet()) {
                    editorEdit.putString((String) entry2.getKey(), (String) entry2.getValue());
                }
                editorEdit.commit();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        a61 a61Var = this.b;
        String str = this.a;
        synchronized (a61Var) {
            SharedPreferences sharedPreferences = a61Var.a.getSharedPreferences(str, 0);
            linkedHashMap = new LinkedHashMap();
            Map<String, ?> all = sharedPreferences.getAll();
            all.getClass();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    key.getClass();
                    linkedHashMap.put(key, value);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Pair pair = null;
            try {
                Object objInvoke = this.c.invoke(entry2.getValue());
                if (objInvoke != null) {
                    pair = new Pair(entry2.getKey(), objInvoke);
                }
            } catch (Exception unused) {
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapL = sjk.l(arrayList);
        this.f.clear();
        mapL.getClass();
        this.f.putAll(mapL);
        this.g = true;
        Function0 function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
