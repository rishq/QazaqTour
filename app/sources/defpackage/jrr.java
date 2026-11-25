package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jrr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ jrr(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uqs uqsVar = uqs.a;
        p2w p2wVar = p2w.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(frr.a);
                return Unit.a;
            case 1:
                function1.invoke(err.a);
                return Unit.a;
            case 2:
                function1.invoke(sqs.a);
                return Unit.a;
            case 3:
                function1.invoke(wqs.a);
                return Unit.a;
            case 4:
                function1.invoke(vqs.a);
                return Unit.a;
            case 5:
                function1.invoke(uqsVar);
                return Unit.a;
            case 6:
                function1.invoke(uqsVar);
                return Unit.a;
            case 7:
                function1.invoke(iss.a);
                return Unit.a;
            case 8:
                function1.invoke(o4t.b);
                return Unit.a;
            case 9:
                function1.invoke(p4t.b);
                return Unit.a;
            case 10:
                function1.invoke(q4t.b);
                return Unit.a;
            case 11:
                function1.invoke(Boolean.FALSE);
                return Unit.a;
            case 12:
                function1.invoke(ilt.a);
                return Unit.a;
            case 13:
                function1.invoke(new pot(tot.OFFLINE_ERROR));
                return Unit.a;
            case 14:
                function1.invoke(new pot(tot.GENERAL_ERROR));
                return Unit.a;
            case 15:
                function1.invoke(new pot(tot.EMPTY_RESULTS));
                return Unit.a;
            case 16:
                function1.invoke(Boolean.TRUE);
                return Unit.a;
            case 17:
                function1.invoke(Boolean.FALSE);
                return Unit.a;
            case 18:
                function1.invoke(Boolean.TRUE);
                return Unit.a;
            case 19:
                function1.invoke(c0w.a);
                return Unit.a;
            case 20:
                function1.invoke(new pzv(new uxk(oyk.EmptyState)));
                function1.invoke(zzv.a);
                return Unit.a;
            case 21:
                function1.invoke(o2w.a);
                return Unit.a;
            case 22:
                function1.invoke(j2w.a);
                return Unit.a;
            case 23:
                function1.invoke(p2wVar);
                return Unit.a;
            case 24:
                function1.invoke(n2w.a);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(p2wVar);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(p2wVar);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(p2wVar);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(Boolean.FALSE);
                return Boolean.TRUE;
            default:
                Boolean bool = Boolean.TRUE;
                function1.invoke(bool);
                return bool;
        }
    }
}
