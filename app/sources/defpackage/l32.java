package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l32 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ b40.c d;
    public final /* synthetic */ b40.a e;

    public /* synthetic */ l32(long j, b40.c cVar, b40.a aVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = cVar;
        this.e = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new p32(this.c, this.d, this.e);
            default:
                return new s8p(this.c, this.d, this.e);
        }
    }
}
