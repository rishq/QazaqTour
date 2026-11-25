package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d4v implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e7v c;
    public final /* synthetic */ v4j d;
    public final /* synthetic */ int e;

    public /* synthetic */ d4v(e7v e7vVar, v4j v4jVar, int i, byte b) {
        this.b = b;
        this.c = e7vVar;
        this.d = v4jVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-876617617, wceVar, new d4v(this.c, this.d, this.e, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    nel.a(this.c, this.d, this.e, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
