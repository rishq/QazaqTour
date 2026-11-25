package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class itz implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ itz(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        hqz hqzVar = hqz.a;
        jqz jqzVar = jqz.a;
        dqz dqzVar = dqz.a;
        kqz kqzVar = kqz.a;
        p2w p2wVar = p2w.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(new lpz(tjz.a));
                break;
            case 1:
                function1.invoke(ppz.a);
                break;
            case 2:
                function1.invoke(new rpz(yg9.Button));
                break;
            case 3:
                function1.invoke(aqz.a);
                break;
            case 4:
                function1.invoke(frz.a);
                break;
            case 5:
                function1.invoke(qvz.a);
                break;
            case 6:
                function1.invoke(vrz.a);
                break;
            case 7:
                function1.invoke(urz.a);
                break;
            case 8:
                function1.invoke(lqz.a);
                break;
            case 9:
                function1.invoke(dqzVar);
                break;
            case 10:
                function1.invoke(kqzVar);
                break;
            case 11:
                function1.invoke(hqzVar);
                break;
            case 12:
                function1.invoke(dqzVar);
                break;
            case 13:
                function1.invoke(kqzVar);
                break;
            case 14:
                function1.invoke(hqzVar);
                break;
            case 15:
                function1.invoke(jqzVar);
                break;
            case 16:
                function1.invoke(dqzVar);
                break;
            case 17:
                function1.invoke(trz.a);
                break;
            case 18:
                function1.invoke(kqzVar);
                break;
            case 19:
                function1.invoke(jqzVar);
                break;
            case 20:
                function1.invoke(dqzVar);
                break;
            case 21:
                function1.invoke(kqzVar);
                break;
            case 22:
                function1.invoke(dtz.a);
                break;
            case 23:
                function1.invoke(p2wVar);
                break;
            case 24:
                function1.invoke(p2wVar);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(p2wVar);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(n2w.a);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(p2wVar);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(Boolean.FALSE);
                break;
            default:
                function1.invoke(Boolean.TRUE);
                break;
        }
        return Unit.a;
    }
}
