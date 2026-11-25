package defpackage;

import com.alltrails.alltrails.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g820 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v820 c;

    public /* synthetic */ g820(v820 v820Var, byte b) {
        this.b = b;
        this.c = v820Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ya yaVar;
        cpy apyVar;
        uoy uoyVarE;
        byte b = this.b;
        v820 v820Var = this.c;
        switch (b) {
            case 0:
                ((w820) obj).getClass();
                kmu kmuVar = v820Var.e;
                w820 w820VarU4 = v820Var.U4();
                xow xowVar = xow.Offline;
                kmuVar.getClass();
                return kmu.m(w820VarU4, xowVar);
            case 1:
                List list = (List) obj;
                vok vokVarK = v820Var.i.k();
                list.getClass();
                vokVarK.getClass();
                List<va> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (va vaVar : list2) {
                    vaVar.getClass();
                    boolean z = vaVar instanceof pa;
                    if (z || (vaVar instanceof qa) || (vaVar instanceof sa) || (vaVar instanceof ta)) {
                        yaVar = ya.Individual;
                    } else {
                        if (!(vaVar instanceof ra)) {
                            if (vaVar instanceof ua) {
                                yaVar = ya.Other;
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        yaVar = ya.Streak;
                    }
                    ya yaVar2 = yaVar;
                    String strB = vaVar.b();
                    apy apyVarF = dpy.f(vaVar.getTitle());
                    if (z) {
                        uoyVarE = e8x.d(((pa) vaVar).e, vokVarK);
                    } else if (vaVar instanceof qa) {
                        uoyVarE = e8x.e(((qa) vaVar).e, vokVarK);
                    } else if (vaVar instanceof ra) {
                        int i = ((ra) vaVar).e;
                        DecimalFormat decimalFormat = e8x.a;
                        uoyVarE = dpy.e(R.string.time_month_label, dpy.f(String.valueOf(i)));
                    } else if (vaVar instanceof sa) {
                        uoyVarE = e8x.e(((sa) vaVar).e, vokVarK);
                    } else {
                        if (vaVar instanceof ta) {
                            o1g o1gVarC = e8x.c(((ta) vaVar).e);
                            uoyVarE = dpy.e(R.string.time_hours_minutes_label, dpy.f(o1gVarC.a), dpy.f(o1gVarC.b));
                        } else {
                            if (!(vaVar instanceof ua)) {
                                k530.a();
                                return null;
                            }
                            apyVar = new apy(((ua) vaVar).e);
                        }
                        arrayList.add(new za(yaVar2, strB, apyVarF, new o05(vaVar.getBackgroundColor()), apyVar, vaVar.a(), isg.c0(vaVar.d()), vaVar.c()));
                    }
                    apyVar = uoyVarE;
                    arrayList.add(new za(yaVar2, strB, apyVarF, new o05(vaVar.getBackgroundColor()), apyVar, vaVar.a(), isg.c0(vaVar.d()), vaVar.c()));
                }
                return new tb(isg.c0(arrayList));
            case 2:
                kmu kmuVar2 = v820Var.e;
                w820 w820VarU5 = v820Var.U4();
                kmuVar2.getClass();
                w820VarU5.getClass();
                return w820.c(w820VarU5, null, sb.b, null, null, false, 0, null, null, null, null, 1021);
            default:
                kmu kmuVar3 = v820Var.e;
                w820 w820VarU6 = v820Var.U4();
                kmuVar3.getClass();
                w820VarU6.getClass();
                return w820.c(w820VarU6, null, null, jnh.a, null, false, 0, null, null, null, null, 1019);
        }
    }
}
