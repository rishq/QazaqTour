package defpackage;

import android.content.Context;
import androidx.fragment.app.q;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qx5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx5(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                qx5 qx5Var = new qx5(continuation, obj2, (byte) 0);
                qx5Var.i = obj;
                return qx5Var;
            case 1:
                qx5 qx5Var2 = new qx5(obj2, continuation, (byte) 1);
                qx5Var2.i = obj;
                return qx5Var2;
            case 2:
                qx5 qx5Var3 = new qx5(continuation, obj2, (byte) 2);
                qx5Var3.i = obj;
                return qx5Var3;
            case 3:
                qx5 qx5Var4 = new qx5(continuation, obj2, (byte) 3);
                qx5Var4.i = obj;
                return qx5Var4;
            case 4:
                qx5 qx5Var5 = new qx5(continuation, obj2, (byte) 4);
                qx5Var5.i = obj;
                return qx5Var5;
            case 5:
                qx5 qx5Var6 = new qx5(continuation, obj2, (byte) 5);
                qx5Var6.i = obj;
                return qx5Var6;
            case 6:
                qx5 qx5Var7 = new qx5(obj2, continuation, (byte) 6);
                qx5Var7.i = obj;
                return qx5Var7;
            case 7:
                qx5 qx5Var8 = new qx5(continuation, obj2, (byte) 7);
                qx5Var8.i = obj;
                return qx5Var8;
            case 8:
                qx5 qx5Var9 = new qx5(obj2, continuation, (byte) 8);
                qx5Var9.i = obj;
                return qx5Var9;
            case 9:
                qx5 qx5Var10 = new qx5(continuation, obj2, (byte) 9);
                qx5Var10.i = obj;
                return qx5Var10;
            case 10:
                return new qx5((re6) this.i, (goi) obj2, continuation, (byte) 10);
            case 11:
                return new qx5((re6) this.i, (ksw) obj2, continuation, (byte) 11);
            case 12:
                return new qx5((lm6) this.i, (String) obj2, continuation, (byte) 12);
            case 13:
                return new qx5((vm6) this.i, (String) obj2, continuation, HttpConstants.CR);
            case 14:
                return new qx5((Context) this.i, (Function1) obj2, continuation, (byte) 14);
            case 15:
                qx5 qx5Var11 = new qx5(obj2, continuation, (byte) 15);
                qx5Var11.i = obj;
                return qx5Var11;
            case 16:
                qx5 qx5Var12 = new qx5(obj2, continuation, (byte) 16);
                qx5Var12.i = obj;
                return qx5Var12;
            case 17:
                return new qx5((va7) this.i, (String) obj2, continuation, (byte) 17);
            case 18:
                qx5 qx5Var13 = new qx5(obj2, continuation, (byte) 18);
                qx5Var13.i = obj;
                return qx5Var13;
            case 19:
                qx5 qx5Var14 = new qx5(obj2, continuation, (byte) 19);
                qx5Var14.i = obj;
                return qx5Var14;
            case 20:
                qx5 qx5Var15 = new qx5(obj2, continuation, (byte) 20);
                qx5Var15.i = obj;
                return qx5Var15;
            case 21:
                return new qx5((yq7) this.i, (z67) obj2, continuation, (byte) 21);
            case 22:
                return new qx5((List) this.i, (yq7) obj2, continuation, (byte) 22);
            case 23:
                return new qx5((yq7) this.i, (bg7) obj2, continuation, (byte) 23);
            case 24:
                qx5 qx5Var16 = new qx5(obj2, continuation, (byte) 24);
                qx5Var16.i = obj;
                return qx5Var16;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                qx5 qx5Var17 = new qx5(obj2, continuation, (byte) 25);
                qx5Var17.i = obj;
                return qx5Var17;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                qx5 qx5Var18 = new qx5(obj2, continuation, (byte) 26);
                qx5Var18.i = obj;
                return qx5Var18;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                qx5 qx5Var19 = new qx5(obj2, continuation, (byte) 27);
                qx5Var19.i = obj;
                return qx5Var19;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                qx5 qx5Var20 = new qx5(obj2, continuation, (byte) 28);
                qx5Var20.i = obj;
                return qx5Var20;
            default:
                return new qx5((q) this.i, (String) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((qx5) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((qx5) create((d26) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((qx5) create((Boolean) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((qx5) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((qx5) create((yr6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((qx5) create((f7w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((qx5) create((lqq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((qx5) create((vh7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((qx5) create((x2u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((qx5) create((o2u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((qx5) create((p1u) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((qx5) create((s5x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((qx5) create((ghl) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qx5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:234:0x0625, code lost:
    
        if ((r0 instanceof defpackage.wy5) != false) goto L235;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 1694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx5(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qx5(Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
