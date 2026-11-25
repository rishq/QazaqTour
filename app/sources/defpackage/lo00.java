package defpackage;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lo00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo00(boolean z, tfg tfgVar, aso asoVar, uad uadVar, huh huhVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.i = z;
        this.j = tfgVar;
        this.k = asoVar;
        this.l = uadVar;
        this.m = huhVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                lo00 lo00Var = new lo00((els) obj3, (no00) obj2, continuation);
                lo00Var.l = obj;
                return lo00Var;
            case 1:
                return new lo00(this.i, (tfg) this.j, (aso) obj3, (uad) this.l, (huh) obj2, continuation);
            case 2:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 2);
            case 3:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 3);
            case 4:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 4);
            case 5:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 5);
            case 6:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 6);
            case 7:
                return new lo00((un8) this.j, (k7i) obj3, (ycd) this.l, continuation, obj2, (byte) 7);
            case 8:
                return new lo00(this.j, obj3, this.l, obj2, continuation, (byte) 8);
            case 9:
                return new lo00((tg30) obj3, (bg30) this.l, (View) obj2, continuation);
            default:
                return new lo00(this.j, obj3, this.l, obj2, continuation, (byte) 10);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((lo00) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((lo00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02db  */
    /* JADX WARN: Code duplicated, block: B:120:0x02df  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:126:0x0319  */
    /* JADX WARN: Code duplicated, block: B:127:0x031b  */
    /* JADX WARN: Code duplicated, block: B:129:0x031f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x031b -> B:128:0x031c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo00.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo00(els elsVar, no00 no00Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = elsVar;
        this.m = no00Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo00(tg30 tg30Var, bg30 bg30Var, View view, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 9;
        this.k = tg30Var;
        this.l = bg30Var;
        this.m = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo00(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo00(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }
}
