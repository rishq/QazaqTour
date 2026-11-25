package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nsn implements Function1 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ Function1 h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ Function2 j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;
    public final /* synthetic */ b4e o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ nsn(ytn ytnVar, Function1 function1, Function1 function2, Function1 function3, Function2 function4, Function1 function5, Function0 function0, Function0 function6, gog gogVar, Function1 function7, Function0 function8, Function1 function9, Function1 function10, Function1 function11, to6 to6Var, e1i e1iVar) {
        this.m = ytnVar;
        this.f = function1;
        this.g = function2;
        this.h = function3;
        this.j = function4;
        this.i = function5;
        this.c = function0;
        this.d = function6;
        this.p = gogVar;
        this.k = function7;
        this.e = function8;
        this.l = function9;
        this.n = function10;
        this.o = function11;
        this.q = to6Var;
        this.r = e1iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r15v15 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Iterator it;
        gog gogVar;
        Object obj2;
        int i;
        boolean z;
        int i2;
        Object obj3;
        Object obj4;
        byte b = this.b;
        byte b2 = 7;
        Function1 function1 = this.l;
        Function1 function2 = this.k;
        Object obj5 = this.r;
        Object obj6 = this.q;
        Object obj7 = this.p;
        b4e b4eVar = this.o;
        b4e b4eVar2 = this.n;
        Object obj8 = this.m;
        int i3 = 3;
        ?? r15 = 1;
        switch (b) {
            case 0:
                final ytn ytnVar = (ytn) obj8;
                gog gogVar2 = (gog) obj7;
                Function1 function3 = (Function1) b4eVar2;
                Function1 function4 = (Function1) b4eVar;
                to6 to6Var = (to6) obj6;
                e1i e1iVar = (e1i) obj5;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                List list = ytnVar.c;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    final utn utnVar = (utn) it2.next();
                    if (utnVar != null) {
                        boolean z2 = utnVar instanceof qtn;
                        l7l l7lVar = l7l.b;
                        if (z2) {
                            zfx.b.getClass();
                            it = it2;
                            gogVar = gogVar2;
                            final byte b3 = 4;
                            o7l o7lVarC = yhv.c(ut3.H0(l7lVar, 0.0f, y29.G, 1), false, new Function1() { // from class: msn
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj9) {
                                    byte b4 = b3;
                                    utn utnVar2 = utnVar;
                                    ytn ytnVar2 = ytnVar;
                                    miv mivVar = (miv) obj9;
                                    switch (b4) {
                                        case 0:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 1:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 2:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 3:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 4:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 5:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 6:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        case 7:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                        default:
                                            mivVar.getClass();
                                            jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                            o7lVarC.getClass();
                            m0i.e(m0iVar, null, null, new gh5(true, 260419796, new sbe(o7lVarC, (qtn) utnVar, (byte) 29)), 3);
                        } else {
                            it = it2;
                            gogVar = gogVar2;
                            boolean z3 = utnVar instanceof ktn;
                            Function1 function5 = this.f;
                            if (z3) {
                                ktn ktnVar = (ktn) utnVar;
                                zfx.b.getClass();
                                final byte b4 = 5;
                                o7l o7lVarC2 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.H, 7), false, new Function1() { // from class: msn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj9) {
                                        byte b5 = b4;
                                        utn utnVar2 = utnVar;
                                        ytn ytnVar2 = ytnVar;
                                        miv mivVar = (miv) obj9;
                                        switch (b5) {
                                            case 0:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 1:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 2:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 3:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 4:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 5:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 6:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 7:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            default:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                });
                                g5m g5mVar = new g5m(function2, (byte) 19);
                                o7lVarC2.getClass();
                                function5.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, 273847839, new kzh(o7lVarC2, (utn) ktnVar, (b4e) g5mVar, (b4e) function5, (byte) 20)), 3);
                            } else if (utnVar instanceof ttn) {
                                zfx.b.getClass();
                                final byte b5 = 6;
                                o7l o7lVarC3 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.G, 7), false, new Function1() { // from class: msn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj9) {
                                        byte b6 = b5;
                                        utn utnVar2 = utnVar;
                                        ytn ytnVar2 = ytnVar;
                                        miv mivVar = (miv) obj9;
                                        switch (b6) {
                                            case 0:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 1:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 2:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 3:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 4:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 5:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 6:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 7:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            default:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                });
                                o7lVarC3.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, 1855633616, new xun(o7lVarC3, ((ttn) utnVar).a, (byte) 0)), 3);
                            } else if (utnVar instanceof rtn) {
                                rtn rtnVar = (rtn) utnVar;
                                zfx.b.getClass();
                                final byte b6 = 7;
                                o7l o7lVarC4 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.I, 7), false, new Function1() { // from class: msn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj9) {
                                        byte b7 = b6;
                                        utn utnVar2 = utnVar;
                                        ytn ytnVar2 = ytnVar;
                                        miv mivVar = (miv) obj9;
                                        switch (b7) {
                                            case 0:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 1:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 2:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 3:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 4:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 5:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 6:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 7:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            default:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                });
                                rtnVar.getClass();
                                function5.getClass();
                                Function1 function6 = this.g;
                                function6.getClass();
                                o7lVarC4.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, -1974334142, new kzh(o7lVarC4, (utn) rtnVar, (b4e) function5, (b4e) function6, (byte) 21)), 3);
                            } else if (utnVar instanceof stn) {
                                stn stnVar = (stn) utnVar;
                                zfx.b.getClass();
                                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.I, 7);
                                final byte b7 = 8;
                                o7l o7lVarC5 = yhv.c(o7lVarJ0, true, new Function1() { // from class: msn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj9) {
                                        byte b8 = b7;
                                        utn utnVar2 = utnVar;
                                        ytn ytnVar2 = ytnVar;
                                        miv mivVar = (miv) obj9;
                                        switch (b8) {
                                            case 0:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 1:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 2:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 3:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 4:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 5:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 6:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 7:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            default:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                });
                                k6k k6kVar = new k6k(this.e, (byte) 16);
                                g5m g5mVar2 = new g5m(function1, (byte) 20);
                                g5m g5mVar3 = new g5m(function3, (byte) 21);
                                stnVar.getClass();
                                o7lVarC5.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, -472462219, new lb((Object) o7lVarC5, (Object) stnVar, (Function1) g5mVar3, (Object) g5mVar2, (Object) k6kVar, HttpConstants.CR)), 3);
                            } else if (utnVar instanceof itn) {
                                itn itnVar = (itn) utnVar;
                                lsn lsnVar = new lsn(function4, to6Var, e1iVar);
                                final byte b8 = 0;
                                o7l o7lVarC6 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.I, 7), false, new Function1() { // from class: msn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj9) {
                                        byte b9 = b8;
                                        utn utnVar2 = utnVar;
                                        ytn ytnVar2 = ytnVar;
                                        miv mivVar = (miv) obj9;
                                        switch (b9) {
                                            case 0:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 1:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 2:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 3:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 4:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 5:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 6:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            case 7:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                            default:
                                                mivVar.getClass();
                                                jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                });
                                o7lVarC6.getClass();
                                m0i.e(m0iVar, null, null, new gh5(true, 1391615995, new ggm(o7lVarC6, itnVar, lsnVar, (byte) 2)), 3);
                            } else {
                                if (utnVar instanceof ltn) {
                                    ltn ltnVar = (ltn) utnVar;
                                    zfx.b.getClass();
                                    final byte b9 = 1;
                                    o7l o7lVarC7 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.I, 7), false, new Function1() { // from class: msn
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj9) {
                                            byte b10 = b9;
                                            utn utnVar2 = utnVar;
                                            ytn ytnVar2 = ytnVar;
                                            miv mivVar = (miv) obj9;
                                            switch (b10) {
                                                case 0:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 1:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 2:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 3:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 4:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 5:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 6:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 7:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                default:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                    Function1 function7 = this.h;
                                    function7.getClass();
                                    Function2 function8 = this.j;
                                    function8.getClass();
                                    Function1 function9 = this.i;
                                    function9.getClass();
                                    o7lVarC7.getClass();
                                    m0i.e(m0iVar, null, null, new gh5(true, 152375463, new lb((Object) o7lVarC7, (Object) ltnVar, function7, (Object) function8, (Object) function9, (byte) 12)), 3);
                                } else if (utnVar instanceof ptn) {
                                    ptn ptnVar = (ptn) utnVar;
                                    zfx.b.getClass();
                                    final byte b10 = 2;
                                    o7l o7lVarC8 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.I, 7), false, new Function1() { // from class: msn
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj9) {
                                            byte b11 = b10;
                                            utn utnVar2 = utnVar;
                                            ytn ytnVar2 = ytnVar;
                                            miv mivVar = (miv) obj9;
                                            switch (b11) {
                                                case 0:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 1:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 2:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 3:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 4:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 5:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 6:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 7:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                default:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                    Function0 function0 = this.c;
                                    function0.getClass();
                                    Function0 function10 = this.d;
                                    function10.getClass();
                                    o7lVarC8.getClass();
                                    m0i.e(m0iVar, null, null, new gh5(true, -1525925193, new kzh(o7lVarC8, (utn) ptnVar, (b4e) function0, (b4e) function10, (byte) 12)), 3);
                                } else if (utnVar instanceof jtn) {
                                    float fA = gogVar.a();
                                    zfx.b.getClass();
                                    final byte b11 = 3;
                                    o7l o7lVarC9 = yhv.c(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, fA + y29.I, 7), false, new Function1() { // from class: msn
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj9) {
                                            byte b12 = b11;
                                            utn utnVar2 = utnVar;
                                            ytn ytnVar2 = ytnVar;
                                            miv mivVar = (miv) obj9;
                                            switch (b12) {
                                                case 0:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 1:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 2:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 3:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 4:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 5:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 6:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                case 7:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                                default:
                                                    mivVar.getClass();
                                                    jiv.f(mivVar, new ez4(ytnVar2.c.indexOf(utnVar2)));
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    });
                                    o7lVarC9.getClass();
                                    m0i.e(m0iVar, null, null, new gh5(true, -1898185543, new vr(o7lVarC9, (jtn) utnVar, (byte) 17)), 3);
                                }
                                arrayList.add(Unit.a);
                                it2 = it;
                                gogVar2 = gogVar;
                            }
                        }
                        arrayList.add(Unit.a);
                        it2 = it;
                        gogVar2 = gogVar;
                    }
                    k530.a();
                    return null;
                }
                if (ytnVar.d != null) {
                    m0i.e(m0iVar, null, null, dl5.g, 3);
                }
                return Unit.a;
            default:
                foq foqVar = (foq) obj8;
                Function0 function11 = (Function0) b4eVar2;
                Function0 function12 = (Function0) b4eVar;
                Function0 function13 = (Function0) obj7;
                Function0 function14 = (Function0) obj6;
                Function0 function15 = (Function0) obj5;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                if (foqVar != null) {
                    if (foqVar instanceof eoq) {
                        tfg tfgVar = ((eoq) foqVar).a;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                        Iterator it3 = tfgVar.b.iterator();
                        while (it3.hasNext()) {
                            qnq qnqVar = (qnq) it3.next();
                            if (qnqVar != null) {
                                if (qnqVar instanceof lnq) {
                                    lnq lnqVar = (lnq) qnqVar;
                                    Function0 function16 = this.d;
                                    function16.getClass();
                                    Function0 function17 = this.e;
                                    function17.getClass();
                                    function11.getClass();
                                    if (lnqVar instanceof jnq) {
                                        m0i.i(m0iVar2, null, new gh5(r15, -1168111003, new nb(lnqVar, function16, function17, b2)), i3);
                                    } else if (lnqVar instanceof knq) {
                                        m0i.e(m0iVar2, null, null, new gh5(r15, -200947608, new kzh(lnqVar, function11, function16, function17, HttpConstants.CR)), i3);
                                    } else {
                                        k530.a();
                                    }
                                } else {
                                    boolean z4 = qnqVar instanceof onq;
                                    l7l l7lVar2 = l7l.b;
                                    if (z4) {
                                        m0i.e(m0iVar2, null, null, new gh5(r15, 1075897836, new x9w((onq) qnqVar, l7lVar2, (byte) 2)), i3);
                                    } else if (qnqVar instanceof inq) {
                                        inq inqVar = (inq) qnqVar;
                                        function12.getClass();
                                        function13.getClass();
                                        Function1 function18 = this.f;
                                        function18.getClass();
                                        mmq mmqVar = inqVar.c;
                                        if ((mmqVar != null ? mmqVar.a : null) != null) {
                                            m0i.e(m0iVar2, null, null, new gh5(r15, -631985185, new lb((Object) inqVar, (Object) l7lVar2, (Object) function12, (Object) function13, (Object) function18, (byte) 3)), i3);
                                        }
                                    } else if (qnqVar instanceof mnq) {
                                        mnq mnqVar = (mnq) qnqVar;
                                        fnq fnqVar = new fnq(function2, foqVar, (byte) 0);
                                        function14.getClass();
                                        if (mnqVar.b != null) {
                                            m0i.e(m0iVar2, null, null, new gh5(r15, -939847616, new kzh(mnqVar, function14, l7lVar2, fnqVar)), i3);
                                        }
                                    } else {
                                        boolean z5 = qnqVar instanceof nnq;
                                        Function1 function19 = this.g;
                                        if (z5) {
                                            vws vwsVarB = ((nnq) qnqVar).b();
                                            fnq fnqVar2 = new fnq(function1, foqVar, r15);
                                            ais aisVar = new ais((byte) 9);
                                            ais aisVar2 = new ais(HttpConstants.CR);
                                            lws lwsVar = new lws((byte) 2);
                                            ais aisVar3 = new ais((byte) 15);
                                            List list2 = vwsVarB.g;
                                            function15.getClass();
                                            function19.getClass();
                                            if (!list2.isEmpty()) {
                                                if (vwsVarB.c) {
                                                    obj4 = null;
                                                    m0i.e(m0iVar2, null, null, wv7.g, 3);
                                                } else {
                                                    obj4 = null;
                                                }
                                                m0i.e(m0iVar2, obj4, obj4, new gh5(true, -2077813948, new ggm(vwsVarB, lwsVar, fnqVar2, (byte) 15)), 2);
                                                m0iVar2.f(list2.size(), new z5(new lus((byte) 1), list2, (byte) 29), new dlp(list2, (byte) 6), new gh5(true, 2039820996, new mws(list2, vwsVarB, function19, aisVar, aisVar2, aisVar3, (byte) 0)));
                                                if (vwsVarB.d instanceof pws) {
                                                    m0i.e(m0iVar2, null, null, new gh5(true, -538421929, new xun(vwsVarB, function15, HttpConstants.CR)), 3);
                                                }
                                            }
                                        } else {
                                            it3 = it3;
                                            function14 = function14;
                                            if (qnqVar instanceof pnq) {
                                                pnq pnqVar = (pnq) qnqVar;
                                                pnqVar.getClass();
                                                Function1 function20 = this.h;
                                                function20.getClass();
                                                Function1 function21 = this.i;
                                                function21.getClass();
                                                Function2 function22 = this.j;
                                                function22.getClass();
                                                function19.getClass();
                                                List listF0 = pnqVar.a;
                                                if (!listF0.isEmpty()) {
                                                    if (pnqVar.c) {
                                                        i2 = 3;
                                                        obj3 = null;
                                                        m0i.e(m0iVar2, null, null, uf30.d, 3);
                                                    } else {
                                                        i2 = 3;
                                                        obj3 = null;
                                                    }
                                                    m0i.e(m0iVar2, obj3, obj3, uf30.e, i2);
                                                    m0i.e(m0iVar2, obj3, obj3, uf30.f, i2);
                                                    if (!pnqVar.b) {
                                                        listF0 = CollectionsKt.F0(5, listF0);
                                                    }
                                                    m0iVar2.f(listF0.size(), null, new dlp(listF0, (byte) 15), new gh5(true, 802480018, new f64(listF0, function21, function22, function19, (byte) 5)));
                                                    m0i.e(m0iVar2, null, null, new gh5(true, 2077307200, new x9w(pnqVar, function20, (byte) 14)), 3);
                                                    m0i.e(m0iVar2, null, null, uf30.g, 3);
                                                }
                                            }
                                        }
                                        arrayList2.add(Unit.a);
                                        it3 = it3;
                                        function14 = function14;
                                        i3 = 3;
                                        b2 = 7;
                                        r15 = 1;
                                    }
                                }
                                it3 = it3;
                                function14 = function14;
                                arrayList2.add(Unit.a);
                                it3 = it3;
                                function14 = function14;
                                i3 = 3;
                                b2 = 7;
                                r15 = 1;
                            }
                            k530.a();
                        }
                        i = i3;
                        z = r15;
                        obj2 = null;
                    } else if (foqVar instanceof doq) {
                        obj2 = null;
                        i = 3;
                        m0i.e(m0iVar2, null, null, eg4.d, 3);
                        z = 1;
                    } else {
                        obj2 = null;
                        i = 3;
                        if (foqVar instanceof coq) {
                            Function0 function23 = this.c;
                            function23.getClass();
                            z = 1;
                            m0i.e(m0iVar2, null, null, new gh5(true, -974695684, new kn(function23, (byte) 8)), 3);
                        }
                        k530.a();
                    }
                    m0i.e(m0iVar2, obj2, obj2, new gh5(z, -784294688, new ti5((byte) 29)), i);
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }

    public /* synthetic */ nsn(foq foqVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function0 function7, Function0 function8, Function1 function9, Function1 function10, Function1 function11, Function2 function12, Function1 function13, Function1 function14) {
        this.m = foqVar;
        this.c = function0;
        this.d = function1;
        this.e = function2;
        this.n = function3;
        this.o = function4;
        this.p = function5;
        this.f = function6;
        this.q = function7;
        this.r = function8;
        this.g = function9;
        this.h = function10;
        this.i = function11;
        this.j = function12;
        this.k = function13;
        this.l = function14;
    }
}
