package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gae implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i1r c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ z9e e;
    public final /* synthetic */ Function1 f;

    public /* synthetic */ gae(i1r i1rVar, Function1 function1, z9e z9eVar, Function1 function2) {
        this.b = (byte) 1;
        this.c = i1rVar;
        this.d = function1;
        this.e = z9eVar;
        this.f = function2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        switch (b) {
            case 0:
                gqf gqfVar = (gqf) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                gqfVar.getClass();
                if ((iIntValue & 6) == 0) {
                    i = (((wce) rk5Var).h(gqfVar) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= ((wce) rk5Var).i(zBooleanValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    bpy bpyVar = new bpy(R.string.gallery_show_all);
                    z9e z9eVar = this.e;
                    boolean zJ = wceVar.j(z9eVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new rud(1, z9eVar, z9e.class, "onTrailDetailsButtonClick", "onTrailDetailsButtonClick(Lcom/alltrails/gallery/ui/highlights/model/HighlightItemViewState;)V", 0, (byte) 12);
                        wceVar.R0(objO0);
                    }
                    dfh dfhVar = (dfh) objO0;
                    o7l o7lVarJ = hzg.j(phw.g(phw.e(l7lVar, 1.0f), mwr.L(wceVar)));
                    Function1 function1 = this.d;
                    boolean zH = wceVar.h(function1) | ((i & 14) == 4);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new hae(function1, gqfVar, (byte) 1);
                        wceVar.R0(objO1);
                    }
                    k4q.i(gqfVar, zBooleanValue, bpyVar, this.c, function1, (Function1) dfhVar, this.f, b.c(o7lVarJ, false, null, null, (Function0) objO1, 15), false, wceVar, i & 126, 256);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                gqf gqfVar2 = (gqf) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                gqfVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    i2 = iIntValue2 | (((wce) rk5Var2).h(gqfVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).i(zBooleanValue2) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    bpy bpyVar2 = new bpy(R.string.gallery_show_all);
                    z9e z9eVar2 = this.e;
                    boolean zJ2 = wceVar2.j(z9eVar2);
                    Object objO2 = wceVar2.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        sxn sxnVar = new sxn(1, z9eVar2, z9e.class, "onTrailDetailsButtonClick", "onTrailDetailsButtonClick(Lcom/alltrails/gallery/ui/highlights/model/HighlightItemViewState;)V", 0, (byte) 14);
                        wceVar2.R0(sxnVar);
                        objO2 = sxnVar;
                    }
                    Function1 function2 = (Function1) ((dfh) objO2);
                    o7l o7lVarJ2 = hzg.j(phw.g(phw.e(l7lVar, 1.0f), mwr.L(wceVar2)));
                    Function1 function3 = this.d;
                    boolean zH2 = wceVar2.h(function3) | ((i2 & 14) == 4);
                    Object objO3 = wceVar2.o0();
                    if (zH2 || objO3 == pk5Var) {
                        objO3 = new hae(function3, gqfVar2, (byte) 4);
                        wceVar2.R0(objO3);
                    }
                    k4q.i(gqfVar2, zBooleanValue2, bpyVar2, this.c, function3, function2, this.f, b.c(o7lVarJ2, false, null, null, (Function0) objO3, 15), false, wceVar2, i2 & 126, 256);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                gqf gqfVar3 = (gqf) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                gqfVar3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    i3 = (((wce) rk5Var3).h(gqfVar3) ? 4 : 2) | iIntValue3;
                } else {
                    i3 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).i(zBooleanValue3) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    bpy bpyVar3 = new bpy(R.string.gallery_show_trail_tour);
                    z9e z9eVar3 = this.e;
                    boolean zJ3 = wceVar3.j(z9eVar3);
                    Object objO4 = wceVar3.o0();
                    if (zJ3 || objO4 == pk5Var) {
                        objO4 = new sxn(1, z9eVar3, z9e.class, "onTrailDetailsButtonClick", "onTrailDetailsButtonClick(Lcom/alltrails/gallery/ui/highlights/model/HighlightItemViewState;)V", 0, (byte) 22);
                        wceVar3.R0(objO4);
                    }
                    dfh dfhVar2 = (dfh) objO4;
                    o7l o7lVarJ3 = hzg.j(phw.g(phw.e(l7lVar, 1.0f), mwr.L(wceVar3)));
                    Function1 function4 = this.d;
                    int i4 = i3 & 14;
                    boolean zH3 = wceVar3.h(function4) | (i4 == 4);
                    Object objO5 = wceVar3.o0();
                    if (zH3 || objO5 == pk5Var) {
                        objO5 = new hae(function4, gqfVar3, (byte) 5);
                        wceVar3.R0(objO5);
                    }
                    k4q.i(gqfVar3, zBooleanValue3, bpyVar3, this.c, function4, (Function1) dfhVar2, this.f, b.c(o7lVarJ3, false, null, null, (Function0) objO5, 15), true, wceVar3, 100663296 | i4 | (i3 & SyslogConstants.LOG_ALERT), 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gae(z9e z9eVar, Function1 function1, i1r i1rVar, Function1 function2, byte b) {
        this.b = b;
        this.e = z9eVar;
        this.d = function1;
        this.c = i1rVar;
        this.f = function2;
    }
}
