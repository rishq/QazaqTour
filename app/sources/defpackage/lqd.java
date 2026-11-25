package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lqd {
    public static final yp1 c = new yp1(jo6.b, (byte) 1);
    public final rt60 a;
    public final mj6 b;

    public lqd(rt60 rt60Var) {
        h hVar = h.b;
        this.a = rt60Var;
        CoroutineContext coroutineContextPlus = c.plus(oi9.a).plus(hVar);
        hVar.getClass();
        this.b = al6.J(coroutineContextPlus.plus(new yrx(null)));
    }
}
