package defpackage;

import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b01 {
    public final to6 a;
    public final io6 b;
    public final g4y c;
    public final oil d = uq50.f();
    public final LinkedHashMap e = new LinkedHashMap();

    public b01(to6 to6Var, io6 io6Var, g4y g4yVar) {
        this.a = to6Var;
        this.b = io6Var;
        this.c = g4yVar;
    }

    public final void a(String str, Function2 function2) {
        LinkedHashMap linkedHashMap = this.e;
        if (linkedHashMap.containsKey(str)) {
            return;
        }
        g4y g4yVar = this.c;
        linkedHashMap.putIfAbsent(str, new ouy(((duy) g4yVar).a(), g4yVar, function2));
        y.a("AnalyticsTimer", "Starting timer for event " + str);
    }

    public final void b(String str, boolean z) {
        str.getClass();
        ln1.f0(this.a, this.b, null, new xz0(this, (Continuation) null, this, str, z), 2);
    }

    public final void c(String str, Function2 function2) {
        str.getClass();
        ln1.f0(this.a, this.b, null, new a01(this, (Continuation) null, this, str, function2), 2);
    }
}
