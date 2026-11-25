package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i8r extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ PrivacyPreferenceType i;
    public final /* synthetic */ a j;
    public final /* synthetic */ k8r k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8r(PrivacyPreferenceType privacyPreferenceType, a aVar, k8r k8rVar, Continuation continuation) {
        super(2, continuation);
        this.i = privacyPreferenceType;
        this.j = aVar;
        this.k = k8rVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new i8r(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i8r) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x011d, code lost:
    
        if (r11 == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x012a, code lost:
    
        if (r2.n0(r5, r11) == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x012c, code lost:
    
        return r8;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i8r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
