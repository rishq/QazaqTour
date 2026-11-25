package defpackage;

import com.alltrails.alltrails.ui.parks.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class emp extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Long k;
    public final /* synthetic */ b l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ emp(byte b, b bVar, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = bVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        b bVar = this.l;
        add addVar = (add) obj;
        Long l = (Long) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                emp empVar = new emp((byte) 0, bVar, continuation);
                empVar.j = addVar;
                empVar.k = l;
                return empVar.invokeSuspend(Unit.a);
            case 1:
                emp empVar2 = new emp((byte) 1, bVar, continuation);
                empVar2.j = addVar;
                empVar2.k = l;
                return empVar2.invokeSuspend(Unit.a);
            default:
                emp empVar3 = new emp((byte) 2, bVar, continuation);
                empVar3.j = addVar;
                empVar3.k = l;
                return empVar3.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        if (defpackage.uq50.B(r1, r3, r19) == r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b8, code lost:
    
        if (defpackage.uq50.B(r1, r2, r19) == r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (defpackage.uq50.B(r1, r3, r19) == r8) goto L49;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emp.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
