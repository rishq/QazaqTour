package defpackage;

import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbk extends lwx implements Function2 {
    public long h;
    public byte i;
    public final /* synthetic */ MapShareFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbk(MapShareFragment mapShareFragment, Continuation continuation) {
        super(2, continuation);
        this.j = mapShareFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new bbk(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bbk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (defpackage.ln1.K0(r1, r3, r8) == r0) goto L21;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r8.i
            r2 = 2
            r3 = 1
            com.alltrails.alltrails.ui.sharing.MapShareFragment r4 = r8.j
            r5 = 0
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L13
            defpackage.hzg.W(r9)
            goto L57
        L13:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L19:
            long r6 = r8.h
            defpackage.hzg.W(r9)
            goto L41
        L1f:
            defpackage.hzg.W(r9)
            b40 r9 = r4.B
            if (r9 != 0) goto L29
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L29:
            long r6 = r9.getLocalId()
            k8r r9 = r4.f
            if (r9 == 0) goto L5a
            com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType$Map r1 = new com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType$Map
            r1.<init>(r6)
            r8.h = r6
            r8.i = r3
            java.lang.Object r9 = r9.f(r1, r8)
            if (r9 != r0) goto L41
            goto L56
        L41:
            s7r r9 = (defpackage.s7r) r9
            pi9 r1 = defpackage.pi9.a
            zhf r1 = defpackage.boj.a
            abk r3 = new abk
            r3.<init>(r9, r4, r5)
            r8.h = r6
            r8.i = r2
            java.lang.Object r8 = defpackage.ln1.K0(r1, r3, r8)
            if (r8 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L5a:
            java.lang.String r8 = "privacyPreferenceWorker"
            kotlin.jvm.internal.Intrinsics.l(r8)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bbk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
