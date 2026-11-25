package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dc4 implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dc4(cnj cnjVar, String str, String str2, float f, Function0 function0) {
        this.e = cnjVar;
        this.f = str;
        this.g = str2;
        this.d = f;
        this.c = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                cnj cnjVar = (cnj) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(s6wVar) : ((wce) rk5Var).j(s6wVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    sm30.c(cnjVar, str, str2, this.d, this.c, null, wceVar, 0);
                    boolean z = (iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && wceVar.j(s6wVar));
                    Object objO0 = wceVar.o0();
                    if (z || objO0 == pk5Var) {
                        objO0 = new fc4(s6wVar, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    yg8.b(0, 1, wceVar, (Function0) objO0, false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                tfg tfgVar = (tfg) obj6;
                e1i e1iVar = (e1i) obj5;
                Function0 function0 = (Function0) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Function0 function1 = this.c;
                    boolean zH = wceVar2.h(function1);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new hua(function1, (byte) 22);
                        wceVar2.R0(objO1);
                    }
                    yg8.b(0, 1, wceVar2, (Function0) objO1, false);
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(-1163335217, wceVar2, new qqi((Object) tfgVar, this.d, (Object) e1iVar, (Object) function0, (b4e) function1, (byte) 0)), wceVar2, 3120, 4);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dc4(Function0 function0, tfg tfgVar, float f, e1i e1iVar, Function0 function1) {
        this.c = function0;
        this.e = tfgVar;
        this.d = f;
        this.f = e1iVar;
        this.g = function1;
    }
}
