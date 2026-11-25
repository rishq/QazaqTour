package defpackage;

import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Fragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z720 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ long j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z720(p330 p330Var, k330 k330Var, long j, Continuation continuation) {
        super(2, continuation);
        this.k = p330Var;
        this.l = k330Var;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                z720 z720Var = new z720((UserStatsV2Fragment) obj2, this.j, continuation);
                z720Var.k = obj;
                return z720Var;
            default:
                return new z720((p330) this.k, (k330) obj2, this.j, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((z720) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c A[PHI: r1
  0x006c: PHI (r1v11 java.lang.String) = (r1v9 java.lang.String), (r1v12 java.lang.String) binds: [B:34:0x007a, B:25:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        s330 s330Var;
        String str;
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                UserStatsV2Fragment userStatsV2Fragment = (UserStatsV2Fragment) obj2;
                to6 to6Var = (to6) this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                long j = this.j;
                if (!z) {
                    hzg.W(obj);
                    sfk sfkVar = userStatsV2Fragment.c;
                    if (sfkVar == null) {
                        Intrinsics.l("mapWorker");
                        throw null;
                    }
                    this.k = to6Var;
                    this.i = true;
                    obj = ln1.K0(sfkVar.D, new nfk(sfkVar, j, null, (byte) 2), this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                b40 b40Var = (b40) obj;
                if (b40Var != null) {
                    prj prjVar = userStatsV2Fragment.b;
                    if (prjVar == null) {
                        Intrinsics.l("mapCardActionHandler");
                        throw null;
                    }
                    prj.f(prjVar, new yrj(b40Var.getRemoteId(), b40Var.getLocalId()), false, 6);
                } else {
                    tfj.h(userStatsV2Fragment.getTelemetry().a(), "UserStatsV2Fragment", d6e.i(j, "Failed to find map with remoteId: "), null, null, null, 28);
                }
                return Unit.a;
            default:
                k330 k330Var = (k330) obj2;
                String str2 = k330Var.b;
                p330 p330Var = (p330) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    p330Var.e.m(null, r330.a);
                    m330 m330Var = p330Var.c;
                    String str3 = k330Var.a;
                    this.i = true;
                    obj = m330Var.h(str3, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                pyi pyiVar = (pyi) obj;
                if (this.j != p330Var.i) {
                    return Unit.a;
                }
                e6x e6xVar = p330Var.e;
                if (pyiVar != null) {
                    if (pyiVar instanceof oyi) {
                        j330 j330Var = (j330) ((oyi) pyiVar).a;
                        boolean z3 = k330Var.c;
                        String str4 = j330Var.b;
                        if (str4 == null) {
                            str4 = j330Var.c;
                            if (str4 != null || StringsKt.T(str4)) {
                                str4 = null;
                            }
                            if (str4 == null) {
                                str = str4;
                            } else if (str2 == null) {
                                str = "";
                            } else {
                                str = str2;
                            }
                        } else {
                            if (StringsKt.T(str4)) {
                                str4 = null;
                            }
                            if (str4 == null) {
                                str4 = j330Var.c;
                                if (str4 != null) {
                                    str4 = null;
                                } else {
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    str = str4;
                                } else if (str2 == null) {
                                    str = "";
                                } else {
                                    str = str2;
                                }
                            } else {
                                str = str4;
                            }
                        }
                        String str5 = j330Var.e;
                        if (str5 == null) {
                            str5 = j330Var.d;
                        } else {
                            if (StringsKt.T(str5)) {
                                str5 = null;
                            }
                            if (str5 == null) {
                                str5 = j330Var.d;
                            }
                        }
                        s330Var = new s330(str, z3, str5, j330Var.g, j330Var.h);
                    } else if (pyiVar instanceof lyi) {
                        s330Var = new s330(str2 == null ? "" : str2, k330Var.c, null, null, null);
                    }
                    e6xVar.m(null, s330Var);
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z720(UserStatsV2Fragment userStatsV2Fragment, long j, Continuation continuation) {
        super(2, continuation);
        this.l = userStatsV2Fragment;
        this.j = j;
    }
}
