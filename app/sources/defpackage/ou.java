package defpackage;

import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import com.mapbox.geojson.Point;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ou implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ ou(uhl uhlVar, Function1 function1, byte b) {
        this.b = b;
        this.d = uhlVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        uhl uhlVar = this.d;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                uhlVar.setValue(isg.d0(list));
                function1.invoke(list);
                break;
            case 1:
                lrq lrqVar = (lrq) obj;
                lrqVar.getClass();
                function1.invoke(tsi.Q((Point) lrqVar.c));
                uhlVar.setValue(Boolean.FALSE);
                break;
            case 2:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                if (!((Boolean) uhlVar.getValue()).booleanValue() || (v13Var instanceof hf2)) {
                    function1.invoke(v13Var);
                }
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 3:
                eny enyVar = (eny) obj;
                uhlVar.setValue(enyVar);
                function1.invoke(enyVar);
                break;
            case 4:
                s7e s7eVar = (s7e) obj;
                s7eVar.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    function1.invoke(s7eVar);
                }
                break;
            case 5:
                s7e s7eVar2 = (s7e) obj;
                s7eVar2.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    function1.invoke(s7eVar2);
                }
                break;
            case 6:
                Fragment fragment = (Fragment) obj;
                fragment.getClass();
                uhlVar.setValue(fragment);
                function1.invoke(fragment);
                break;
            case 7:
                function1.invoke(new f0w((Bitmap) obj, ((Number) uhlVar.getValue()).intValue()));
                break;
            case 8:
                mlt mltVar = (mlt) obj;
                mltVar.getClass();
                if (mltVar.equals(ilt.a)) {
                    uhlVar.setValue(Boolean.TRUE);
                } else {
                    function1.invoke(mltVar);
                }
                break;
            case 9:
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke((q0u) obj);
                break;
            case 10:
                pr4 pr4Var = (pr4) obj;
                pr4Var.getClass();
                uhlVar.setValue(pr4Var);
                function1.invoke(pr4Var);
                break;
            case 11:
                eny enyVar2 = (eny) obj;
                enyVar2.getClass();
                uhlVar.setValue(enyVar2);
                function1.invoke(enyVar2);
                break;
            case 12:
                vly vlyVar = (vly) obj;
                vlyVar.getClass();
                uhlVar.setValue(vlyVar);
                function1.invoke(vlyVar.a.c);
                break;
            case 13:
                gz10 gz10Var = (gz10) obj;
                gz10Var.getClass();
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(gz10Var);
                break;
            case 14:
                gz10 gz10Var2 = (gz10) obj;
                gz10Var2.getClass();
                uhlVar.setValue(Boolean.FALSE);
                function1.invoke(gz10Var2);
                break;
            default:
                b030 b030Var = (b030) obj;
                b030Var.getClass();
                if (b030Var instanceof uz20) {
                    uhlVar.setValue(Boolean.FALSE);
                }
                function1.invoke(b030Var);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ou(Function1 function1, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function1;
        this.d = uhlVar;
    }
}
