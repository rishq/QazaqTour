package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e6r implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ hqw e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ b4e i;

    public /* synthetic */ e6r(i6r i6rVar, w7r w7rVar, Function1 function1, int i, int i2, uhl uhlVar, hqw hqwVar) {
        this.g = i6rVar;
        this.h = w7rVar;
        this.i = function1;
        this.c = i;
        this.d = i2;
        this.f = uhlVar;
        this.e = hqwVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        boolean z = true;
        pk5 pk5Var = qk5.a;
        b4e b4eVar = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                i6r i6rVar = (i6r) obj5;
                w7r w7rVar = (w7r) obj4;
                Function1 function1 = (Function1) b4eVar;
                final s6w s6wVar = (s6w) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(s6wVar) : ((wce) rk5Var).j(s6wVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    a aVar = i6rVar.a;
                    final int i = this.c;
                    boolean zF = wceVar.f(i);
                    final int i2 = this.d;
                    boolean zF2 = zF | wceVar.f(i2);
                    if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !wceVar.j(s6wVar))) {
                        z = false;
                    }
                    boolean z2 = zF2 | z;
                    Object objO0 = wceVar.o0();
                    if (z2 || objO0 == pk5Var) {
                        final byte b2 = 0;
                        final uhl uhlVar = this.f;
                        final hqw hqwVar = this.e;
                        Function1 function2 = new Function1() { // from class: f6r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                byte b3 = b2;
                                hqw hqwVar2 = hqwVar;
                                uhl uhlVar2 = uhlVar;
                                s6w s6wVar2 = s6wVar;
                                int i3 = i2;
                                int i4 = i;
                                guh guhVar = (guh) obj6;
                                guhVar.getClass();
                                switch (b3) {
                                    case 0:
                                        if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar2.getValue()).booleanValue()) {
                                            uhlVar2.setValue(Boolean.TRUE);
                                            int iG = ((int) (guhVar.g() & 4294967295L)) + i4 + i3;
                                            int iE = (int) s6wVar2.e();
                                            if (iG > iE) {
                                                iG = iE;
                                            }
                                            hqwVar2.h(iG);
                                        }
                                        break;
                                    default:
                                        if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar2.getValue()).booleanValue()) {
                                            uhlVar2.setValue(Boolean.TRUE);
                                            int iG2 = ((int) (guhVar.g() & 4294967295L)) + i4 + i3;
                                            int iE2 = (int) s6wVar2.e();
                                            if (iG2 > iE2) {
                                                iG2 = iE2;
                                            }
                                            hqwVar2.h(iG2);
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(function2);
                        objO0 = function2;
                    }
                    fti.r(aVar, w7rVar, function1, eo1.F(l7lVar, (Function1) objO0), wceVar, 0, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                txt txtVar = (txt) obj5;
                Function0 function0 = (Function0) obj4;
                Function0 function3 = (Function0) b4eVar;
                final s6w s6wVar2 = (s6w) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s6wVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(s6wVar2) : ((wce) rk5Var2).j(s6wVar2) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    final hqw hqwVar2 = this.e;
                    if (hqwVar2.g() == 0) {
                        hqwVar2.h((int) s6wVar2.e());
                    }
                    String str = txtVar.a;
                    final int i3 = this.c;
                    boolean zF3 = wceVar2.f(i3);
                    final int i4 = this.d;
                    boolean zF4 = ((iIntValue2 & 14) == 4 || ((iIntValue2 & 8) != 0 && wceVar2.j(s6wVar2))) | zF3 | wceVar2.f(i4);
                    Object objO1 = wceVar2.o0();
                    if (zF4 || objO1 == pk5Var) {
                        final byte b3 = 1;
                        final uhl uhlVar2 = this.f;
                        objO1 = new Function1() { // from class: f6r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                byte b4 = b3;
                                hqw hqwVar3 = hqwVar2;
                                uhl uhlVar3 = uhlVar2;
                                s6w s6wVar3 = s6wVar2;
                                int i5 = i4;
                                int i6 = i3;
                                guh guhVar = (guh) obj6;
                                guhVar.getClass();
                                switch (b4) {
                                    case 0:
                                        if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar3.getValue()).booleanValue()) {
                                            uhlVar3.setValue(Boolean.TRUE);
                                            int iG = ((int) (guhVar.g() & 4294967295L)) + i6 + i5;
                                            int iE = (int) s6wVar3.e();
                                            if (iG > iE) {
                                                iG = iE;
                                            }
                                            hqwVar3.h(iG);
                                        }
                                        break;
                                    default:
                                        if (((int) (guhVar.g() & 4294967295L)) > 0 && !((Boolean) uhlVar3.getValue()).booleanValue()) {
                                            uhlVar3.setValue(Boolean.TRUE);
                                            int iG2 = ((int) (guhVar.g() & 4294967295L)) + i6 + i5;
                                            int iE2 = (int) s6wVar3.e();
                                            if (iG2 > iE2) {
                                                iG2 = iE2;
                                            }
                                            hqwVar3.h(iG2);
                                        }
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO1);
                    }
                    e9j.q(0, wceVar2, eo1.F(l7lVar, (Function1) objO1), str, function0, function3);
                    boolean zH = wceVar2.h(function3);
                    Object objO2 = wceVar2.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new zyp(function3, (byte) 19);
                        wceVar2.R0(objO2);
                    }
                    yg8.b(0, 1, wceVar2, (Function0) objO2, false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ e6r(txt txtVar, Function0 function0, Function0 function1, int i, int i2, hqw hqwVar, uhl uhlVar) {
        this.g = txtVar;
        this.h = function0;
        this.i = function1;
        this.c = i;
        this.d = i2;
        this.e = hqwVar;
        this.f = uhlVar;
    }
}
