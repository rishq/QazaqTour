package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zoj extends unh implements d4e {
    public final /* synthetic */ byte h;
    public final /* synthetic */ npj i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zoj(npj npjVar, int i, byte b) {
        super(6);
        this.h = b;
        this.i = npjVar;
        this.j = i;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0140  */
    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i;
        int i2;
        byte b = this.h;
        int i3 = this.j;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj;
                Function0 function1 = (Function0) obj2;
                Function0 function2 = (Function0) obj3;
                Function0 function3 = (Function0) obj4;
                rk5 rk5Var = (rk5) obj5;
                int iIntValue = ((Number) obj6).intValue();
                function0.getClass();
                function1.getClass();
                function2.getClass();
                function3.getClass();
                if ((iIntValue & 14) == 0) {
                    i = iIntValue | (((wce) rk5Var).h(function0) ? 4 : 2);
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & SyslogConstants.LOG_ALERT) == 0) {
                    i |= ((wce) rk5Var).h(function1) ? 32 : 16;
                }
                if ((iIntValue & 896) == 0) {
                    i |= ((wce) rk5Var).h(function2) ? 256 : 128;
                }
                if ((iIntValue & 7168) == 0) {
                    i |= ((wce) rk5Var).h(function3) ? 2048 : 1024;
                }
                if ((i & 46811) == 9362) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        this.i.f(function0, function1, function2, function3, rk5Var, ((i3 >> 6) & 57344) | (i & 8190));
                    }
                } else {
                    this.i.f(function0, function1, function2, function3, rk5Var, ((i3 >> 6) & 57344) | (i & 8190));
                }
                break;
            default:
                Function0 function4 = (Function0) obj;
                Function0 function5 = (Function0) obj2;
                Function0 function6 = (Function0) obj3;
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                rk5 rk5Var2 = (rk5) obj5;
                int iIntValue2 = ((Number) obj6).intValue();
                function4.getClass();
                function5.getClass();
                function6.getClass();
                if ((iIntValue2 & 14) == 0) {
                    i2 = iIntValue2 | (((wce) rk5Var2).h(function4) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & SyslogConstants.LOG_ALERT) == 0) {
                    i2 |= ((wce) rk5Var2).h(function5) ? 32 : 16;
                }
                if ((iIntValue2 & 896) == 0) {
                    i2 |= ((wce) rk5Var2).h(function6) ? 256 : 128;
                }
                if ((iIntValue2 & 7168) == 0) {
                    i2 |= ((wce) rk5Var2).i(zBooleanValue) ? 2048 : 1024;
                }
                if ((i2 & 46811) == 9362) {
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        this.i.e(((i3 >> 6) & 57344) | (i2 & 8190), rk5Var2, function4, function5, function6, zBooleanValue);
                    }
                } else {
                    this.i.e(((i3 >> 6) & 57344) | (i2 & 8190), rk5Var2, function4, function5, function6, zBooleanValue);
                }
                break;
        }
        return Unit.a;
    }
}
