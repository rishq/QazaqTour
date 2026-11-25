package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qzh implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w5x c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qzh(w5x w5xVar, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = w5xVar;
        this.d = obj;
        this.e = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        w5x w5xVar = this.c;
        switch (b) {
            case 0:
                return new qzo((a4e) ((uhl) w5xVar).getValue(), (Function1) ((uhl) obj2).getValue(), ((Number) ((Function0) obj).invoke()).intValue());
            default:
                e1i e1iVar = (e1i) obj2;
                m0i m0iVar = (m0i) ((k49) w5xVar).getValue();
                return new n0i(e1iVar, m0iVar, (exh) obj, new b((IntRange) ((ozh) e1iVar.e.f).getValue(), m0iVar));
        }
    }
}
