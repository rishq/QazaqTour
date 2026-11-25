package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sra {
    public final Function1 a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    public sra(Function1 function1) {
        this.a = function1;
    }

    public final void a(ceh cehVar, Function1 function1, Function1 function2, gh5 gh5Var) {
        LinkedHashMap linkedHashMap = this.b;
        if (linkedHashMap.containsKey(cehVar)) {
            i1f.g(46, "An `entry` with the same `clazz` has already been added: ", cehVar.A());
        } else {
            linkedHashMap.put(cehVar, new rra(cehVar, function1, function2, gh5Var));
        }
    }
}
