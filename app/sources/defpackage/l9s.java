package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9s extends lwx implements Function2 {
    public ggz h;
    public byte i;
    public final /* synthetic */ oit j;
    public final /* synthetic */ RecordingDetailActivity k;
    public final /* synthetic */ b40 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9s(oit oitVar, RecordingDetailActivity recordingDetailActivity, b40 b40Var, Continuation continuation) {
        super(2, continuation);
        this.j = oitVar;
        this.k = recordingDetailActivity;
        this.l = b40Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new l9s(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l9s) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b1, code lost:
    
        if (r15 == r2) goto L70;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l9s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
