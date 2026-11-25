package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hh5 implements c4e {
    public final /* synthetic */ byte b;

    public /* synthetic */ hh5(byte b) {
        this.b = b;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        switch (this.b) {
            case 0:
                o7l o7lVar = (o7l) obj2;
                Function2 function2 = (Function2) obj3;
                rk5 rk5Var = (rk5) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                o7lVar.getClass();
                function2.getClass();
                mok mokVarC = rj3.c(jy9.c, false);
                wce wceVar = (wce) rk5Var;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(rk5Var, o7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wce wceVar2 = (wce) rk5Var;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(rk5Var, mokVarC, ik5.g);
                h7z.f(rk5Var, q2qVarP, ik5.f);
                h7z.b(rk5Var, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(rk5Var, ik5.k);
                h7z.f(rk5Var, o7lVarF, ik5.d);
                function2.invoke(rk5Var, Integer.valueOf((iIntValue >> 6) & 14));
                wceVar2.w(true);
                break;
            case 1:
                qjy qjyVar = (qjy) obj;
                ejy ejyVar = (ejy) obj2;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var2 = (rk5) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | ((iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(qjyVar) : ((wce) rk5Var2).j(qjyVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= (iIntValue2 & 64) == 0 ? ((wce) rk5Var2).h(ejyVar) : ((wce) rk5Var2).j(ejyVar) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i |= ((wce) rk5Var2).j(function0) ? 256 : 128;
                }
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(i & 1, (i & 1171) != 1170)) {
                    lr8.c(qjyVar, ejyVar, function0, wceVar3, i & 1022);
                } else {
                    wceVar3.w0();
                }
                break;
            case 2:
                qjy qjyVar2 = (qjy) obj;
                ejy ejyVar2 = (ejy) obj2;
                Function0 function1 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj4;
                int iIntValue3 = ((Integer) obj5).intValue();
                if ((iIntValue3 & 6) == 0) {
                    i2 = iIntValue3 | ((iIntValue3 & 8) == 0 ? ((wce) rk5Var3).h(qjyVar2) : ((wce) rk5Var3).j(qjyVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i2 |= (iIntValue3 & 64) == 0 ? ((wce) rk5Var3).h(ejyVar2) : ((wce) rk5Var3).j(ejyVar2) ? 32 : 16;
                }
                if ((iIntValue3 & 384) == 0) {
                    i2 |= ((wce) rk5Var3).j(function1) ? 256 : 128;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(i2 & 1, (i2 & 1171) != 1170)) {
                    lr8.c(qjyVar2, ejyVar2, function1, wceVar4, i2 & 1022);
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                tny tnyVar = (tny) obj5;
                String string = ((CharSequence) obj4).subSequence(tny.f(tnyVar.a), tny.e(tnyVar.a)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE).putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return Unit.a;
    }
}
