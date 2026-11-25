package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zqq extends lwx implements a4e {
    public /* synthetic */ long h;
    public /* synthetic */ b40.a i;
    public /* synthetic */ long j;

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long j = ((v30) obj).a;
        long jM35unboximpl = ((b40.c) obj3).m35unboximpl();
        zqq zqqVar = new zqq(4, (Continuation) obj4);
        zqqVar.h = j;
        zqqVar.i = (b40.a) obj2;
        zqqVar.j = jM35unboximpl;
        return zqqVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        long j = this.h;
        b40.a aVar = this.i;
        long j2 = this.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return new pqq(j, aVar, j2);
    }
}
