package defpackage;

import com.alltrails.shared.flexmap.android.models.FlexMapPadding$Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yx6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uad c;

    public /* synthetic */ yx6(uad uadVar, byte b) {
        this.b = b;
        this.c = uadVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        o7d o7dVar = o7d.a;
        q7d q7dVar = q7d.a;
        s7d s7dVar = s7d.a;
        uad uadVar = this.c;
        switch (b) {
            case 0:
                uadVar.J4(s7dVar);
                float f = y29.E;
                uadVar.J4(new d8d(new FlexMapPadding$Dp(12, f, f, 0.0f), new FlexMapPadding$Dp(6, f, 0.0f, f)));
                break;
            case 1:
                uadVar.J4(q7dVar);
                break;
            case 2:
                uadVar.J4(new p7d(kl0.UserLists));
                break;
            case 3:
                uadVar.J4(o7dVar);
                break;
            case 4:
                uadVar.J4(new p7d(kl0.UserLists));
                break;
            case 5:
                uadVar.J4(o7dVar);
                break;
            case 6:
                uadVar.J4(new z7d(kl0.UserLists));
                break;
            case 7:
                uadVar.J4(t7d.a);
                break;
            case 8:
                uadVar.J4(q7dVar);
                break;
            default:
                uadVar.J4(s7dVar);
                break;
        }
        return Unit.a;
    }
}
