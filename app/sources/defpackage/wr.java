package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wr implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wr(lf7 lf7Var, int i, uhl uhlVar, uhl uhlVar2, uhl uhlVar3) {
        this.b = (byte) 2;
        this.d = lf7Var;
        this.c = i;
        this.e = uhlVar;
        this.f = uhlVar2;
        this.g = uhlVar3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x009f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fIntValue;
        byte b = this.b;
        int i = this.c;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                t6w t6wVar = (t6w) obj5;
                jdq jdqVar = (jdq) obj4;
                ks ksVar = (ks) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                t6wVar.b.h(jdqVar.c);
                ((nqw) t6wVar.c).setValue(new fp9(((ook) obj3).p0(jdqVar.c)));
                vcq vcqVar = (vcq) ((nqw) t6wVar.a).getValue();
                if (Intrinsics.f(vcqVar, ucq.a)) {
                    fIntValue = 0.0f;
                } else {
                    if (!(vcqVar instanceof tcq)) {
                        k530.a();
                        return null;
                    }
                    Integer num = (Integer) ksVar.h().get(((tcq) vcqVar).a);
                    fIntValue = ((num != null ? num.intValue() : 0.0f) + jdqVar.c) - ksVar.l();
                    if (fIntValue < 0.0f) {
                        fIntValue = 0.0f;
                    }
                }
                idqVar.h(jdqVar, 0, gmk.b((i - jdqVar.c) + fIntValue), 0.0f);
                return Unit.a;
            case 1:
                String str = (String) obj5;
                zjo zjoVar = (zjo) obj;
                zjoVar.getClass();
                return zjo.a(zjoVar, new mvp(((pvp) obj3).c.b, str), new rvp(qvp.Hide, str, ((rgo) obj4).a), (tfg) obj2, this.c, false, SyslogConstants.LOG_ALERT);
            default:
                lf7 lf7Var = (lf7) obj5;
                uhl uhlVar = (uhl) obj4;
                uhl uhlVar2 = (uhl) obj3;
                uhl uhlVar3 = (uhl) obj2;
                vie vieVar = (vie) obj;
                vieVar.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar2.setValue(Boolean.TRUE);
                    uhlVar.setValue(Boolean.FALSE);
                }
                uhlVar3.setValue(vieVar);
                lf7Var.D2(i, vieVar);
                return Unit.a;
        }
    }

    public /* synthetic */ wr(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.c = i;
    }
}
