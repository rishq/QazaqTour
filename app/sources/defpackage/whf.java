package defpackage;

import android.graphics.PointF;
import android.view.MenuItem;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class whf implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public whf(Function0 function0, Function1 function1, Function0 function2, y3e y3eVar, Function0 function3) {
        this.b = (byte) 2;
        this.d = function0;
        this.c = function1;
        this.e = function2;
        this.f = y3eVar;
        this.g = function3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        Map map;
        x71 x71Var;
        Map map2;
        Float f;
        Float f2;
        fai faiVarD;
        byte b = this.b;
        Object obj2 = this.d;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                n73 n73Var = (n73) obj;
                if (n73Var != null) {
                    if (n73Var instanceof rl2) {
                        ((Function1) obj6).invoke(Boolean.valueOf(((rl2) n73Var).a));
                    } else if (n73Var instanceof ql2) {
                        ql2 ql2Var = (ql2) n73Var;
                        ((Function2) obj4).invoke(ql2Var.a, Boolean.valueOf(ql2Var.b));
                    } else if (n73Var instanceof tl2) {
                        ((Function1) obj2).invoke(((tl2) n73Var).a);
                    } else if (n73Var instanceof sl2) {
                        sl2 sl2Var = (sl2) n73Var;
                        ((Function2) obj3).invoke(Boolean.valueOf(sl2Var.a), sl2Var.b);
                    } else if (n73Var instanceof pl2) {
                        ((Function1) obj5).invoke(((pl2) n73Var).a);
                    }
                }
                return Unit.a;
            case 1:
                Float f3 = (Float) obj;
                fbi fbiVar = (fbi) obj3;
                ArrayList arrayList = new ArrayList();
                int size = ((tfg) obj6).b.size();
                int i = 0;
                while (i < size) {
                    if (f3 != null && (map = (Map) CollectionsKt.W(i, (List) obj2)) != null && (x71Var = (x71) CollectionsKt.W(i, (List) obj5)) != null && (map2 = (Map) CollectionsKt.W(i, (List) obj4)) != null) {
                        Iterator it = map.keySet().iterator();
                        if (it.hasNext()) {
                            float fMin = ((PointF) it.next()).x;
                            while (it.hasNext()) {
                                fMin = Math.min(fMin, ((PointF) it.next()).x);
                            }
                            f = new Float(fMin);
                        } else {
                            f = null;
                        }
                        if (f != null) {
                            float fFloatValue = f.floatValue();
                            Iterator it2 = map.keySet().iterator();
                            if (it2.hasNext()) {
                                float fMax = ((PointF) it2.next()).x;
                                while (it2.hasNext()) {
                                    fMax = Math.max(fMax, ((PointF) it2.next()).x);
                                }
                                f2 = new Float(fMax);
                            } else {
                                f2 = null;
                            }
                            if (f2 != null) {
                                float fFloatValue2 = f2.floatValue();
                                float fFloatValue3 = f3.floatValue();
                                if (fFloatValue <= fFloatValue3 && fFloatValue3 <= fFloatValue2 && (faiVarD = e3o.D(map, f3.floatValue())) != null) {
                                    int i2 = faiVarD.b;
                                    x3f x3fVar = faiVarD.c;
                                    long j = faiVarD.a;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float length = x71Var.a.getLength();
                                    Float f4 = (Float) map2.get(Float.valueOf(fIntBitsToFloat));
                                    float fFloatValue4 = 0.0f;
                                    if (f4 != null) {
                                        if (length <= 0.0f) {
                                            f4 = null;
                                        }
                                        if (f4 != null) {
                                            fFloatValue4 = f4.floatValue() / length;
                                        }
                                    }
                                    arrayList.add(new q0v(fFloatValue4, i, i2, x3fVar, j, p0v.Touch));
                                }
                            }
                        }
                    }
                    i++;
                    obj2 = obj2;
                }
                if (arrayList.isEmpty() && !fbiVar.a) {
                    return Unit.a;
                }
                tfg tfgVarC0 = !arrayList.isEmpty() ? isg.c0(arrayList) : null;
                ((nqw) fbiVar.f).setValue(null);
                Object objEmit = fbiVar.e.emit(tfgVarC0, continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objEmit != vo6Var) {
                    objEmit = Unit.a;
                }
                return objEmit == vo6Var ? objEmit : Unit.a;
            case 2:
                gxn gxnVar = (gxn) obj;
                if (gxnVar != null) {
                    if (gxnVar instanceof cxn) {
                        ((Function1) obj6).invoke(CameraEntryPoint.Logbook);
                    } else if (gxnVar instanceof dxn) {
                        ((Function0) obj5).invoke();
                    } else if (gxnVar instanceof exn) {
                        exn exnVar = (exn) gxnVar;
                        ((y3e) obj4).invoke(new Long(exnVar.a), exnVar.b, Boolean.valueOf(exnVar.c));
                    } else if (gxnVar instanceof fxn) {
                        ((Function0) obj3).invoke();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MenuItem menuItem = (MenuItem) obj6;
                menuItem.setTitle(((RecordingDetailFragment) obj2).getString(R.string.menu_edit_map_details));
                menuItem.setVisible(zBooleanValue);
                ((MenuItem) obj5).setVisible(zBooleanValue);
                ((MenuItem) obj4).setVisible(!zBooleanValue);
                ((MenuItem) obj3).setVisible(zBooleanValue);
                return Unit.a;
        }
    }

    public /* synthetic */ whf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public whf(Function1 function1, Function2 function2, Function1 function3, Function2 function4, Function1 function5) {
        this.b = (byte) 0;
        this.c = function1;
        this.f = function2;
        this.d = function3;
        this.g = function4;
        this.e = function5;
    }
}
