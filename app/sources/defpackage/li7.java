package defpackage;

import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class li7 implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ li7(k49 k49Var, float f, pur purVar) {
        this.d = k49Var;
        this.c = f;
        this.e = purVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fA;
        byte b = this.b;
        Object obj = this.e;
        float f = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                uad uadVar = (uad) obj2;
                uadVar.J4(s7d.a);
                uadVar.D6((l8i) obj, "CustomRouteEditorScreen");
                float f2 = f + wi7.a;
                float f3 = y29.E;
                uadVar.J4(new d8d(new FlexMapPadding$Dp(12, f3, f2, 0.0f), new FlexMapPadding$Dp(6, f3, 0.0f, 120.0f + y29.A)));
                return Unit.a;
            default:
                pur purVar = (pur) obj;
                Float f4 = (Float) ((k49) obj2).getValue();
                if (f4 != null) {
                    fA = purVar.a() + f4.floatValue();
                } else {
                    fA = -f;
                }
                return Float.valueOf(fA);
        }
    }

    public /* synthetic */ li7(uad uadVar, l8i l8iVar, float f) {
        this.d = uadVar;
        this.e = l8iVar;
        this.c = f;
    }
}
