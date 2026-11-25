package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eai implements add {
    public final /* synthetic */ tfg b;
    public final /* synthetic */ List c;
    public final /* synthetic */ List d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ List f;
    public final /* synthetic */ fbi g;

    public eai(tfg tfgVar, List list, List list2, ArrayList arrayList, List list3, fbi fbiVar) {
        this.b = tfgVar;
        this.c = list;
        this.d = list2;
        this.e = arrayList;
        this.f = list3;
        this.g = fbiVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        tfg tfgVar;
        x3f x3fVar;
        tfg tfgVarG;
        Map map;
        fai faiVarD;
        o0v o0vVar = (o0v) obj;
        if (o0vVar == null) {
            return Unit.a;
        }
        boolean z = o0vVar instanceof m0v;
        List list = this.c;
        tfg tfgVar2 = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList();
            int size = tfgVar2.b.size();
            for (int i = 0; i < size; i++) {
                x71 x71Var = (x71) CollectionsKt.W(i, list);
                if (x71Var != null && (map = (Map) CollectionsKt.W(i, this.d)) != null) {
                    m0v m0vVar = (m0v) o0vVar;
                    long jB = x71Var.b(x71Var.a.getLength() * m0vVar.a);
                    z1o z1oVar = new z1o(jB);
                    if (!iyi.y(jB)) {
                        z1oVar = null;
                    }
                    if (z1oVar != null && (faiVarD = e3o.D(map, Float.intBitsToFloat((int) (z1oVar.a >> 32)))) != null) {
                        arrayList.add(new q0v(m0vVar.a, i, faiVarD.b, faiVarD.c, faiVarD.a, p0v.Programmatic));
                    }
                }
            }
            tfgVarG = isg.c0(arrayList);
            if (tfgVarG.b.isEmpty()) {
                tfgVarG = null;
            }
        } else {
            if (!(o0vVar instanceof n0v)) {
                k530.a();
                return null;
            }
            List list2 = (List) CollectionsKt.W(0, this.e);
            if (list2 == null) {
                return Unit.a;
            }
            n0v n0vVar = (n0v) o0vVar;
            int i2 = n0vVar.a;
            PointF pointF = (PointF) CollectionsKt.W(i2, list2);
            if (pointF == null) {
                return Unit.a;
            }
            long jV = r2j.V(pointF);
            mai maiVar = (mai) CollectionsKt.W(0, tfgVar2);
            if (maiVar == null || (tfgVar = maiVar.a) == null || (x3fVar = (x3f) CollectionsKt.W(i2, tfgVar)) == null) {
                return Unit.a;
            }
            x71 x71Var2 = (x71) CollectionsKt.W(0, list);
            if (x71Var2 == null) {
                return Unit.a;
            }
            Map map2 = (Map) CollectionsKt.W(0, this.f);
            if (map2 == null) {
                return Unit.a;
            }
            int i3 = n0vVar.a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jV >> 32));
            float length = x71Var2.a.getLength();
            Float f = (Float) map2.get(Float.valueOf(fIntBitsToFloat));
            float fFloatValue = 0.0f;
            if (f != null) {
                if (length <= 0.0f) {
                    f = null;
                }
                if (f != null) {
                    fFloatValue = f.floatValue() / length;
                }
            }
            tfgVarG = isg.G(new q0v(fFloatValue, 0, i3, x3fVar, jV, p0v.Programmatic));
        }
        fbi fbiVar = this.g;
        ((nqw) fbiVar.f).setValue(null);
        Object objEmit = fbiVar.e.emit(tfgVarG, continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objEmit != vo6Var) {
            objEmit = Unit.a;
        }
        return objEmit == vo6Var ? objEmit : Unit.a;
    }
}
