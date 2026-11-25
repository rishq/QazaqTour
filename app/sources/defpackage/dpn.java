package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dpn extends lwx implements a4e {
    public byte h;
    public /* synthetic */ iun i;
    public /* synthetic */ boolean j;
    public /* synthetic */ boolean k;
    public final /* synthetic */ tuc l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpn(tuc tucVar, Continuation continuation) {
        super(4, continuation);
        this.l = tucVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        dpn dpnVar = new dpn(this.l, (Continuation) obj4);
        dpnVar.i = (iun) obj;
        dpnVar.j = zBooleanValue;
        dpnVar.k = zBooleanValue2;
        return dpnVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        if (r9 == r3) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (r9 == r3) goto L28;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            iun r0 = r8.i
            boolean r1 = r8.j
            boolean r2 = r8.k
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r4 = r8.h
            r5 = 2
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L21
            if (r4 == r7) goto L1d
            if (r4 != r5) goto L17
            defpackage.hzg.W(r9)
            goto L79
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r6
        L1d:
            defpackage.hzg.W(r9)
            goto L54
        L21:
            defpackage.hzg.W(r9)
            if (r0 == 0) goto L38
            java.lang.Integer r9 = r0.b
            int r9 = r9.intValue()
            if (r9 != 0) goto L38
            java.lang.Integer r9 = r0.a
            int r9 = r9.intValue()
            if (r9 != 0) goto L38
            r9 = r7
            goto L39
        L38:
            r9 = 0
        L39:
            if (r1 == 0) goto L82
            tuc r9 = r8.l
            if (r2 != 0) goto L64
            java.lang.Object r9 = r9.c
            kpe r9 = (defpackage.kpe) r9
            ife r0 = defpackage.ife.b
            r8.i = r6
            r8.j = r1
            r8.k = r2
            r8.h = r7
            java.lang.Enum r9 = r9.a(r0, r8)
            if (r9 != r3) goto L54
            goto L78
        L54:
            i1r r9 = (defpackage.i1r) r9
            bpy r8 = new bpy
            r0 = 2131954432(0x7f130b00, float:1.9545363E38)
            r8.<init>(r0)
            apn r0 = new apn
            r0.<init>(r9, r8, r5)
            return r0
        L64:
            java.lang.Object r9 = r9.c
            kpe r9 = (defpackage.kpe) r9
            ife r0 = defpackage.ife.b
            r8.i = r6
            r8.j = r1
            r8.k = r2
            r8.h = r5
            java.lang.Enum r9 = r9.a(r0, r8)
            if (r9 != r3) goto L79
        L78:
            return r3
        L79:
            i1r r9 = (defpackage.i1r) r9
            apn r8 = new apn
            r0 = 6
            r8.<init>(r9, r6, r0)
            return r8
        L82:
            if (r0 == 0) goto L91
            if (r9 == 0) goto L87
            goto L91
        L87:
            bpn r8 = new bpn
            java.lang.Integer r9 = r0.a
            java.lang.Integer r0 = r0.b
            r8.<init>(r9, r0)
            return r8
        L91:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpn.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
