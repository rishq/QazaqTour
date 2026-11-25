package defpackage;

import com.mapbox.bindgen.Value;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fjw implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ fjw(byte b, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        this.b = b;
        this.c = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.i = obj6;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                fqw fqwVar = (fqw) obj7;
                fqw fqwVar2 = (fqw) obj6;
                uhl uhlVar = (uhl) obj5;
                bls blsVar = (bls) obj4;
                bls blsVar2 = (bls) obj3;
                pr4 pr4Var = (pr4) obj2;
                (z ? fqwVar : fqwVar2).h(((Number) ((hb1) obj).e()).floatValue());
                Function1 function1 = (Function1) uhlVar.getValue();
                float fG = fqwVar.g();
                float fG2 = fqwVar2.g();
                float f = blsVar.b;
                float f2 = blsVar2.b;
                float fFloatValue = ((Number) pr4Var.f()).floatValue();
                float fFloatValue2 = ((Number) pr4Var.l()).floatValue();
                function1.invoke(new or4(rjw.k(f, f2, fG, fFloatValue, fFloatValue2), rjw.k(f, f2, fG2, fFloatValue, fFloatValue2)));
                break;
            default:
                String str = (String) obj7;
                mf00 mf00Var = (mf00) obj6;
                uex uexVar = (uex) obj5;
                uex uexVar2 = (uex) obj4;
                uex uexVar3 = (uex) obj3;
                uex uexVar4 = (uex) obj2;
                cyx cyxVar = (cyx) obj;
                cyxVar.getClass();
                if (z) {
                    b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
                    y4c y4cVar = new y4c("to-string");
                    y4cVar.a(b5cVarArr[0]);
                    b5c[] b5cVarArr2 = {y4cVar.c(), new b5c(rr4.l(ServerSentEventKt.SPACE, str))};
                    y4c y4cVar2 = new y4c("concat");
                    for (int i = 0; i < 2; i++) {
                        y4cVar2.a(b5cVarArr2[i]);
                    }
                    ((nqw) cyxVar.z).setValue(new sud((Value) y4cVar2.c()));
                }
                ((nqw) cyxVar.e).setValue(new peg(yg8.b0(new h900(uexVar, uexVar2, uexVar3, uexVar4, (byte) 2)), null));
                if (mf00Var != null) {
                    tfg tfgVar = mf00Var.b;
                    tfg tfgVar2 = mf00Var.d;
                    List listJ = iz4.j(Double.valueOf(((Number) tfgVar2.b.get(0)).doubleValue() + ((Number) tfgVar.b.get(0)).doubleValue()), Double.valueOf(((Number) tfgVar2.b.get(1)).doubleValue() + ((Number) tfgVar.b.get(1)).doubleValue()));
                    y4c y4cVar3 = new y4c("case");
                    y4cVar3.d(new j900((byte) 2));
                    y4cVar3.i(listJ);
                    y4cVar3.d(new j900((byte) 3));
                    y4cVar3.i(listJ);
                    y4cVar3.d(new j900((byte) 4));
                    y4cVar3.i(listJ);
                    y4cVar3.i(tfgVar);
                    Unit unit = Unit.a;
                    ((nqw) cyxVar.I).setValue(new ml9(y4cVar3.c()));
                    ((nqw) cyxVar.g).setValue(new ml9(yg8.N(mf00Var.c)));
                }
                break;
        }
        return Unit.a;
    }
}
