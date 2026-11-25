package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gv1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boq c;

    public /* synthetic */ gv1(boq boqVar, byte b) {
        this.b = b;
        this.c = boqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        boq boqVar = this.c;
        switch (b) {
            case 0:
                boqVar.I6(true);
                break;
            case 1:
                boqVar.I6(false);
                break;
            case 2:
                boqVar.I6(true);
                break;
            default:
                boqVar.I6(false);
                break;
        }
        return Unit.a;
    }
}
