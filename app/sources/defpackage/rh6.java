package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rh6 extends unh implements Function0 {
    public final /* synthetic */ zy h;
    public final /* synthetic */ zis i;
    public final /* synthetic */ long j;
    public final /* synthetic */ huh k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh6(zy zyVar, zis zisVar, long j, huh huhVar) {
        super(0);
        this.h = zyVar;
        this.i = zisVar;
        this.j = j;
        this.k = huhVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new mug(this.h.a(cb60.G(this.i.d()), cb60.G(this.j), this.k));
    }
}
