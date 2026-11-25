package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tb2 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tb2(long j, ub2 ub2Var, String str) {
        this.b = (byte) 0;
        this.d = ub2Var;
        this.e = str;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        long jLongValue = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((ub2) obj2).c.put((String) obj, Long.valueOf(jLongValue));
                return Unit.a;
            case 1:
                uhl uhlVar = (uhl) obj2;
                List list = (List) uhlVar.getValue();
                Long lQ0 = StringsKt.q0((String) ((uhl) obj).getValue());
                if (lQ0 != null) {
                    jLongValue = lQ0.longValue();
                }
                uhlVar.setValue(CollectionsKt.t0(list, new wf8("", 500, jLongValue, true, false)));
                return Unit.a;
            case 2:
                n9q n9qVar = ((h9q) obj2).a;
                return new m9q(n9qVar.a, n9qVar.b, n9qVar.c, this.c, (mb20) obj);
            default:
                jx10 jx10Var = (jx10) obj2;
                sdi sdiVar = (sdi) obj;
                jx10Var.C6();
                if (jx10Var.A.isConnected()) {
                    cdo cdoVar = jx10Var.f;
                    long j = this.c;
                    cdo.c(cdoVar, j, sdiVar);
                    jx10Var.k.a(new xz5(sdiVar.getRel(), oe0.ThirdPartyProfile, null, null, j, jx10Var.D6().u, 12));
                }
                return Unit.a;
        }
    }

    public /* synthetic */ tb2(long j, uhl uhlVar, uhl uhlVar2) {
        this.b = (byte) 1;
        this.c = j;
        this.d = uhlVar;
        this.e = uhlVar2;
    }

    public /* synthetic */ tb2(Object obj, long j, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
    }
}
