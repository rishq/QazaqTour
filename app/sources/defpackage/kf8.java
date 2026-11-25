package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kf8 {
    public final fav a;

    public kf8(fav favVar) {
        favVar.getClass();
        this.a = favVar;
    }

    public x8g a() {
        return cx8.g;
    }

    public String b() {
        return "Ui Sandbox (+Ui Triggers)";
    }

    public ycd c(wce wceVar, int i) {
        wceVar.F0(-977857323);
        Object objO0 = wceVar.o0();
        byte b = 20;
        boolean z = true;
        Object obj = qk5.a;
        if (objO0 == obj) {
            hqm hqmVar = hqm.a;
            List listJ = iz4.j(t6b.a, g37.a, wk2.a, ao10.a, otd.a, rxn.a, a5z.a, hqmVar, bzm.a, ldk.a, blm.a, q5p.a, b2y.a, yyb.a, adq.a, oy1.a, hqmVar, pe20.a, n93.b, dk8.a, v4w.a, do9.a, jip.a, n93.c, b2z.a, isk.a, c01.a);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listJ) {
                if (((m7v) obj2).a()) {
                    arrayList.add(obj2);
                }
            }
            wceVar.R0(arrayList);
            objO0 = arrayList;
        }
        Object obj3 = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        wceVar.F0(876959563);
        List<m7v> list = (List) objO0;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
        for (m7v m7vVar : list) {
            String title = m7vVar.getTitle();
            w8g w8gVar = new w8g(m7vVar.b());
            boolean zJ = (((((i & 14) ^ 6) <= 4 || !wceVar.j(this)) && (i & 6) != 4) ? false : z) | wceVar.j(obj3) | wceVar.j(m7vVar);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == obj) {
                objO1 = new wrr(this, obj3, m7vVar, b);
                wceVar.R0(objO1);
            }
            arrayList2.add(new n1z(title, w8gVar, (Function0) objO1, m7vVar.c()));
            z = true;
        }
        wceVar.w(false);
        tfg tfgVarC0 = isg.c0(arrayList2);
        Object objO2 = wceVar.o0();
        if (objO2 == obj) {
            objO2 = new gv6(tfgVarC0, (byte) 2);
            wceVar.R0(objO2);
        }
        ycd ycdVar = (ycd) objO2;
        wceVar.w(false);
        return ycdVar;
    }
}
