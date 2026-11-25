package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x00 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x00(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        Boolean bool = (Boolean) obj;
        switch (this.h) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                x00 x00Var = new x00(b, (Continuation) obj3, (byte) 0);
                x00Var.i = zBooleanValue;
                x00Var.j = zBooleanValue2;
                return x00Var.invokeSuspend(Unit.a);
            case 1:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                x00 x00Var2 = new x00(b, (Continuation) obj3, (byte) 1);
                x00Var2.i = zBooleanValue3;
                x00Var2.j = zBooleanValue4;
                return x00Var2.invokeSuspend(Unit.a);
            case 2:
                boolean zBooleanValue5 = bool.booleanValue();
                boolean zBooleanValue6 = ((Boolean) obj2).booleanValue();
                x00 x00Var3 = new x00(b, (Continuation) obj3, (byte) 2);
                x00Var3.i = zBooleanValue5;
                x00Var3.j = zBooleanValue6;
                return x00Var3.invokeSuspend(Unit.a);
            case 3:
                boolean zBooleanValue7 = bool.booleanValue();
                boolean zBooleanValue8 = ((Boolean) obj2).booleanValue();
                x00 x00Var4 = new x00(b, (Continuation) obj3, b);
                x00Var4.i = zBooleanValue7;
                x00Var4.j = zBooleanValue8;
                return x00Var4.invokeSuspend(Unit.a);
            case 4:
                boolean zBooleanValue9 = bool.booleanValue();
                boolean zBooleanValue10 = ((Boolean) obj2).booleanValue();
                x00 x00Var5 = new x00(b, (Continuation) obj3, (byte) 4);
                x00Var5.i = zBooleanValue9;
                x00Var5.j = zBooleanValue10;
                return x00Var5.invokeSuspend(Unit.a);
            case 5:
                boolean zBooleanValue11 = bool.booleanValue();
                boolean zBooleanValue12 = ((Boolean) obj2).booleanValue();
                x00 x00Var6 = new x00(b, (Continuation) obj3, (byte) 5);
                x00Var6.i = zBooleanValue11;
                x00Var6.j = zBooleanValue12;
                return x00Var6.invokeSuspend(Unit.a);
            case 6:
                boolean zBooleanValue13 = bool.booleanValue();
                boolean zBooleanValue14 = ((Boolean) obj2).booleanValue();
                x00 x00Var7 = new x00(b, (Continuation) obj3, (byte) 6);
                x00Var7.i = zBooleanValue13;
                x00Var7.j = zBooleanValue14;
                return x00Var7.invokeSuspend(Unit.a);
            case 7:
                boolean zBooleanValue15 = bool.booleanValue();
                boolean zBooleanValue16 = ((Boolean) obj2).booleanValue();
                x00 x00Var8 = new x00(b, (Continuation) obj3, (byte) 7);
                x00Var8.i = zBooleanValue15;
                x00Var8.j = zBooleanValue16;
                return x00Var8.invokeSuspend(Unit.a);
            case 8:
                boolean zBooleanValue17 = bool.booleanValue();
                boolean zBooleanValue18 = ((Boolean) obj2).booleanValue();
                x00 x00Var9 = new x00(b, (Continuation) obj3, (byte) 8);
                x00Var9.i = zBooleanValue17;
                x00Var9.j = zBooleanValue18;
                return x00Var9.invokeSuspend(Unit.a);
            case 9:
                boolean zBooleanValue19 = bool.booleanValue();
                boolean zBooleanValue20 = ((Boolean) obj2).booleanValue();
                x00 x00Var10 = new x00(b, (Continuation) obj3, (byte) 9);
                x00Var10.i = zBooleanValue19;
                x00Var10.j = zBooleanValue20;
                return x00Var10.invokeSuspend(Unit.a);
            case 10:
                boolean zBooleanValue21 = bool.booleanValue();
                boolean zBooleanValue22 = ((Boolean) obj2).booleanValue();
                x00 x00Var11 = new x00(b, (Continuation) obj3, (byte) 10);
                x00Var11.i = zBooleanValue21;
                x00Var11.j = zBooleanValue22;
                return x00Var11.invokeSuspend(Unit.a);
            case 11:
                boolean zBooleanValue23 = bool.booleanValue();
                boolean zBooleanValue24 = ((Boolean) obj2).booleanValue();
                x00 x00Var12 = new x00(b, (Continuation) obj3, (byte) 11);
                x00Var12.i = zBooleanValue23;
                x00Var12.j = zBooleanValue24;
                return x00Var12.invokeSuspend(Unit.a);
            case 12:
                boolean zBooleanValue25 = bool.booleanValue();
                boolean zBooleanValue26 = ((Boolean) obj2).booleanValue();
                x00 x00Var13 = new x00(b, (Continuation) obj3, (byte) 12);
                x00Var13.i = zBooleanValue25;
                x00Var13.j = zBooleanValue26;
                return x00Var13.invokeSuspend(Unit.a);
            case 13:
                boolean zBooleanValue27 = bool.booleanValue();
                boolean zBooleanValue28 = ((Boolean) obj2).booleanValue();
                x00 x00Var14 = new x00(b, (Continuation) obj3, HttpConstants.CR);
                x00Var14.i = zBooleanValue27;
                x00Var14.j = zBooleanValue28;
                return x00Var14.invokeSuspend(Unit.a);
            case 14:
                boolean zBooleanValue29 = bool.booleanValue();
                boolean zBooleanValue30 = ((Boolean) obj2).booleanValue();
                x00 x00Var15 = new x00(b, (Continuation) obj3, (byte) 14);
                x00Var15.i = zBooleanValue29;
                x00Var15.j = zBooleanValue30;
                return x00Var15.invokeSuspend(Unit.a);
            case 15:
                boolean zBooleanValue31 = bool.booleanValue();
                boolean zBooleanValue32 = ((Boolean) obj2).booleanValue();
                x00 x00Var16 = new x00(b, (Continuation) obj3, (byte) 15);
                x00Var16.i = zBooleanValue31;
                x00Var16.j = zBooleanValue32;
                return x00Var16.invokeSuspend(Unit.a);
            case 16:
                boolean zBooleanValue33 = bool.booleanValue();
                boolean zBooleanValue34 = ((Boolean) obj2).booleanValue();
                x00 x00Var17 = new x00(b, (Continuation) obj3, (byte) 16);
                x00Var17.i = zBooleanValue33;
                x00Var17.j = zBooleanValue34;
                return x00Var17.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue35 = bool.booleanValue();
                boolean zBooleanValue36 = ((Boolean) obj2).booleanValue();
                x00 x00Var18 = new x00(b, (Continuation) obj3, (byte) 17);
                x00Var18.i = zBooleanValue35;
                x00Var18.j = zBooleanValue36;
                return x00Var18.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = true;
        switch (this.h) {
            case 0:
                boolean z2 = this.i;
                boolean z3 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(Boolean.valueOf(z2), Boolean.valueOf(z3));
            case 1:
                boolean z4 = this.i;
                boolean z5 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z4 && z5);
            case 2:
                boolean z6 = this.i;
                boolean z7 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z6 && z7);
            case 3:
                boolean z8 = this.i;
                boolean z9 = this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!z8 && z9);
            case 4:
                boolean z10 = this.i;
                boolean z11 = this.j;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean boolValueOf = Boolean.valueOf(z10);
                if (z11) {
                    return boolValueOf;
                }
                return null;
            case 5:
                boolean z12 = this.i;
                boolean z13 = this.j;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean boolValueOf2 = Boolean.valueOf(z12);
                if (z13) {
                    return boolValueOf2;
                }
                return null;
            case 6:
                boolean z14 = this.i;
                boolean z15 = this.j;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z14 && z15) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                boolean z16 = this.i;
                boolean z17 = this.j;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!z16 && z17);
            case 8:
                boolean z18 = this.i;
                boolean z19 = this.j;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf((z18 || z19) ? false : true);
            case 9:
                boolean z20 = this.i;
                boolean z21 = this.j;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z21 && !z20);
            case 10:
                boolean z22 = this.i;
                boolean z23 = this.j;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new Pair(Boolean.valueOf(z22), Boolean.valueOf(z23));
            case 11:
                boolean z24 = this.i;
                boolean z25 = this.j;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z24 && !z25) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                boolean z26 = this.i;
                boolean z27 = this.j;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z26 && z27);
            case 13:
                boolean z28 = this.i;
                boolean z29 = this.j;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z28 ? false : z29);
            case 14:
                boolean z30 = this.i;
                boolean z31 = this.j;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z30 && z31);
            case 15:
                boolean z32 = this.i;
                boolean z33 = this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!z32 && !z33) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                boolean z34 = this.i;
                boolean z35 = this.j;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!z34 && z35);
            default:
                boolean z36 = this.i;
                boolean z37 = this.j;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z36 && z37);
        }
    }
}
