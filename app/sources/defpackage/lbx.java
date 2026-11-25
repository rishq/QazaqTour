package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lbx implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qbx c;

    public /* synthetic */ lbx(qbx qbxVar, byte b) {
        this.b = b;
        this.c = qbxVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        qbx qbxVar = this.c;
        switch (b) {
            case 0:
                qbxVar.b(0);
                return Unit.a;
            case 1:
                return Integer.valueOf(qbxVar.a.p());
            default:
                return Integer.valueOf(qbxVar.a.p());
        }
    }
}
