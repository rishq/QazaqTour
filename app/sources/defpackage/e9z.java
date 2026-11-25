package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e9z extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object[] k;
    public final /* synthetic */ j9z l;
    public Object[] m;
    public i8e n;
    public q8z o;
    public s7z p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9z(Continuation continuation, j9z j9zVar) {
        super(3, continuation);
        this.l = j9zVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        e9z e9zVar = new e9z((Continuation) obj3, this.l);
        e9zVar.j = (add) obj;
        e9zVar.k = (Object[]) obj2;
        return e9zVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0113, code lost:
    
        if (r11.emit(r5, r21) == r3) goto L42;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e9z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
