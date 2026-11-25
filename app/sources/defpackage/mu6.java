package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mu6 {
    public final ya30 a;
    public final mq50 b;
    public final kx50 c;
    public final oil d;

    public mu6(ya30 ya30Var, mq50 mq50Var, kx50 kx50Var) {
        ya30Var.getClass();
        this.a = ya30Var;
        this.b = mq50Var;
        this.c = kx50Var;
        this.d = uq50.f();
    }

    public final xmk a(ku6 ku6Var, String str, String str2) {
        ku6Var.getClass();
        str.getClass();
        mq50 mq50Var = this.b;
        qty qtyVar = (qty) ((ya30) mq50Var.e);
        qtyVar.getClass();
        byte b = 1;
        return new xmk(new zd5(new xe5(new rew(new gty(qtyVar, b), b), null, -1L, b), new au6(new lr((Object) mq50Var, (Object) str, (Object) ku6Var, (byte) 26), (byte) 6), (byte) 2).l(Unit.a), new au6(new ai((Object) this, (Object) ku6Var, (Object) str, (Object) str2, (byte) 10), (byte) 3), b);
    }

    public final tmk b(ku6 ku6Var, String str, String str2) {
        ku6Var.getClass();
        str.getClass();
        str2.getClass();
        return zti.N(h.b, new lu6(this, ku6Var, str, str2, (Continuation) null));
    }
}
