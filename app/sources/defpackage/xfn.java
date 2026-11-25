package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xfn implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bgn c;

    public /* synthetic */ xfn(bgn bgnVar, byte b) {
        this.b = b;
        this.c = bgnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        bgn bgnVar = this.c;
        List list = (List) obj;
        switch (b) {
            case 0:
                list.getClass();
                return qgn.t(CollectionsKt.s0(list, bgnVar.b));
            default:
                list.getClass();
                bgnVar.e = list;
                return Unit.a;
        }
    }
}
