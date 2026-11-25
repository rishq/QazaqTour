package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bwn implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ ojl c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ bwn(ojl ojlVar, o7l o7lVar, Function0 function0, int i) {
        this.c = ojlVar;
        this.d = o7lVar;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.e;
        o7l o7lVar = this.d;
        ojl ojlVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                    if (ojlVar instanceof mjl) {
                        wceVar.F0(-1468371893);
                        wceVar.w(false);
                        function0.invoke();
                    } else if (ojlVar instanceof ljl) {
                        wceVar.F0(1725177698);
                        boolean zJ = wceVar.j(context);
                        Object objO0 = wceVar.o0();
                        if (zJ || objO0 == qk5.a) {
                            objO0 = new zs4(context, (byte) 8);
                            wceVar.R0(objO0);
                        }
                        j61.b(0, wceVar, o7lVar, (Function0) objO0);
                        wceVar.w(false);
                    } else {
                        if (!Intrinsics.f(ojlVar, gjl.a) && !Intrinsics.f(ojlVar, hjl.a) && !Intrinsics.f(ojlVar, njl.a)) {
                            throw yjx.p(wceVar, -1468373107, false);
                        }
                        wceVar.F0(1725443740);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                num.getClass();
                j61.C(ojlVar, o7lVar, function0, rk5Var, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ bwn(ojl ojlVar, Function0 function0, o7l o7lVar) {
        this.c = ojlVar;
        this.e = function0;
        this.d = o7lVar;
    }
}
