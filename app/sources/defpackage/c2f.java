package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c2f extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2f(ch4 ch4Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 17;
        this.k = ch4Var;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                c2f c2fVar = new c2f(obj2, continuation, (byte) 0);
                c2fVar.j = obj;
                return c2fVar;
            case 1:
                c2f c2fVar2 = new c2f(obj2, continuation, (byte) 1);
                c2fVar2.j = obj;
                return c2fVar2;
            case 2:
                return new c2f(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new c2f(this.j, continuation, obj2, (byte) 3);
            case 4:
                return new c2f(this.j, continuation, obj2, (byte) 4);
            case 5:
                return new c2f(this.j, obj2, continuation, (byte) 5);
            case 6:
                return new c2f(this.j, continuation, obj2, (byte) 6);
            case 7:
                return new c2f(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new c2f(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new c2f(this.j, obj2, continuation, (byte) 9);
            case 10:
                return new c2f(obj2, continuation, (byte) 10);
            case 11:
                c2f c2fVar3 = new c2f(obj2, continuation, (byte) 11);
                c2fVar3.j = obj;
                return c2fVar3;
            case 12:
                return new c2f(obj2, continuation, (byte) 12);
            case 13:
                return new c2f((hsf) this.j, (ksf) obj2, continuation, HttpConstants.CR);
            case 14:
                return new c2f(obj2, continuation, (byte) 14);
            case 15:
                return new c2f(this.j, obj2, continuation, (byte) 15);
            case 16:
                return new c2f(this.j, obj2, continuation, (byte) 16);
            case 17:
                return new c2f((ch4) obj2, this.j, continuation);
            case 18:
                return new c2f(this.j, continuation, obj2, (byte) 18);
            case 19:
                c2f c2fVar4 = new c2f(obj2, continuation, (byte) 19);
                c2fVar4.j = obj;
                return c2fVar4;
            case 20:
                return new c2f(this.j, obj2, continuation, (byte) 20);
            case 21:
                return new c2f(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new c2f(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new c2f(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new c2f(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new c2f(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new c2f(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new c2f(this.j, obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                c2f c2fVar5 = new c2f(obj2, continuation, (byte) 28);
                c2fVar5.j = obj;
                return c2fVar5;
            default:
                return new c2f(this.j, obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((c2f) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((c2f) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((c2f) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((c2f) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((c2f) create((p0p) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((c2f) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:545:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:547:0x0bc1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:546:0x0bbf -> B:548:0x0bc3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r47) {
        /*
            Method dump skipped, instruction units count: 3084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c2f.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2f(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2f(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2f(Object obj, Continuation continuation, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }
}
