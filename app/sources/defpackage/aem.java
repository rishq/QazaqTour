package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aem extends lwx implements Function2 {
    public h40 h;
    public String i;
    public cck j;
    public v30 k;
    public boolean l;
    public byte m;
    public final /* synthetic */ a n;
    public final /* synthetic */ String o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aem(a aVar, String str, Continuation continuation) {
        super(2, continuation);
        this.n = aVar;
        this.o = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new aem(this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((aem) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 A[PHI: r4
  0x0101: PHI (r4v14 java.lang.Object) = (r4v13 java.lang.Object), (r4v27 java.lang.Object) binds: [B:43:0x00fe, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x017e  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        b40.c cVarM29boximpl;
        v30 v30Var;
        b40 map;
        b40 map2;
        Object objD;
        h40 h40Var;
        bf20 bf20Var;
        String name;
        bf20 bf20Var2;
        cck mapSummaryStats;
        t60 t60Var;
        v30 v30Var2;
        boolean zBooleanValue;
        r7s r7sVar;
        cck cckVar;
        boolean z;
        v30 v30Var3;
        b40 map3;
        b40 map4;
        ofy ofyVar;
        long j;
        a aVar = this.n;
        pcz pczVar = aVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.m;
        byte b2 = 1;
        Continuation continuation = null;
        if (b == 0) {
            hzg.W(obj);
            pczVar.getClass();
            aVar.L6(rsm.a);
            tcz tczVar = aVar.E;
            bf20 bf20Var3 = aVar.U1;
            if (bf20Var3 == null || (map2 = bf20Var3.getMap()) == null) {
                cVarM29boximpl = null;
            } else {
                Long l = new Long(map2.getLocalId());
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (l != null) {
                    cVarM29boximpl = b40.c.m29boximpl(b40.c.m30constructorimpl(l.longValue()));
                } else {
                    cVarM29boximpl = null;
                }
            }
            bf20 bf20Var4 = aVar.U1;
            if (bf20Var4 == null || (map = bf20Var4.getMap()) == null) {
                v30Var = null;
            } else {
                Long l2 = new Long(map.getTrailId());
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 != null) {
                    v30Var = new v30(l2.longValue());
                } else {
                    v30Var = null;
                }
            }
            xcm xcmVarK = pczVar.k(b9m.NavigatorScreen, (v6u) aVar.Z1.getValue(), aVar.H.getTrailSessionIsVerifiedComplete());
            this.m = (byte) 1;
            if (tczVar.a(cVarM29boximpl, v30Var, xcmVarK, this) != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b == 2) {
                hzg.W(obj);
                zt9 zt9Var = aVar.E1;
                this.m = (byte) 3;
                objD = zt9Var.D(this);
                if (objD != vo6Var) {
                    h40Var = ((dez) objD).getB40.PRESENTATION_TYPE_MAP java.lang.String();
                    bf20Var = aVar.U1;
                    if (bf20Var != null) {
                        name = null;
                    } else {
                        name = null;
                    }
                    bf20Var2 = aVar.U1;
                    if (bf20Var2 != null) {
                        mapSummaryStats = null;
                    } else {
                        mapSummaryStats = null;
                    }
                    t60Var = (t60) aVar.Q1.b.getValue();
                    if (t60Var != null) {
                        v30Var2 = new v30(t60Var.f.b);
                    } else {
                        v30Var2 = null;
                    }
                    zBooleanValue = ((Boolean) aVar.T1.b.getValue()).booleanValue();
                    r7sVar = aVar.o;
                    this.h = h40Var;
                    this.i = name;
                    this.j = mapSummaryStats;
                    this.k = v30Var2;
                    this.l = zBooleanValue;
                    this.m = (byte) 4;
                    if (r7sVar.d(this) != vo6Var) {
                        cckVar = mapSummaryStats;
                        z = zBooleanValue;
                        v30Var3 = v30Var2;
                    }
                }
                return vo6Var;
            }
            if (b == 3) {
                hzg.W(obj);
                objD = obj;
                h40Var = ((dez) objD).getB40.PRESENTATION_TYPE_MAP java.lang.String();
                bf20Var = aVar.U1;
                if (bf20Var != null || (map4 = bf20Var.getMap()) == null) {
                    name = null;
                } else {
                    name = map4.getName();
                }
                bf20Var2 = aVar.U1;
                if (bf20Var2 != null || (map3 = bf20Var2.getMap()) == null) {
                    mapSummaryStats = null;
                } else {
                    mapSummaryStats = map3.getMapSummaryStats();
                }
                t60Var = (t60) aVar.Q1.b.getValue();
                if (t60Var != null) {
                    v30Var2 = new v30(t60Var.f.b);
                } else {
                    v30Var2 = null;
                }
                zBooleanValue = ((Boolean) aVar.T1.b.getValue()).booleanValue();
                r7sVar = aVar.o;
                this.h = h40Var;
                this.i = name;
                this.j = mapSummaryStats;
                this.k = v30Var2;
                this.l = zBooleanValue;
                this.m = (byte) 4;
                if (r7sVar.d(this) != vo6Var) {
                    cckVar = mapSummaryStats;
                    z = zBooleanValue;
                    v30Var3 = v30Var2;
                }
                return vo6Var;
            }
            if (b != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.l;
            v30Var3 = this.k;
            cckVar = this.j;
            name = this.i;
            h40Var = this.h;
            hzg.W(obj);
        }
        pczVar.C.e();
        ln1.f0(pczVar.k, null, null, new wbz(pczVar, continuation, b2), 3);
        ofyVar = aVar.W;
        if (h40Var == null) {
            aVar.L6(qsm.a);
        } else {
            long j2 = h40Var.b;
            String str = h40Var.c;
            tfj tfjVarA = ofyVar.a();
            StringBuilder sbW = rr4.w("saveTrack: map local id: ", f40.b(j2), ", map name: ", name, ", map stats: ");
            sbW.append(cckVar);
            sbW.append(" trail remote id: ");
            sbW.append(v30Var3);
            sbW.append(" recordingDefaultName: ");
            String str2 = this.o;
            sbW.append(str2);
            sbW.append(" skipReviewFlow: ");
            sbW.append(z);
            tfj.c(tfjVarA, "NavigatorFragmentViewModel", sbW.toString(), null, 12);
            tfj.i(ofyVar.a(), "NavigatorFragmentViewModel", rr4.l("map data uid: ", str), null, 12);
            aVar.u.b(new jrm(str));
            if (v30Var3 != null) {
                j = v30Var3.a;
            } else {
                j = 0;
            }
            aVar.L6(new tsm(new mcs(j2), str2, j, z));
        }
        return Unit.a;
        chm chmVar = aVar.K;
        chmVar.b.setValue(chmVar, chm.c[0], "");
        y830 y830Var = (y830) aVar.Y.a.get();
        y830Var.getClass();
        y830Var.d.a(new x64(y830Var, "ObservationOnTrailNotificationWorker", true));
        tnt tntVar = aVar.Z;
        this.m = (byte) 2;
        if (tntVar.s(this) != vo6Var) {
            zt9 zt9Var2 = aVar.E1;
            this.m = (byte) 3;
            objD = zt9Var2.D(this);
            if (objD != vo6Var) {
                h40Var = ((dez) objD).getB40.PRESENTATION_TYPE_MAP java.lang.String();
                bf20Var = aVar.U1;
                if (bf20Var != null) {
                    name = null;
                } else {
                    name = null;
                }
                bf20Var2 = aVar.U1;
                if (bf20Var2 != null) {
                    mapSummaryStats = null;
                } else {
                    mapSummaryStats = null;
                }
                t60Var = (t60) aVar.Q1.b.getValue();
                if (t60Var != null) {
                    v30Var2 = new v30(t60Var.f.b);
                } else {
                    v30Var2 = null;
                }
                zBooleanValue = ((Boolean) aVar.T1.b.getValue()).booleanValue();
                r7sVar = aVar.o;
                this.h = h40Var;
                this.i = name;
                this.j = mapSummaryStats;
                this.k = v30Var2;
                this.l = zBooleanValue;
                this.m = (byte) 4;
                if (r7sVar.d(this) != vo6Var) {
                    cckVar = mapSummaryStats;
                    z = zBooleanValue;
                    v30Var3 = v30Var2;
                    pczVar.C.e();
                    ln1.f0(pczVar.k, null, null, new wbz(pczVar, continuation, b2), 3);
                    ofyVar = aVar.W;
                    if (h40Var == null) {
                        aVar.L6(qsm.a);
                    } else {
                        long j3 = h40Var.b;
                        String str3 = h40Var.c;
                        tfj tfjVarA2 = ofyVar.a();
                        StringBuilder sbW2 = rr4.w("saveTrack: map local id: ", f40.b(j3), ", map name: ", name, ", map stats: ");
                        sbW2.append(cckVar);
                        sbW2.append(" trail remote id: ");
                        sbW2.append(v30Var3);
                        sbW2.append(" recordingDefaultName: ");
                        String str4 = this.o;
                        sbW2.append(str4);
                        sbW2.append(" skipReviewFlow: ");
                        sbW2.append(z);
                        tfj.c(tfjVarA2, "NavigatorFragmentViewModel", sbW2.toString(), null, 12);
                        tfj.i(ofyVar.a(), "NavigatorFragmentViewModel", rr4.l("map data uid: ", str3), null, 12);
                        aVar.u.b(new jrm(str3));
                        if (v30Var3 != null) {
                            j = v30Var3.a;
                        } else {
                            j = 0;
                        }
                        aVar.L6(new tsm(new mcs(j3), str4, j, z));
                    }
                    return Unit.a;
                }
            }
        }
        return vo6Var;
    }
}
