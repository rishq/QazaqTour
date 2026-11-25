package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o6v extends bl20 {
    public static final r6v m = new r6v(isg.c0(a.c(g7v.a)));
    public final gs7 c;
    public final zxm d;
    public final ofy e;
    public final x1v f;
    public final io6 g;
    public final e6x h;
    public final e6x i;
    public final e6x j;
    public final m4w k;
    public final m4w l;

    public o6v(gs7 gs7Var, zxm zxmVar, ofy ofyVar, x1v x1vVar, io6 io6Var) {
        ofyVar.getClass();
        io6Var.getClass();
        this.c = gs7Var;
        this.d = zxmVar;
        this.e = ofyVar;
        this.f = x1vVar;
        this.g = io6Var;
        this.h = al6.O("");
        e6x e6xVarO = al6.O(m);
        this.i = e6xVarO;
        this.j = e6xVarO;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.k = m4wVarC;
        this.l = m4wVarC;
        ln1.f0(a930.G(this), io6Var, null, new l6v(this, null, (byte) 0), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(String str, yk6 yk6Var) {
        m6v m6vVar;
        if (yk6Var instanceof m6v) {
            m6vVar = (m6v) yk6Var;
            int i = m6vVar.j;
            if ((i & Level.ALL_INT) != 0) {
                m6vVar.j = i - Level.ALL_INT;
            } else {
                m6vVar = new m6v(this, yk6Var);
            }
        } else {
            m6vVar = new m6v(this, yk6Var);
        }
        Object objD = m6vVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m6vVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            i4v i4vVar = new i4v(str);
            this.c.getClass();
            List listJ = iz4.j(w4v.Park, w4v.Place, w4v.Poi);
            j4v j4vVar = j4v.User;
            k4v k4vVar = k4v.CustomRouteEditor;
            j4vVar.getClass();
            k4vVar.getClass();
            m6vVar.j = 1;
            objD = this.d.D(i4vVar, listJ, m6vVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        s4v s4vVar = (s4v) objD;
        if (s4vVar != null) {
            if (s4vVar instanceof r4v) {
                h6v h6vVar = ((r4v) s4vVar).a;
                if (h6vVar.a.isEmpty()) {
                    return q6v.a;
                }
                List list = h6vVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new j7v(a4v.a((yob) it.next(), false), false, null));
                }
                return new r6v(isg.c0(arrayList));
            }
            if (s4vVar instanceof q4v) {
                return new p6v(new x2v(new bpy(R.string.explore_error_null_state_title), new bpy(R.string.explore_error_null_state_body), new bpy(R.string.explore_error_null_state_cta)));
            }
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C6(String str, yk6 yk6Var) {
        n6v n6vVar;
        Object obj;
        e6x e6xVar;
        Object value;
        if (yk6Var instanceof n6v) {
            n6vVar = (n6v) yk6Var;
            int i = n6vVar.j;
            if ((i & Level.ALL_INT) != 0) {
                n6vVar.j = i - Level.ALL_INT;
            } else {
                n6vVar = new n6v(this, yk6Var);
            }
        } else {
            n6vVar = new n6v(this, yk6Var);
        }
        Object objB6 = n6vVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = n6vVar.j;
        if (i2 == 0) {
            hzg.W(objB6);
            if (StringsKt.T(str)) {
                obj = m;
            } else {
                n6vVar.j = 1;
                objB6 = B6(str, n6vVar);
                if (objB6 == obj2) {
                    return obj2;
                }
            }
            do {
                e6xVar = this.i;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, obj));
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB6);
        obj = (s6v) objB6;
        do {
            e6xVar = this.i;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, obj));
        return Unit.a;
    }
}
