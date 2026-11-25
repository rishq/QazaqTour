package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ted extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public add i;
    public byte j;
    public /* synthetic */ add k;
    public /* synthetic */ Object l;
    public final /* synthetic */ b4e m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ted(b4e b4eVar, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.m = b4eVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        switch (this.h) {
            case 0:
                ted tedVar = new ted(this.m, (Continuation) obj3, (byte) 0);
                tedVar.k = addVar;
                tedVar.l = obj2;
                return tedVar.invokeSuspend(Unit.a);
            case 1:
                ted tedVar2 = new ted((Continuation) obj3, this.m, (byte) 1);
                tedVar2.k = addVar;
                tedVar2.l = (Object[]) obj2;
                return tedVar2.invokeSuspend(Unit.a);
            case 2:
                ted tedVar3 = new ted((Continuation) obj3, this.m, (byte) 2);
                tedVar3.k = addVar;
                tedVar3.l = (Object[]) obj2;
                return tedVar3.invokeSuspend(Unit.a);
            case 3:
                ted tedVar4 = new ted((Continuation) obj3, this.m, (byte) 3);
                tedVar4.k = addVar;
                tedVar4.l = (Object[]) obj2;
                return tedVar4.invokeSuspend(Unit.a);
            default:
                ted tedVar5 = new ted(this.m, (Continuation) obj3, (byte) 4);
                tedVar5.k = addVar;
                tedVar5.l = (Object[]) obj2;
                return tedVar5.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r0.emit(r1, r13) == r9) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a8, code lost:
    
        if (r9.emit(r0, r13) == r10) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        if (r9.emit(r0, r13) == r10) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0146, code lost:
    
        if (r0.emit(r1, r13) == r9) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018a, code lost:
    
        if (r0.emit(r1, r13) == r2) goto L76;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ted.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ted(Continuation continuation, b4e b4eVar, byte b) {
        super(3, continuation);
        this.h = b;
        this.m = b4eVar;
    }
}
