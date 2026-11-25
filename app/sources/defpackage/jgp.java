package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jgp implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ qkp d;
    public final /* synthetic */ e4p e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;

    public /* synthetic */ jgp(long j, qkp qkpVar, e4p e4pVar, nhp nhpVar, Function0 function0) {
        this.c = j;
        this.d = qkpVar;
        this.e = e4pVar;
        this.f = nhpVar;
        this.g = function0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.g;
        Object obj4 = this.f;
        qkp qkpVar = this.d;
        switch (b) {
            case 0:
                e1i e1iVar = (e1i) obj4;
                Function1 function1 = (Function1) b4eVar;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    hpf hpfVar = ((dkp) qkpVar).a;
                    e4p e4pVar = this.e;
                    boolean zJ = wceVar.j(e4pVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        mth mthVar = new mth(2, e4pVar, e4p.class, "onHeroImageView", "onHeroImageView(ILjava/lang/String;)V", 0, (byte) 14);
                        wceVar.R0(mthVar);
                        objO0 = mthVar;
                    }
                    dfh dfhVar = (dfh) objO0;
                    boolean zJ2 = wceVar.j(e4pVar);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        pgp pgpVar = new pgp(0, e4pVar, e4p.class, "onReloadHeroImageCarousel", "onReloadHeroImageCarousel()V", 0, (byte) 11);
                        wceVar.R0(pgpVar);
                        objO1 = pgpVar;
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    boolean zJ3 = wceVar.j(e4pVar);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        pgp pgpVar2 = new pgp(0, e4pVar, e4p.class, "onHeroImageCarouselNotVisible", "onHeroImageCarouselNotVisible()V", 0, (byte) 12);
                        wceVar.R0(pgpVar2);
                        objO2 = pgpVar2;
                    }
                    dfh dfhVar3 = (dfh) objO2;
                    boolean zJ4 = wceVar.j(e4pVar);
                    Object objO3 = wceVar.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new pqg(e4pVar, (byte) 18);
                        wceVar.R0(objO3);
                    }
                    r9j.k(hpfVar, e1iVar, this.c, function1, (y3e) objO3, (Function0) dfhVar2, null, (Function2) dfhVar, (Function0) dfhVar3, wceVar, 384, 128);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                nhp nhpVar = (nhp) obj4;
                Function0 function0 = (Function0) b4eVar;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    o7l o7lVarN = yg8.n(l7l.b, this.c, bb20.k);
                    nkp nkpVar = (nkp) qkpVar;
                    e4p e4pVar2 = this.e;
                    boolean zJ5 = wceVar2.j(e4pVar2);
                    Object objO4 = wceVar2.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        mth mthVar2 = new mth(2, e4pVar2, e4p.class, "onTopSightCardClick", "onTopSightCardClick(Lcom/qazaqtour/infra/parks/photos/TopSightImageUrl;I)V", 0, (byte) 16);
                        wceVar2.R0(mthVar2);
                        objO4 = mthVar2;
                    }
                    bti.k(nkpVar, (Function2) ((dfh) objO4), function0, nhpVar.e, o7lVarN, wceVar2, 0, 0);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ jgp(qkp qkpVar, e4p e4pVar, e1i e1iVar, long j, Function1 function1) {
        this.d = qkpVar;
        this.e = e4pVar;
        this.f = e1iVar;
        this.c = j;
        this.g = function1;
    }
}
