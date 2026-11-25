package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uuk extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uuk(Object obj, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uuk uukVar = new uuk((wuk) obj4, (Continuation) obj3, (byte) 0);
                uukVar.k = (String) obj;
                uukVar.j = zBooleanValue;
                return uukVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uuk uukVar2 = new uuk((her) obj4, (Continuation) obj3, (byte) 1);
                uukVar2.k = (f3r) obj;
                uukVar2.j = zBooleanValue2;
                return uukVar2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if ((r0 instanceof defpackage.c3r) != false) goto L22;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uuk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
