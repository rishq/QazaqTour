package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.model.filter.Filter;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vzf extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final m3v d;
    public final z3s e;
    public final x1v f;
    public final qdf g;
    public final z13 h;
    public final y45 i;
    public final i3v j;
    public final io6 k;
    public final v7b l;
    public final ofy m;
    public final vi n;
    public final caz o;

    public vzf(m3v m3vVar, z3s z3sVar, x1v x1vVar, qdf qdfVar, z13 z13Var, y45 y45Var, i3v i3vVar, io6 io6Var, v7b v7bVar, ofy ofyVar, vi viVar) {
        z3sVar.getClass();
        z13Var.getClass();
        y45Var.getClass();
        i3vVar.getClass();
        io6Var.getClass();
        v7bVar.getClass();
        ofyVar.getClass();
        this.c = new dl20(null, 3);
        this.d = m3vVar;
        this.e = z3sVar;
        this.f = x1vVar;
        this.g = qdfVar;
        this.h = z13Var;
        this.i = y45Var;
        this.j = i3vVar;
        this.k = io6Var;
        this.l = v7bVar;
        this.m = ofyVar;
        this.n = viVar;
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u, evg.u};
        dazVar.getClass();
        this.o = daz.b("HomepageSearchViewModel", nfyVarArr);
    }

    public static void F6(vzf vzfVar, String str, j7v j7vVar, int i, es0 es0Var, List list, int i2) {
        boolean z = (i2 & 16) == 0;
        List list2 = (i2 & 32) != 0 ? y9a.b : list;
        vzfVar.getClass();
        str.getClass();
        es0Var.getClass();
        list2.getClass();
        y3v y3vVarB = j7vVar.b();
        i3v i3vVar = vzfVar.j;
        boolean zA0 = zti.a0(y3vVarB);
        uf3 uf3Var = i3vVar.c;
        if (!zA0) {
            uf3Var.b = false;
        } else if (!uf3Var.b) {
            uf3Var.b = true;
            ((i3v) uf3Var.c).a.f(ykb.SearchSelectionToResults);
        }
        ln1.f0(a930.G(vzfVar), null, null, new uzf(y3vVarB, vzfVar, str, j7vVar, i, es0Var, z, list2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final Object B6(String str, yob yobVar, boolean z, String str2, int i, es0 es0Var, boolean z2, List list, yk6 yk6Var) throws Exception {
        szf szfVar;
        String objectId;
        String str3;
        Integer num;
        Long b;
        y3v y3vVarA;
        String str4;
        boolean z3;
        boolean z4;
        List list2;
        String str5;
        es0 es0Var2;
        y60 y60VarA;
        x60 x60VarE;
        ks0 ks0Var;
        yob yobVar2 = yobVar;
        int i2 = i;
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        if (yk6Var instanceof szf) {
            szfVar = (szf) yk6Var;
            int i3 = szfVar.t;
            if ((i3 & Level.ALL_INT) != 0) {
                szfVar.t = i3 - Level.ALL_INT;
            } else {
                szfVar = new szf(this, yk6Var);
            }
        } else {
            szfVar = new szf(this, yk6Var);
        }
        szf szfVar2 = szfVar;
        Object obj = szfVar2.r;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = szfVar2.t;
        Continuation continuation = null;
        if (i4 == 0) {
            hzg.W(obj);
            ysb ysbVar = yobVar2.d;
            yob.b bVar = yobVar2.j;
            veb vebVar = yobVar2.e;
            if (ysbVar == null || (y60VarA = ysbVar.a()) == null || (x60VarE = y60VarA.e()) == null || (objectId = x60VarE.a()) == null) {
                objectId = vebVar != null ? vebVar.getObjectId() : null;
                if (objectId == null) {
                    objectId = yobVar2.getObjectId();
                }
            }
            str3 = objectId;
            int i5 = rzf.a[yobVar2.b.ordinal()];
            byte b2 = 29;
            v7b v7bVar = this.l;
            switch (i5) {
                case 1:
                    ysb ysbVar2 = yobVar2.d;
                    if (ysbVar2 == null) {
                        return Unit.a;
                    }
                    this.h.G(ysbVar2.a());
                    break;
                case 2:
                    v7bVar.a(uh0.SearchResultClicked);
                    if (vebVar != null) {
                        Long l = vebVar.a;
                        cpb cpbVar = vebVar.h;
                        if (l != null && cpbVar != null) {
                            long jLongValue = l.longValue();
                            String str6 = vebVar.b;
                            double d = vebVar.e;
                            kqq kqqVar = lqq.Companion;
                            String subType = cpbVar.getSubType();
                            kqqVar.getClass();
                            nzf nzfVar = new nzf(d, jLongValue, kqq.a(subType), str6);
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(nzfVar);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, nzfVar, continuation, b2), 3);
                        }
                    }
                    break;
                case 3:
                    v7bVar.a(uh0.SearchResultClicked);
                    if (vebVar != null) {
                        hzf hzfVar = new hzf(new od(vebVar));
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(hzfVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, hzfVar, continuation, b2), 3);
                    }
                    break;
                case 4:
                    v7bVar.a(uh0.SearchResultClicked);
                    if (vebVar != null) {
                        Long l2 = vebVar.a;
                        Object hzfVar2 = (l2 == null || (num = vebVar.n) == null || num.intValue() < 2) ? new hzf(new od(vebVar)) : new mzf(l2.longValue());
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(hzfVar2);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, hzfVar2, continuation, b2), 3);
                    }
                    break;
                case 5:
                    Filter filter = yobVar2.g;
                    if (filter != null) {
                        jzf jzfVar = new jzf(filter);
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(jzfVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, jzfVar, continuation, b2), 3);
                    }
                    break;
                case 6:
                    yob.c cVar = yobVar2.x;
                    if (cVar != null) {
                        String c = cVar.getC();
                        ozf ozfVar = new ozf(c != null ? c : "");
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(ozfVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, ozfVar, continuation, b2), 3);
                    }
                    break;
                case 7:
                    yob.a aVar = yobVar2.y;
                    String c2 = aVar != null ? aVar.getC() : null;
                    C6(c2 != null ? c2 : "");
                    break;
                case 8:
                    if (bVar != null && (b = bVar.getB()) != null) {
                        D6(b.longValue(), bVar.getF(), null, new Integer(i2));
                    }
                    break;
                case 9:
                    cj0 cj0Var = cj0.Search;
                    cj0Var.getClass();
                    this.g.a.b(new v9f(null, cj0Var, 5));
                    if (yobVar2.h == cpb.GUIDES) {
                        lzf lzfVar = lzf.a;
                        if (qxaVar != null) {
                            ((p8b) qxaVar).b(lzfVar);
                        }
                        ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, lzfVar, continuation, b2), 3);
                    }
                    break;
                case 10:
                    v7bVar.a(uh0.SearchResultClicked);
                    hzf hzfVar3 = new hzf(new qd(yobVar2.a));
                    if (qxaVar != null) {
                        ((p8b) qxaVar).b(hzfVar3);
                    }
                    ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, hzfVar3, continuation, b2), 3);
                    break;
                default:
                    k530.a();
                    return null;
            }
            y3vVarA = this.i.a(yobVar2);
            tzf tzfVar = new tzf(this, y3vVarA, continuation, (byte) 0);
            szfVar2.h = str;
            szfVar2.i = yobVar2;
            str4 = str2;
            szfVar2.j = str4;
            szfVar2.k = es0Var;
            szfVar2.l = list;
            szfVar2.m = str3;
            szfVar2.n = y3vVarA;
            z3 = z;
            szfVar2.o = z3;
            szfVar2.q = i2;
            z4 = z2;
            szfVar2.p = z4;
            szfVar2.t = 1;
            if (ln1.K0(this.k, tzfVar, szfVar2) == vo6Var) {
                return vo6Var;
            }
            list2 = list;
            str5 = str;
            es0Var2 = es0Var;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z5 = szfVar2.p;
            int i6 = szfVar2.q;
            boolean z6 = szfVar2.o;
            y3vVarA = szfVar2.n;
            String str7 = szfVar2.m;
            List list3 = szfVar2.l;
            es0Var2 = szfVar2.k;
            String str8 = szfVar2.j;
            yob yobVar3 = szfVar2.i;
            str5 = szfVar2.h;
            hzg.W(obj);
            str3 = str7;
            list2 = list3;
            yobVar2 = yobVar3;
            z4 = z5;
            i2 = i6;
            str4 = str8;
            z3 = z6;
        }
        lwi.d0(y3vVarA.getName(), y3vVarA.a(), z3);
        dpb dpbVar = yobVar2.b;
        dpb dpbVar2 = dpb.NLS_QUERY;
        if (dpbVar == dpbVar2 && z3) {
            ks0Var = ks0.RecentNls;
        } else if (dpbVar == dpbVar2 && z4) {
            ks0Var = ks0.SuggestedPrompt;
        } else if (dpbVar == dpbVar2) {
            ks0Var = ks0.NlsOpenQuery;
        } else if (str4 != null) {
            ks0Var = ks0.Recommendation;
        } else {
            ks0Var = z3 ? ks0.Recent : ks0.SearchSuggestion;
        }
        this.f.b(str5, es0Var2, ks0Var, i2, yobVar2, str3, list2, str4);
        return Unit.a;
    }

    public final void C6(String str) {
        izf izfVar = new izf(str);
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(izfVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) izfVar, (Continuation) null, (byte) 29), 3);
    }

    public final void D6(long j, String str, Integer num, Integer num2) {
        this.g.b(j, ej0.Search, num, num2);
        kzf kzfVar = new kzf(j, str);
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(kzfVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) kzfVar, (Continuation) null, (byte) 29), 3);
    }

    public final void E6(es0 es0Var) {
        es0Var.getClass();
        this.f.a(es0Var);
        this.l.a(uh0.SearchResultClicked);
        uf3 uf3Var = this.j.c;
        if (!uf3Var.b) {
            uf3Var.b = true;
            ((i3v) uf3Var.c).a.f(ykb.SearchSelectionToResults);
        }
        hzf hzfVar = new hzf(pd.a);
        dl20 dl20Var = this.c;
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(hzfVar);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) hzfVar, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
