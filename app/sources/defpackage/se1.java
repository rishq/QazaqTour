package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class se1 {
    public final o210 a;
    public final Object b;
    public final long c;
    public final Function0 d;
    public final uhl e;
    public af1 f;
    public long g;
    public long h;
    public final uhl i;

    public se1(Object obj, o210 o210Var, af1 af1Var, long j, Object obj2, long j2, Function0 function0) {
        this.a = o210Var;
        this.b = obj2;
        this.c = j2;
        this.d = function0;
        vlf vlfVar = vlf.t;
        this.e = b.d(obj, vlfVar);
        this.f = o41.n(af1Var);
        this.g = j;
        this.h = Long.MIN_VALUE;
        this.i = b.d(Boolean.TRUE, vlfVar);
    }

    public final void a() {
        ((nqw) this.i).setValue(Boolean.FALSE);
        this.d.invoke();
    }

    public final Object b() {
        return this.a.b.invoke(this.f);
    }
}
