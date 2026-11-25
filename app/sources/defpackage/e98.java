package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e98 {
    public final m9i b;
    public final String c;
    public final cr4 d;
    public final xxg e;
    public final xs5 f;
    public final ufy g;
    public final g8a h;

    public e98(qtg qtgVar, m9i m9iVar, String str) {
        qtgVar.getClass();
        this.b = m9iVar;
        this.c = str;
        this.d = qtgVar.d;
        this.e = qtgVar.c;
        this.f = qtgVar.a;
        this.g = qtgVar.b;
        this.h = qtgVar.m;
    }

    public final Object e(Function0 function0, Function0 function1, Function1 function2) {
        function0.getClass();
        try {
            if (!((Boolean) function0.invoke()).booleanValue()) {
                function1.invoke();
                return null;
            }
            if (this.b.f()) {
                return function2.invoke(this.g);
            }
            this.h.c(this.c, vq1.DROP);
            return null;
        } catch (Throwable th) {
            ((zxg) this.e).c(qwg.d, th);
            return null;
        }
    }

    public void f() {
    }
}
