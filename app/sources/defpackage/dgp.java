package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dgp implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;

    public /* synthetic */ dgp(int i, h0p h0pVar, long j, ArrayList arrayList, Function1 function1) {
        this.c = i;
        this.e = h0pVar;
        this.d = j;
        this.f = arrayList;
        this.g = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                qkp qkpVar = (qkp) obj5;
                e4p e4pVar = (e4p) obj4;
                Function0 function0 = (Function0) b4eVar;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o7l o7lVarN = yg8.n(l7l.b, this.d, bb20.k);
                    lkp lkpVar = (lkp) qkpVar;
                    boolean zJ = wceVar.j(e4pVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        q31 q31Var = new q31(3, e4pVar, e4p.class, "onGuideClick", "onGuideClick(Lcom/alltrails/guides/ui/shared/cardlistitem/GuideCardListItemViewState;II)V", 0, (byte) 8);
                        wceVar.R0(q31Var);
                        objO0 = q31Var;
                    }
                    yi7 yi7Var = new yi7((y3e) ((dfh) objO0), (byte) 1);
                    boolean zJ2 = wceVar.j(e4pVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        pgp pgpVar = new pgp(0, e4pVar, e4p.class, "onExploreMoreGuidesClick", "onExploreMoreGuidesClick()V", 0, HttpConstants.CR);
                        wceVar.R0(pgpVar);
                        objO1 = pgpVar;
                    }
                    isi.q(lkpVar, this.c, yi7Var, (Function0) ((dfh) objO1), function0, o7lVarN, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                h0p h0pVar = (h0p) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                Function1 function1 = (Function1) b4eVar;
                o7l o7lVar = (o7l) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                o7lVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(o7lVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    Object objO2 = wceVar2.o0();
                    int i = this.c;
                    if (objO2 == pk5Var) {
                        objO2 = (ei20) function1.invoke(arrayList.get(i));
                        wceVar2.R0(objO2);
                    }
                    pgj.i(o7lVar, (ei20) objO2, i == h0pVar.d.c(), 0, this.d, ((wjq) arrayList.get(i)).getPlaceholderImageRes(), wceVar2, (iIntValue2 & 14) | 48);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ dgp(long j, qkp qkpVar, e4p e4pVar, int i, Function0 function0) {
        this.d = j;
        this.e = qkpVar;
        this.f = e4pVar;
        this.c = i;
        this.g = function0;
    }
}
