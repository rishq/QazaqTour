package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e800 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ozu c;

    public /* synthetic */ e800(ozu ozuVar, byte b) {
        this.b = b;
        this.c = ozuVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ozu ozuVar = this.c;
        switch (b) {
            case 0:
                return Integer.valueOf(((e1i) ozuVar).e.d());
            default:
                return Integer.valueOf(((h0p) ozuVar).p());
        }
    }
}
