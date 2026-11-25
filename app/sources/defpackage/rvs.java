package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rvs implements oj8 {
    public final ote a;
    public final s9 b;
    public final ki8 c;
    public final List d;
    public final Map e;
    public final List f;

    public rvs(s9 s9Var, ki8 ki8Var, ote oteVar) {
        oteVar.getClass();
        s9Var.getClass();
        this.a = oteVar;
        this.b = s9Var;
        this.c = ki8Var;
        ArrayList arrayList = new ArrayList();
        List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("profile"), new cj8("settings"), new cj8("rei")});
        h18.v(arrayList, listX, listX);
        Unit unit = Unit.a;
        this.d = CollectionsKt.M0(arrayList);
        this.e = sjk.m(new LinkedHashMap());
        this.f = a.c("qazaqtour://screen/profile/settings/rei");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        qvs qvsVar;
        Object objA;
        List list;
        List list2;
        List list3;
        List list4;
        dus dusVar;
        dss dssVar;
        if (continuation instanceof qvs) {
            qvsVar = (qvs) continuation;
            int i = qvsVar.m;
            if ((i & Level.ALL_INT) != 0) {
                qvsVar.m = i - Level.ALL_INT;
            } else {
                qvsVar = new qvs(this, (yk6) continuation);
            }
        } else {
            qvsVar = new qvs(this, (yk6) continuation);
        }
        Object obj = qvsVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qvsVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            vei veiVarB = a.b();
            s9 s9Var = this.b;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            veiVarB.add(new btl(Long.valueOf(ws10Var.p()), jer.Feed, null));
            veiVarB.add(new ltl(null));
            qvsVar.h = veiVarB;
            qvsVar.i = veiVarB;
            qvsVar.m = 1;
            objA = this.a.a(qvsVar);
            if (objA != vo6Var) {
                list = veiVarB;
                list2 = veiVarB;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            List list5 = qvsVar.i;
            List list6 = qvsVar.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            list2 = list6;
            list = list5;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dusVar = qvsVar.j;
            List list7 = qvsVar.i;
            List list8 = qvsVar.h;
            hzg.W(obj);
            list4 = list7;
            list3 = list8;
        }
        if (((Boolean) obj).booleanValue() && dusVar != null) {
            if (dusVar.equals(hts.INSTANCE)) {
                dssVar = bss.INSTANCE;
            } else {
                dssVar = css.INSTANCE;
            }
            list4.add(new stl(new qlx(dssVar)));
        }
        return ocr.a(new rol(a.a(list3)));
        ect ectVar = gct.c;
        dus dusVar2 = (dus) (objA instanceof fct ? null : objA);
        qvsVar.h = list2;
        qvsVar.i = list;
        qvsVar.j = dusVar2;
        qvsVar.m = 2;
        Object objB = this.c.a.b(ggc.ReiMembershipDiscounts, qvsVar);
        if (objB != vo6Var) {
            list3 = list2;
            list4 = list;
            obj = objB;
            dusVar = dusVar2;
            if (((Boolean) obj).booleanValue()) {
                if (dusVar.equals(hts.INSTANCE)) {
                    dssVar = bss.INSTANCE;
                } else {
                    dssVar = css.INSTANCE;
                }
                list4.add(new stl(new qlx(dssVar)));
            }
            return ocr.a(new rol(a.a(list3)));
        }
        return vo6Var;
    }

    @Override // defpackage.oj8
    public final List b() {
        return this.f;
    }

    @Override // defpackage.oj8
    public final List c() {
        return this.d;
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "ReiSettingsStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.e;
    }
}
