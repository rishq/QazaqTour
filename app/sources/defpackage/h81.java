package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h81 extends unh implements Function1 {
    public final /* synthetic */ bwq h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ fwq j;
    public final /* synthetic */ String k;
    public final /* synthetic */ huh l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h81(bwq bwqVar, Function0 function0, fwq fwqVar, String str, huh huhVar) {
        super(1);
        this.h = bwqVar;
        this.i = function0;
        this.j = fwqVar;
        this.k = str;
        this.l = huhVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        bwq bwqVar = this.h;
        bwqVar.q.addView(bwqVar, bwqVar.r);
        bwqVar.n(this.i, this.j, this.k, this.l);
        return new ik(bwqVar, (byte) 3);
    }
}
