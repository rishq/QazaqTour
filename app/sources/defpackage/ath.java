package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ath implements Function0 {
    public final /* synthetic */ ith b;
    public final /* synthetic */ r2k c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function1 f;

    public ath(ith ithVar, r2k r2kVar, boolean z, Function0 function0, Function1 function1) {
        this.b = ithVar;
        this.c = r2kVar;
        this.d = z;
        this.e = function0;
        this.f = function1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ith ithVar = this.b;
        ithVar.getClass();
        boolean z = ithVar instanceof fth;
        r2k r2kVar = this.c;
        if (z) {
            this.f.invoke(new bba(r2kVar));
        } else {
            h7c h7cVar = r2kVar instanceof h7c ? (h7c) r2kVar : null;
            if ((h7cVar != null ? h7cVar.getParentOption() : null) == null && this.d) {
                this.e.invoke();
            } else {
                this.f.invoke(new bba(r2kVar));
            }
        }
        return Unit.a;
    }
}
