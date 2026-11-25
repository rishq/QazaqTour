package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class omw extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ tmw l;
    public final /* synthetic */ boolean m;
    public List n;
    public ArrayList o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omw(Continuation continuation, tmw tmwVar, boolean z) {
        super(3, continuation);
        this.l = tmwVar;
        this.m = z;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        omw omwVar = new omw((Continuation) obj3, this.l, this.m);
        omwVar.j = (add) obj;
        omwVar.k = obj2;
        return omwVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104 A[LOOP:0: B:39:0x00fe->B:41:0x0104, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x015e, code lost:
    
        if (defpackage.uq50.B(r1, r2, r18) == r3) goto L51;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.omw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
