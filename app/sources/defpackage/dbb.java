package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dbb implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uab c;
    public final /* synthetic */ kab d;

    public /* synthetic */ dbb(uab uabVar, kab kabVar, byte b) {
        this.b = b;
        this.c = uabVar;
        this.d = kabVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        kab kabVar = this.d;
        uab uabVar = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                uabVar.x3(((fab) kabVar).a, str);
                break;
            case 1:
                pr4 pr4Var = (pr4) obj;
                pr4Var.getClass();
                uabVar.m1(((gab) kabVar).a, pr4Var);
                break;
            case 2:
                pr4 pr4Var2 = (pr4) obj;
                pr4Var2.getClass();
                uabVar.D0(((gab) kabVar).a, pr4Var2);
                break;
            case 3:
                uabVar.W0(((iab) kabVar).a, ((Float) obj).floatValue());
                break;
            case 4:
                uabVar.E2(((iab) kabVar).a, ((Float) obj).floatValue());
                break;
            case 5:
                uabVar.h0(((jab) kabVar).a, ((Boolean) obj).booleanValue());
                break;
            case 6:
                String str2 = (String) obj;
                str2.getClass();
                uabVar.x3(((fab) kabVar).a, str2);
                break;
            case 7:
                pr4 pr4Var3 = (pr4) obj;
                pr4Var3.getClass();
                uabVar.m1(((gab) kabVar).a, pr4Var3);
                break;
            case 8:
                pr4 pr4Var4 = (pr4) obj;
                pr4Var4.getClass();
                uabVar.D0(((gab) kabVar).a, pr4Var4);
                break;
            case 9:
                uabVar.W0(((iab) kabVar).a, ((Float) obj).floatValue());
                break;
            case 10:
                uabVar.E2(((iab) kabVar).a, ((Float) obj).floatValue());
                break;
            default:
                uabVar.h0(((jab) kabVar).a, ((Boolean) obj).booleanValue());
                break;
        }
        return Unit.a;
    }
}
