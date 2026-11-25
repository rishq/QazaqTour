package defpackage;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v2y implements xvh, Serializable {
    public Function0 b;
    public volatile Object c;
    public final Object d;

    public v2y(Function0 function0, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        obj = (i & 2) != 0 ? null : obj;
        function0.getClass();
        this.b = function0;
        this.c = q610.a;
        this.d = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new hlg(getValue());
    }

    @Override // defpackage.xvh
    public final boolean a() {
        return this.c != q610.a;
    }

    @Override // defpackage.xvh
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.c;
        q610 q610Var = q610.a;
        if (obj != q610Var) {
            return obj;
        }
        synchronized (this.d) {
            objInvoke = this.c;
            if (objInvoke == q610Var) {
                Function0 function0 = this.b;
                function0.getClass();
                objInvoke = function0.invoke();
                this.c = objInvoke;
                this.b = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
