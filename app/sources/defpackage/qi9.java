package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qi9 implements p61 {
    public final Map b;

    public qi9(hqs hqsVar) {
        boolean zIsEmpty = hqsVar.isEmpty();
        Map mapUnmodifiableMap = hqs.h;
        if (!zIsEmpty) {
            int i = hqsVar.g;
            LinkedHashMap linkedHashMap = new LinkedHashMap(i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Integer.MAX_VALUE);
            linkedHashMap.putAll(mapUnmodifiableMap);
            for (Map.Entry entry : hqsVar.entrySet()) {
                linkedHashMap.put(((Class) entry.getKey()).getName(), entry.getValue());
            }
            mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        }
        this.b = mapUnmodifiableMap;
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        String name = obj.getClass().getName();
        Map map = this.b;
        eor eorVar = (eor) map.get(name);
        if (eorVar != null) {
            o61 o61Var = (o61) eorVar.get();
            try {
                o61Var.a(obj).t(obj);
                return;
            } catch (ClassCastException e) {
                final String strJ = fbu.j(o61Var.getClass().getCanonicalName(), " does not implement AndroidInjector.Factory<", obj.getClass().getCanonicalName(), ">");
                throw new RuntimeException(strJ, e) { // from class: dagger.android.DispatchingAndroidInjector$InvalidInjectorBindingException
                };
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (map.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        throw new IllegalArgumentException(arrayList.isEmpty() ? d6e.B("No injector factory bound for Class<", obj.getClass().getCanonicalName(), ">") : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", obj.getClass().getCanonicalName(), arrayList));
    }
}
