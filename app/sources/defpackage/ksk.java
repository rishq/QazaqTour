package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ksk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ ksk(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        d0w d0wVar = d0w.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(msk.a);
                break;
            case 1:
                function1.invoke(stk.a);
                break;
            case 2:
                function1.invoke(ttk.a);
                break;
            case 3:
                function1.invoke(qtk.a);
                break;
            case 4:
                function1.invoke(j0w.a);
                break;
            case 5:
                function1.invoke(e0w.a);
                break;
            case 6:
                function1.invoke(d0wVar);
                break;
            case 7:
                function1.invoke(d0wVar);
                break;
            case 8:
                function1.invoke(szv.a);
                break;
            case 9:
                function1.invoke(new pzv(new uxk(oyk.Carousel)));
                function1.invoke(zzv.a);
                break;
            case 10:
                function1.invoke(wzv.a);
                break;
            case 11:
                function1.invoke(Boolean.FALSE);
                break;
            case 12:
                function1.invoke(Boolean.TRUE);
                break;
            case 13:
                function1.invoke(h1m.Resume);
                break;
            case 14:
                function1.invoke(h1m.Finish);
                break;
            case 15:
                function1.invoke(h1m.Report);
                break;
            case 16:
                function1.invoke(h1m.Pause);
                break;
            case 17:
                function1.invoke(h1m.Pause);
                break;
            case 18:
                function1.invoke(h1m.Start);
                break;
            case 19:
                function1.invoke(xa9.b);
                break;
            case 20:
                function1.invoke(wa9.b);
                break;
            case 21:
                function1.invoke(va9.b);
                break;
            case 22:
                function1.invoke(ua9.b);
                break;
            case 23:
                function1.invoke(m07.b);
                break;
            case 24:
                function1.invoke(Boolean.TRUE);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(hnm.b);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(u3m.b);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(yyt.b);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(new t3m(et9.ClimbList, (List) null, 6));
                break;
            default:
                function1.invoke(ud0.ScrimTap);
                break;
        }
        return Unit.a;
    }
}
