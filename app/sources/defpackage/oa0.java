package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oa0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa0(ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new oa0(this.j, obj2, continuation, (byte) 0);
            case 1:
                return new oa0(this.j, obj2, continuation, (byte) 1);
            case 2:
                return new oa0(this.j, obj2, continuation, (byte) 2);
            case 3:
                return new oa0(this.j, obj2, continuation, (byte) 3);
            case 4:
                return new oa0(this.j, obj2, continuation, (byte) 4);
            case 5:
                oa0 oa0Var = new oa0((opv) obj2, continuation, (byte) 5);
                oa0Var.j = obj;
                return oa0Var;
            case 6:
                return new oa0(this.j, obj2, continuation, (byte) 6);
            case 7:
                return new oa0(this.j, obj2, continuation, (byte) 7);
            case 8:
                return new oa0(this.j, obj2, continuation, (byte) 8);
            case 9:
                return new oa0((ycd) this.j, continuation, obj2, (byte) 9);
            case 10:
                oa0 oa0Var2 = new oa0((gh4) obj2, continuation, (byte) 10);
                oa0Var2.j = obj;
                return oa0Var2;
            case 11:
                return new oa0(this.j, obj2, continuation, (byte) 11);
            case 12:
                oa0 oa0Var3 = new oa0((n76) obj2, continuation, (byte) 12);
                oa0Var3.j = obj;
                return oa0Var3;
            case 13:
                oa0 oa0Var4 = new oa0((List) obj2, continuation, HttpConstants.CR);
                oa0Var4.j = obj;
                return oa0Var4;
            case 14:
                return new oa0(this.j, obj2, continuation, (byte) 14);
            case 15:
                return new oa0(this.j, obj2, continuation, (byte) 15);
            case 16:
                oa0 oa0Var5 = new oa0((byf) obj2, continuation, (byte) 16);
                oa0Var5.j = obj;
                return oa0Var5;
            case 17:
                oa0 oa0Var6 = new oa0(continuation, (HomepageFragment) obj2);
                oa0Var6.j = obj;
                return oa0Var6;
            case 18:
                return new oa0((ycd) this.j, continuation, obj2, (byte) 18);
            case 19:
                return new oa0((i2h) obj2, continuation, (byte) 19);
            case 20:
                oa0 oa0Var7 = new oa0((yti) obj2, continuation, (byte) 20);
                oa0Var7.j = obj;
                return oa0Var7;
            case 21:
                return new oa0(this.j, obj2, continuation, (byte) 21);
            case 22:
                return new oa0(this.j, obj2, continuation, (byte) 22);
            case 23:
                return new oa0(this.j, obj2, continuation, (byte) 23);
            case 24:
                return new oa0(this.j, obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new oa0(this.j, obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new oa0(this.j, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                oa0 oa0Var8 = new oa0((njn) obj2, continuation, (byte) 27);
                oa0Var8.j = obj;
                return oa0Var8;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                oa0 oa0Var9 = new oa0((ra0) obj2, continuation, (byte) 28);
                oa0Var9.j = obj;
                return oa0Var9;
            default:
                return new oa0((dvv) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((oa0) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((oa0) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((oa0) create((nlg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((oa0) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((oa0) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((oa0) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((oa0) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((oa0) create((jri) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((oa0) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((oa0) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:363:0x0885, code lost:
    
        if (r0 == r1) goto L364;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa0(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa0(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa0(Continuation continuation, HomepageFragment homepageFragment) {
        super(2, continuation);
        this.h = (byte) 17;
        this.k = homepageFragment;
    }
}
