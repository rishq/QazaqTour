package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hv00 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ hv00(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        g8l g8lVar = g8l.a;
        a8l a8lVar = a8l.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(Boolean.TRUE);
                break;
            case 1:
                function1.invoke(Boolean.FALSE);
                break;
            case 2:
                function1.invoke(k910.a);
                break;
            case 3:
                function1.invoke(n910.a);
                break;
            case 4:
                function1.invoke(x910.INSTANCE);
                break;
            case 5:
                function1.invoke(u910.INSTANCE);
                break;
            case 6:
                function1.invoke(j910.a);
                break;
            case 7:
                function1.invoke(new l910(bss.INSTANCE));
                break;
            case 8:
                function1.invoke(v910.INSTANCE);
                break;
            case 9:
                function1.invoke(new l910(ass.INSTANCE));
                break;
            case 10:
                function1.invoke(new l910(css.INSTANCE));
                break;
            case 11:
                function1.invoke(m910.a);
                break;
            case 12:
                function1.invoke(s910.a);
                break;
            case 13:
                function1.invoke(new q910());
                break;
            case 14:
                function1.invoke(r910.a);
                break;
            case 15:
                function1.invoke(p910.a);
                break;
            case 16:
                function1.invoke(a8lVar);
                break;
            case 17:
                function1.invoke(l8l.a);
                break;
            case 18:
                function1.invoke(g8lVar);
                break;
            case 19:
                function1.invoke(a8lVar);
                break;
            case 20:
                function1.invoke(a8lVar);
                break;
            case 21:
                function1.invoke(g8lVar);
                break;
            case 22:
                function1.invoke(e8l.a);
                break;
            case 23:
                function1.invoke(b8l.a);
                break;
            case 24:
                function1.invoke(ro10.a);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(lo10.a);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(po10.a);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(qo10.a);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(kvm.INSTANCE);
                break;
            default:
                function1.invoke(hvm.INSTANCE);
                break;
        }
        return Unit.a;
    }
}
