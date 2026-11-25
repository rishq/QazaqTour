package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qk6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hqw c;

    public /* synthetic */ qk6(hqw hqwVar, byte b) {
        this.b = b;
        this.c = hqwVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hqw hqwVar = this.c;
        switch (b) {
            case 0:
                hqwVar.h(0);
                return Unit.a;
            case 1:
                hqwVar.h(1);
                return Unit.a;
            case 2:
                return Integer.valueOf(hqwVar.g());
            case 3:
                return Integer.valueOf(hqwVar.g());
            default:
                return Integer.valueOf(hqwVar.g());
        }
    }
}
