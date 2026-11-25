package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class alm {
    public static final x6d a = new x6d("navigator-sandbox-user-point", R.drawable.ic_puck_and_cone, s7g.CENTER, null, null, null, 504);

    public static final void a(ejo ejoVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1741598938);
        int i2 = (wceVar.j(ejoVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            tsi.j(CollectionsKt.M0(ejoVar.a), ejoVar.e, ejoVar.d, ejoVar.b, ejoVar.c, null, null, null, null, null, wceVar, 6, 0, 2016);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(ejoVar, i, (byte) 8);
        }
    }

    public static final void b(final plm plmVar, final o7l o7lVar, rk5 rk5Var, final int i) {
        final o7l o7lVar2;
        plmVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2104695659);
        int i2 = (wceVar.j(plmVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        final byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            uhl uhlVarU = hvo.u(plmVar.l, wceVar, 0);
            uhl uhlVarT = hvo.t(plmVar.m, "", null, null, null, wceVar, 48, 14);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                ykm ykmVar = ((qlm) uhlVarU.getValue()).a;
                tfg tfgVar = ykmVar.a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(((vie) it.next()).b));
                }
                double dK = CollectionsKt.K(arrayList);
                tfg tfgVar2 = ykmVar.a;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
                Iterator it2 = tfgVar2.b.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Double.valueOf(((vie) it2.next()).c));
                }
                mek mekVar = new mek(new irj(new vie(dK, CollectionsKt.K(arrayList2), (n3l) null), new gf30(11.5d), (qt8) null, (qt8) null, (e9d) null, (rie) null, 122), new gtj(false, false, 509, false), 118);
                wceVar.R0(mekVar);
                objO0 = mekVar;
            }
            mek mekVar2 = (mek) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new cik();
                wceVar.R0(objO1);
            }
            cik cikVar = (cik) objO1;
            ejo ejoVar = new ejo(isg.d0(((qlm) uhlVarU.getValue()).j), ((qlm) uhlVarU.getValue()).i.isSatelliteLayer(), plmVar.g, plmVar.f, plmVar.e, isg.H(new wor[0]), new mac(), new cmf());
            List listY = x9j.Y(plmVar.h, ejoVar, wceVar, 64);
            if (((String) uhlVarT.getValue()).length() == 0) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2(plmVar, o7lVar, i, b) { // from class: zkm
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ plm c;
                        public final /* synthetic */ o7l d;

                        {
                            this.b = b;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b2 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    alm.b(this.c, this.d, rk5Var2, p45.i0(9));
                                    break;
                                default:
                                    alm.b(this.c, this.d, rk5Var2, p45.i0(9));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            List list = igk.a;
            String str = (String) uhlVarT.getValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new m4m((byte) 11);
                wceVar.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new i1m((byte) 14);
                wceVar.R0(objO3);
            }
            o7lVar2 = o7lVar;
            ftj.a.a(o7lVar2, mekVar2, null, str, function0, cikVar, null, (Function1) objO3, null, null, nn1.f, szr.K(1798082507, wceVar, new k4m(plmVar, uhlVarU, (byte) 8)), null, null, null, null, null, null, null, null, new luq(new j3h(szr.K(-2084136951, wceVar, new iqf(listY, ejoVar, plmVar, uhlVarU, (byte) 22)), (byte) 11), (byte) 0), null, null, wceVar, ((i2 >> 3) & 14) | 12869680, 54, 0, 7336772);
            wceVar = wceVar;
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b2 = 1;
            f6sVarE2.d = new Function2(plmVar, o7lVar2, i, b2) { // from class: zkm
                public final /* synthetic */ byte b;
                public final /* synthetic */ plm c;
                public final /* synthetic */ o7l d;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            alm.b(this.c, this.d, rk5Var2, p45.i0(9));
                            break;
                        default:
                            alm.b(this.c, this.d, rk5Var2, p45.i0(9));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }
}
