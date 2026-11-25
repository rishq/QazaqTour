package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yoj extends unh implements c4e {
    public final /* synthetic */ npj h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoj(npj npjVar, int i) {
        super(5);
        this.h = npjVar;
        this.i = i;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        List list = (List) obj;
        Function0 function0 = (Function0) obj2;
        Function1 function1 = (Function1) obj3;
        int iIntValue = ((Number) obj5).intValue();
        list.getClass();
        function0.getClass();
        function1.getClass();
        int i = (iIntValue & 896) | (iIntValue & SyslogConstants.LOG_ALERT) | 8 | ((this.i >> 9) & 7168);
        this.h.d(i, (rk5) obj4, list, function0, function1);
        return Unit.a;
    }
}
