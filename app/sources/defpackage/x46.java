package defpackage;

import android.content.Context;
import io.embrace.android.embracesdk.internal.config.instrumented.schema.InstrumentedConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x46 implements iyo {
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public x46(t7a t7aVar, File file, InstrumentedConfig instrumentedConfig, v2y v2yVar, swf swfVar) {
        Object fctVar;
        t7aVar.getClass();
        file.getClass();
        instrumentedConfig.getClass();
        boolean z = instrumentedConfig.getProject().getAppId() == null;
        this.b = z;
        ftg ftgVar = z ? null : new ftg(t7aVar, new File(file, "embrace_remote_config"), new h2q(this, (byte) 0));
        this.c = ftgVar;
        try {
            ect ectVar = gct.c;
            fctVar = ftgVar != null ? ftgVar.n() : null;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        dbx dbxVar = (dbx) (fctVar instanceof fct ? null : fctVar);
        this.d = dbxVar;
        mys mysVar = dbxVar != null ? dbxVar.a : null;
        this.e = mysVar;
        this.f = myh.b(new ijd(v2yVar, this, swfVar, (byte) 24));
        xp30 xp30Var = new xp30(new h2q(this, (byte) 1));
        this.g = xp30Var;
        this.h = new zdk(xp30Var, instrumentedConfig, mysVar);
    }

    public static ArrayList a(List list, List list2) {
        ArrayList arrayListO0 = CollectionsKt.O0(list2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int iIntValue = ((Number) pair.b).intValue();
            int iIntValue2 = ((Number) pair.c).intValue();
            kg6 kg6Var = (kg6) arrayListO0.get(iIntValue);
            zf6 zf6Var = kg6Var instanceof zf6 ? (zf6) kg6Var : null;
            kg6 kg6Var2 = (kg6) arrayListO0.get(iIntValue2);
            zf6 zf6Var2 = kg6Var2 instanceof zf6 ? (zf6) kg6Var2 : null;
            if (zf6Var != null && zf6Var2 != null) {
                int iB = b(zf6Var);
                int iB2 = b(zf6Var2);
                if (iB != -1 && iB2 != -1) {
                    goi goiVar = zf6Var.b;
                    doi doiVar = goiVar instanceof doi ? (doi) goiVar : null;
                    zf6 zf6Var3 = doiVar != null ? new zf6(doiVar.a(Integer.valueOf(iB2))) : null;
                    goi goiVar2 = zf6Var2.b;
                    doi doiVar2 = goiVar2 instanceof doi ? (doi) goiVar2 : null;
                    zf6 zf6Var4 = doiVar2 != null ? new zf6(doiVar2.a(Integer.valueOf(iB))) : null;
                    if (zf6Var3 != null && zf6Var4 != null) {
                        arrayListO0.set(iIntValue, zf6Var3);
                        arrayListO0.set(iIntValue2, zf6Var4);
                        Collections.swap(arrayListO0, iIntValue, iIntValue2);
                    }
                }
            }
        }
        return arrayListO0;
    }

    public static int b(zf6 zf6Var) {
        Integer order;
        goi goiVar = zf6Var.b;
        doi doiVar = goiVar instanceof doi ? (doi) goiVar : null;
        fy10 fy10Var = doiVar != null ? doiVar.f : null;
        if (fy10Var != null && (order = fy10Var.getOrder()) != null) {
            return order.intValue();
        }
        Integer numH = goiVar.h();
        if (numH != null) {
            return numH.intValue();
        }
        y.h("ContentListReorderLists", "Could not get order. Please investigate.");
        return -1;
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        d26 d26Var = (d26) obj;
        d26Var.getClass();
        a36 a36VarQ = p9q.Q(d26Var, (Context) this.c, false, false, this.b, 4);
        return a36VarQ == null ? new b36() : new s16(a36VarQ.f, a36VarQ, (jv1) this.d, (ft4) this.e, (l8i) this.f, (wic) this.g, 0, (owm) this.h, 192);
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        d26 d26Var = (d26) obj;
        d26Var.getClass();
        if (!(u7fVar instanceof s16)) {
            return null;
        }
        a36 a36VarQ = p9q.Q(d26Var, (Context) this.c, false, false, this.b, 4);
        if (a36VarQ != null) {
            ((s16) u7fVar).e = a36VarQ;
        }
        return Unit.a;
    }

    public x46(g0r g0rVar, jpi jpiVar, io6 io6Var) {
        g0rVar.getClass();
        jpiVar.getClass();
        io6Var.getClass();
        this.c = g0rVar;
        this.d = jpiVar;
        this.e = io6Var;
        this.f = uq50.f();
        e6x e6xVarO = al6.O(l2t.a);
        this.g = e6xVarO;
        this.h = cn1.j(e6xVarO, io6Var);
    }

    public x46(Context context, br30 br30Var) {
        this.c = context.getApplicationContext();
        this.d = br30Var;
        m160 m160Var = o160.c;
        this.g = g260.f;
        this.h = we50.a;
    }

    public x46(o220 o220Var, s9 s9Var, sx5 sx5Var, hw5 hw5Var, ofy ofyVar) {
        o220Var.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        this.c = o220Var;
        this.d = s9Var;
        this.e = sx5Var;
        this.f = ofyVar;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
    }

    public x46(Context context, boolean z, jv1 jv1Var, ft4 ft4Var, l8i l8iVar, wic wicVar, owm owmVar) {
        this.c = context;
        this.b = z;
        this.d = jv1Var;
        this.e = ft4Var;
        this.f = l8iVar;
        this.g = wicVar;
        this.h = owmVar;
    }

    public x46(Context context) {
        this.c = context;
        this.d = tc2.f;
    }
}
