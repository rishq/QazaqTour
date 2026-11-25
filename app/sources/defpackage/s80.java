package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s80 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ s80(Function0 function0, Function1 function1) {
        this.b = (byte) 0;
        this.d = function1;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listC;
        byte b = this.b;
        Function1 function1 = this.d;
        Function0 function0 = this.c;
        switch (b) {
            case 0:
                function1.invoke((ulq) obj);
                function0.invoke();
                break;
            case 1:
                List list = (List) obj;
                list.getClass();
                function0.invoke();
                function1.invoke(new lkt(list));
                break;
            case 2:
                List list2 = (List) obj;
                list2.getClass();
                function0.invoke();
                function1.invoke(new nkt(list2));
                break;
            case 3:
                jl4 jl4Var = (jl4) obj;
                function0.invoke();
                if (jl4Var == null || (listC = a.c(jl4Var)) == null) {
                    listC = y9a.b;
                }
                function1.invoke(new okt(listC));
                break;
            case 4:
                m7q m7qVar = (m7q) obj;
                m7qVar.getClass();
                function0.invoke();
                function1.invoke(m7qVar);
                break;
            default:
                u3z u3zVar = (u3z) obj;
                function0.invoke();
                if (u3zVar != null) {
                    function1.invoke(u3zVar);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ s80(Function0 function0, Function1 function1, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
    }
}
