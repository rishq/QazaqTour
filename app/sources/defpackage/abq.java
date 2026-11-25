package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class abq implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rbx c;

    public /* synthetic */ abq(rbx rbxVar, byte b) {
        this.b = b;
        this.c = rbxVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        rbx rbxVar = this.c;
        switch (b) {
            case 0:
                qbx qbxVar = rbxVar.c;
                Object obj = rbxVar.b;
                qbxVar.getClass();
                obj.getClass();
                qbxVar.c.add(obj);
                return Unit.a;
            case 1:
                qbx qbxVar2 = rbxVar.c;
                return Float.valueOf(qbxVar2.a.p() == rbxVar.a ? qbxVar2.a() : 0.0f);
            default:
                qbx qbxVar3 = rbxVar.c;
                Object obj2 = rbxVar.b;
                qbxVar3.getClass();
                obj2.getClass();
                qbxVar3.c.add(obj2);
                return Unit.a;
        }
    }
}
