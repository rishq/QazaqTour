package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uy20 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ wy20 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ ZonedDateTime l;
    public final /* synthetic */ vok m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uy20(wy20 wy20Var, long j, ZonedDateTime zonedDateTime, vok vokVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = wy20Var;
        this.k = j;
        this.l = zonedDateTime;
        this.m = vokVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new uy20(this.j, this.k, this.l, this.m, continuation, (byte) 0);
            default:
                return new uy20(this.j, this.k, this.l, this.m, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((uy20) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        byte b = this.h;
        vok vokVar = this.m;
        ZonedDateTime zonedDateTime = this.l;
        wy20 wy20Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                upv upvVar = wy20Var.a;
                String str3 = zonedDateTime != null ? zonedDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
                int i = sy20.a[vokVar.ordinal()];
                if (i == 1) {
                    str = IntegerTokenConverter.CONVERTER_KEY;
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    str = "m";
                }
                this.i = true;
                Object objB = upvVar.b(this.k, str3, str, this);
                return objB == vo6Var ? vo6Var : objB;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                upv upvVar2 = wy20Var.a;
                String str4 = zonedDateTime != null ? zonedDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
                int i2 = sy20.a[vokVar.ordinal()];
                if (i2 == 1) {
                    str2 = IntegerTokenConverter.CONVERTER_KEY;
                } else {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    str2 = "m";
                }
                this.i = true;
                Object objA = upvVar2.a(this.k, str4, str2, this);
                return objA == vo6Var2 ? vo6Var2 : objA;
        }
    }
}
