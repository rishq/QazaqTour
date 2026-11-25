package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.alltrails.model.MapIdentifier;
import io.ktor.sse.ServerSentEventKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ux1 extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux1(Object obj, Continuation continuation, byte b) {
        super(5, continuation);
        this.h = b;
        this.m = obj;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.h;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                ux1 ux1Var = new ux1((ky1) obj6, (Continuation) obj5, (byte) 0);
                ux1Var.i = (Pair) obj;
                ux1Var.k = (Bitmap) obj2;
                ux1Var.l = (Bitmap) obj3;
                ux1Var.j = (Pair) obj4;
                return ux1Var.invokeSuspend(Unit.a);
            default:
                ux1 ux1Var2 = new ux1((wkm) obj6, (Continuation) obj5, (byte) 1);
                ux1Var2.i = (b40) obj;
                ux1Var2.j = (ukm) obj2;
                ux1Var2.k = (a4u) obj3;
                ux1Var2.l = (tnm) obj4;
                return ux1Var2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0135  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x014c  */
    /* JADX WARN: Code duplicated, block: B:78:0x014e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:82:0x016b  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b  */
    /* JADX WARN: Code duplicated, block: B:86:0x017f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0189  */
    /* JADX WARN: Code duplicated, block: B:89:0x018d  */
    /* JADX WARN: Code duplicated, block: B:90:0x019b  */
    /* JADX WARN: Code duplicated, block: B:91:0x019f  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a4  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object ffvVar;
        ifv gfvVar;
        String string;
        List list;
        boolean z;
        ifv ifvVarC;
        tkm tkmVar;
        t60 t60Var;
        switch (this.h) {
            case 0:
                Pair pair = (Pair) this.i;
                Bitmap bitmap = (Bitmap) this.k;
                Bitmap bitmap2 = (Bitmap) this.l;
                Pair pair2 = (Pair) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                t4x t4xVar = ky1.P;
                Set setA0 = w52.a0(new Object[]{pair, bitmap, bitmap2, pair2});
                if (!(setA0 instanceof Collection) || !setA0.isEmpty()) {
                    Iterator it = setA0.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            return null;
                        }
                    }
                }
                y.e("ArFinderSceneViewModel", "MergeImages - All images captured, preparing to merge " + pair + ServerSentEventKt.SPACE + bitmap + ServerSentEventKt.SPACE + bitmap2 + ServerSentEventKt.SPACE + pair2);
                return new gqh(bitmap, (Bitmap) pair.b, bitmap2, (Bitmap) pair2.b, (oph) pair2.c, ((Number) pair.c).intValue());
            default:
                wkm wkmVar = (wkm) this.m;
                Context context = wkmVar.b;
                n030 n030Var = wkmVar.c;
                b40 b40Var = (b40) this.i;
                ukm ukmVar = (ukm) this.j;
                a4u a4uVar = (a4u) this.k;
                tnm tnmVar = (tnm) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z2 = ukmVar instanceof tkm;
                boolean z3 = z2 && Intrinsics.f(((tkm) ukmVar).c, Boolean.TRUE);
                List list2 = wkm.j;
                y3u y3uVar = a4uVar instanceof y3u ? (y3u) a4uVar : null;
                if (y3uVar == null) {
                    gfvVar = null;
                    if (gfvVar == null) {
                        if (n030Var.k() == vok.Metric) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z2 && (t60Var = (tkmVar = (tkm) ukmVar).a) != null && b40Var != null && !b40Var.isRecording()) {
                            ifvVarC = wkmVar.b(t60Var, b40Var, z, Intrinsics.f(tkmVar.c, Boolean.TRUE));
                        } else if (z2) {
                            ifvVarC = wkmVar.c(b40Var, ((tkm) ukmVar).b, z);
                        } else {
                            ifvVarC = null;
                        }
                        gfvVar = ifvVarC;
                    }
                    if (gfvVar == null) {
                        ffvVar = null;
                    } else {
                        if (Intrinsics.f(tnmVar, rnm.b)) {
                            return gfvVar;
                        }
                        if (tnmVar instanceof snm) {
                            snm snmVar = (snm) tnmVar;
                            ffvVar = null;
                            string = snmVar.b.a(context, null).toString();
                            list = snmVar.c;
                            string.getClass();
                            list.getClass();
                            if (gfvVar instanceof hfv) {
                                hfv hfvVar = (hfv) gfvVar;
                                boolean z4 = hfvVar.d;
                                y60 y60Var = hfvVar.e;
                                y60Var.getClass();
                                ffvVar = new hfv(string, list, z4, y60Var);
                            } else if (gfvVar instanceof ffv) {
                                ffvVar = new ffv(string, list, ((ffv) gfvVar).d);
                            } else {
                                if (gfvVar instanceof gfv) {
                                    MapIdentifier mapIdentifier = ((gfv) gfvVar).d;
                                    mapIdentifier.getClass();
                                    return new gfv(string, list, mapIdentifier);
                                }
                                k530.a();
                            }
                        } else {
                            ffvVar = null;
                            k530.a();
                        }
                    }
                } else {
                    b40 b40Var2 = y3uVar.b;
                    boolean z5 = n030Var.k() == vok.Metric;
                    d3u d3uVar = y3uVar.a;
                    if (d3uVar != null) {
                        if (d3uVar instanceof c3u) {
                            gfvVar = wkmVar.b(y3uVar.c, b40Var2, z5, z3);
                            if (gfvVar == null) {
                                String name = b40Var2.getName();
                                if (name == null) {
                                    name = "";
                                }
                                gfvVar = wkmVar.c(b40Var2, name, z5);
                            }
                        } else {
                            if (d3uVar instanceof b3u) {
                                String name2 = b40Var2.getName();
                                if (name2 == null) {
                                    name2 = "";
                                }
                                gfvVar = wkmVar.c(b40Var2, name2, z5);
                            } else if (d3uVar instanceof z2u) {
                                u3u u3uVar = y3uVar.e;
                                if (u3uVar != null) {
                                    String name3 = b40Var2.getName();
                                    if (name3 == null) {
                                        name3 = "";
                                    }
                                    double d = u3uVar.b;
                                    double d2 = u3uVar.c;
                                    MapIdentifier mapIdentifier2 = j0k.toMapIdentifier(b40Var2);
                                    ggg gggVar = ggg.a;
                                    q3l q3lVar = q3l.a;
                                    cc10 cc10Var = z5 ? q3lVar : gggVar;
                                    n030Var = n030Var;
                                    Resources resources = context.getResources();
                                    resources.getClass();
                                    ukmVar = ukmVar;
                                    f5x f5xVar = new f5x(null, cc10Var.f(resources, d, bc10.SINGLE_PLACE));
                                    cc10 cc10Var2 = z5 ? q3lVar : gggVar;
                                    Resources resources2 = context.getResources();
                                    resources2.getClass();
                                    f5x f5xVar2 = new f5x(null, cc10Var2.g(resources2, d2, bc10.WHOLE_NUMBER));
                                    wu9.c.getClass();
                                    gfvVar = new gfv(name3, wkm.a(f5xVar, f5xVar2, null, new h5x(new wu9(0L))), mapIdentifier2);
                                } else {
                                    gfvVar = null;
                                }
                            } else if (d3uVar instanceof a3u) {
                                gfvVar = null;
                            }
                            if (gfvVar == null) {
                                if (n030Var.k() == vok.Metric) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z2) {
                                    if (z2) {
                                        ifvVarC = wkmVar.c(b40Var, ((tkm) ukmVar).b, z);
                                    } else {
                                        ifvVarC = null;
                                    }
                                } else if (z2) {
                                    ifvVarC = wkmVar.c(b40Var, ((tkm) ukmVar).b, z);
                                } else {
                                    ifvVarC = null;
                                }
                                gfvVar = ifvVarC;
                            }
                            if (gfvVar == null) {
                                ffvVar = null;
                            } else {
                                if (Intrinsics.f(tnmVar, rnm.b)) {
                                    return gfvVar;
                                }
                                if (tnmVar instanceof snm) {
                                    snm snmVar2 = (snm) tnmVar;
                                    ffvVar = null;
                                    string = snmVar2.b.a(context, null).toString();
                                    list = snmVar2.c;
                                    string.getClass();
                                    list.getClass();
                                    if (gfvVar instanceof hfv) {
                                        hfv hfvVar2 = (hfv) gfvVar;
                                        boolean z6 = hfvVar2.d;
                                        y60 y60Var2 = hfvVar2.e;
                                        y60Var2.getClass();
                                        ffvVar = new hfv(string, list, z6, y60Var2);
                                    } else if (gfvVar instanceof ffv) {
                                        ffvVar = new ffv(string, list, ((ffv) gfvVar).d);
                                    } else {
                                        if (gfvVar instanceof gfv) {
                                            MapIdentifier mapIdentifier3 = ((gfv) gfvVar).d;
                                            mapIdentifier3.getClass();
                                            return new gfv(string, list, mapIdentifier3);
                                        }
                                        k530.a();
                                    }
                                } else {
                                    ffvVar = null;
                                    k530.a();
                                }
                            }
                        }
                        n030Var = n030Var;
                        ukmVar = ukmVar;
                        if (gfvVar == null) {
                            if (n030Var.k() == vok.Metric) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z2) {
                                if (z2) {
                                    ifvVarC = wkmVar.c(b40Var, ((tkm) ukmVar).b, z);
                                } else {
                                    ifvVarC = null;
                                }
                            } else if (z2) {
                                ifvVarC = wkmVar.c(b40Var, ((tkm) ukmVar).b, z);
                            } else {
                                ifvVarC = null;
                            }
                            gfvVar = ifvVarC;
                        }
                        if (gfvVar == null) {
                            ffvVar = null;
                        } else {
                            if (Intrinsics.f(tnmVar, rnm.b)) {
                                return gfvVar;
                            }
                            if (tnmVar instanceof snm) {
                                snm snmVar3 = (snm) tnmVar;
                                ffvVar = null;
                                string = snmVar3.b.a(context, null).toString();
                                list = snmVar3.c;
                                string.getClass();
                                list.getClass();
                                if (gfvVar instanceof hfv) {
                                    hfv hfvVar3 = (hfv) gfvVar;
                                    boolean z7 = hfvVar3.d;
                                    y60 y60Var3 = hfvVar3.e;
                                    y60Var3.getClass();
                                    ffvVar = new hfv(string, list, z7, y60Var3);
                                } else if (gfvVar instanceof ffv) {
                                    ffvVar = new ffv(string, list, ((ffv) gfvVar).d);
                                } else {
                                    if (gfvVar instanceof gfv) {
                                        MapIdentifier mapIdentifier4 = ((gfv) gfvVar).d;
                                        mapIdentifier4.getClass();
                                        return new gfv(string, list, mapIdentifier4);
                                    }
                                    k530.a();
                                }
                            } else {
                                ffvVar = null;
                                k530.a();
                            }
                        }
                    }
                    ffvVar = null;
                    k530.a();
                }
                return ffvVar;
        }
    }
}
