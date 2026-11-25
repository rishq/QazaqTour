package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jzc implements Function0 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ hqw d;

    public /* synthetic */ jzc(hqw hqwVar, w5x w5xVar) {
        this.d = hqwVar;
        this.c = w5xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hqw hqwVar = this.d;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                if (hqwVar.g() != ((Number) w5xVar.getValue()).intValue()) {
                    hqwVar.h(((Number) w5xVar.getValue()).intValue());
                }
                return Unit.a;
            default:
                return Boolean.valueOf(((Number) w5xVar.getValue()).intValue() < hqwVar.g());
        }
    }

    public /* synthetic */ jzc(w5x w5xVar, hqw hqwVar) {
        this.c = w5xVar;
        this.d = hqwVar;
    }
}
