package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mae implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m1i c;

    public /* synthetic */ mae(m1i m1iVar, byte b) {
        this.b = b;
        this.c = m1iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        m1i m1iVar = this.c;
        switch (b) {
            case 0:
                m1iVar.f();
                break;
            default:
                m1iVar.f();
                break;
        }
        return Unit.a;
    }
}
