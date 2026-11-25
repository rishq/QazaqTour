package defpackage;

import com.qazaqtour.qazaqtour.StartActivity;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class djq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djq(uhl uhlVar, boolean z, hb1 hb1Var, hb1 hb1Var2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 29;
        this.k = uhlVar;
        this.i = z;
        this.l = hb1Var;
        this.m = hb1Var2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 0);
            case 1:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 1);
            case 2:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 2);
            case 3:
                djq djqVar = new djq(this.k, this.l, obj2, continuation, (byte) 3);
                djqVar.j = obj;
                return djqVar;
            case 4:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 4);
            case 5:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 5);
            case 6:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 6);
            case 7:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 7);
            case 8:
                djq djqVar2 = new djq((ced) this.k, continuation, (ote) this.l, (fvs) obj2);
                djqVar2.j = obj;
                return djqVar2;
            case 9:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 9);
            case 10:
                djq djqVar3 = new djq(this.k, this.l, obj2, continuation, (byte) 10);
                djqVar3.j = obj;
                return djqVar3;
            case 11:
                djq djqVar4 = new djq(this.k, this.l, obj2, continuation, (byte) 11);
                djqVar4.j = obj;
                return djqVar4;
            case 12:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 12);
            case 13:
                return new djq((un8) this.j, (k7i) this.k, (e1s) this.l, continuation, (SavedActivity) obj2, HttpConstants.CR);
            case 14:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 14);
            case 15:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 15);
            case 16:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 16);
            case 17:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 17);
            case 18:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 18);
            case 19:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 19);
            case 20:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 20);
            case 21:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 21);
            case 22:
                return new djq((StartActivity) obj2, continuation);
            case 23:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 23);
            case 24:
                return new djq(this.j, this.k, this.l, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                djq djqVar5 = new djq((els) this.l, (xdy) obj2, continuation);
                djqVar5.k = obj;
                return djqVar5;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new djq((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, obj2, (byte) 28);
            default:
                djq djqVar6 = new djq((uhl) this.k, this.i, (hb1) this.l, (hb1) obj2, continuation);
                djqVar6.j = obj;
                return djqVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((djq) create((eez) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((djq) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((djq) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((djq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0421  */
    /* JADX WARN: Code duplicated, block: B:190:0x0449  */
    /* JADX WARN: Code duplicated, block: B:191:0x044c  */
    /* JADX WARN: Code duplicated, block: B:47:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v108, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v109, types: [eaz] */
    /* JADX WARN: Type inference failed for: r1v111, types: [eaz] */
    /* JADX WARN: Type inference failed for: r1v151 */
    /* JADX WARN: Type inference failed for: r1v152 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v69, types: [ofy] */
    /* JADX WARN: Type inference failed for: r2v71, types: [ofy] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0140 -> B:51:0x0141). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 2262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djq(ced cedVar, Continuation continuation, ote oteVar, fvs fvsVar) {
        super(2, continuation);
        this.h = (byte) 8;
        this.k = cedVar;
        this.l = oteVar;
        this.m = fvsVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ djq(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djq(els elsVar, xdy xdyVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 25;
        this.l = elsVar;
        this.m = xdyVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djq(StartActivity startActivity, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 22;
        this.m = startActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ djq(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ djq(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
