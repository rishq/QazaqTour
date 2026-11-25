package defpackage;

import com.google.android.filament.Scene;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bkq implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ bkq(Scene scene, rsa rsaVar, g9i g9iVar, w34 w34Var, List list, b34 b34Var, jke jkeVar, Function1 function1, Function1 function2) {
        this.f = scene;
        this.g = rsaVar;
        this.h = g9iVar;
        this.i = w34Var;
        this.c = list;
        this.j = jkeVar;
        this.d = function1;
        this.e = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj6;
                Function0 function1 = (Function0) obj5;
                dol dolVar = (dol) obj2;
                Function0 function2 = (Function0) obj4;
                Function1 function3 = (Function1) obj3;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                List list = this.c;
                list.getClass();
                function0.getClass();
                Function1 function4 = this.d;
                function4.getClass();
                function1.getClass();
                uq50.t(vnlVar, "education_menu", null, new y89((byte) 19), new y89((byte) 20), null, null, new gh5(true, -1516875667, new fv1((Object) list, (Object) function0, function4, (b4e) function1, (byte) 6)), 230);
                jsn jsnVar = new jsn(0, dolVar, dol.class, "popBackStack", "popBackStack()Z", 8, (byte) 7);
                function2.getClass();
                Function1 function5 = this.e;
                function5.getClass();
                function3.getClass();
                lml lmlVar = new lml();
                lmlVar.d = yol.o;
                Unit unit = Unit.a;
                uq50.t(vnlVar, "education_menu/{topic}", a.c(new jkl("topic", lmlVar.a())), new y89((byte) 21), new y89((byte) 22), null, null, new gh5(true, -1577879646, new fv1((Object) jsnVar, (Object) function2, function5, (b4e) function3, (byte) 7)), 228);
                break;
            default:
                ivu ivuVar = (ivu) obj;
                ivuVar.getClass();
                ivuVar.setScene((Scene) obj6);
                ivuVar.setEnvironment((rsa) obj5);
                ivuVar.setMainLightNode((g9i) obj4);
                ivuVar.setCameraNode((w34) obj3);
                ivuVar.setChildNodes(this.c);
                ivuVar.setCameraManipulator(null);
                ivuVar.setViewNodeWindowManager(null);
                ivuVar.setOnGestureListener((jke) obj2);
                ivuVar.setOnTouchEvent(null);
                ivuVar.setOnFrame(this.d);
                Function1 function6 = this.e;
                if (function6 != null) {
                    function6.invoke(ivuVar);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bkq(List list, Function0 function0, Function1 function1, Function0 function2, dol dolVar, Function0 function3, Function1 function4, Function1 function5) {
        this.c = list;
        this.f = function0;
        this.d = function1;
        this.g = function2;
        this.j = dolVar;
        this.h = function3;
        this.e = function4;
        this.i = function5;
    }
}
