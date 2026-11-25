package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yv9 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zhl c;

    public /* synthetic */ yv9(zhl zhlVar, byte b) {
        this.b = b;
        this.c = zhlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        zhl zhlVar = this.c;
        switch (b) {
            case 0:
                return Boolean.valueOf(zhlVar.p0() && ((Boolean) ((nqw) zhlVar.e).getValue()).booleanValue());
            default:
                zhlVar.q0(Boolean.FALSE);
                return Unit.a;
        }
    }
}
