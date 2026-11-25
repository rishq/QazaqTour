package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.recordings.TrailDetailsRecordingListFragment;
import com.qazaqtour.model.MapIdentifier;
import com.google.gson.Gson;
import com.userleap.internal.data.ReplayRequest;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s1z extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1z(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new s1z((ozq) this.i, (t1z) obj3, (List) obj2, continuation, (byte) 0);
            case 1:
                return new s1z((sez) this.i, (d7s) obj3, (Boolean) obj2, continuation, (byte) 1);
            case 2:
                return new s1z((snz) this.i, (ycd) obj3, (e1s) obj2, continuation, (byte) 2);
            case 3:
                s1z s1zVar = new s1z(continuation, (w7f) obj3, (TrailDetailsRecordingListFragment) obj2);
                s1zVar.i = obj;
                return s1zVar;
            case 4:
                s1z s1zVar2 = new s1z((Function1) obj3, (uhl) obj2, continuation, (byte) 4);
                s1zVar2.i = obj;
                return s1zVar2;
            case 5:
                s1z s1zVar3 = new s1z((rb00) obj3, (MapIdentifier) obj2, continuation, (byte) 5);
                s1zVar3.i = obj;
                return s1zVar3;
            case 6:
                return new s1z((sd00) this.i, (pd00) obj3, (v30) obj2, continuation, (byte) 6);
            case 7:
                s1z s1zVar4 = new s1z((r110) obj3, (t110) obj2, continuation, (byte) 7);
                s1zVar4.i = obj;
                return s1zVar4;
            case 8:
                s1z s1zVar5 = new s1z((r110) obj3, (w7s) obj2, continuation, (byte) 8);
                s1zVar5.i = obj;
                return s1zVar5;
            case 9:
                s1z s1zVar6 = new s1z((ue3) obj3, (e710) obj2, continuation, (byte) 9);
                s1zVar6.i = obj;
                return s1zVar6;
            case 10:
                s1z s1zVar7 = new s1z((ai10) obj3, (wi20) obj2, continuation, (byte) 10);
                s1zVar7.i = obj;
                return s1zVar7;
            case 11:
                return new s1z((ci9) this.i, (Function1) obj3, (j120) obj2, continuation, (byte) 11);
            case 12:
                return new s1z((cm30) this.i, (File) obj3, (am30) obj2, continuation, (byte) 12);
            default:
                return new s1z((cm30) this.i, (File) obj3, (ReplayRequest) obj2, continuation, HttpConstants.CR);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((s1z) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((s1z) create((fvg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((s1z) create((nsy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((s1z) create((i110) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((s1z) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((s1z) create((ng20) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((s1z) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x026a  */
    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:174:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:181:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:230:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:351:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        s110 s110Var;
        ei9 ei9Var;
        Iterable iterable;
        e6x e6xVar;
        t110 t110Var;
        int i;
        Object obj2;
        Object obj3;
        h210 h210Var;
        y110 y110VarA;
        f210 f210Var;
        k03 k03Var;
        tfg tfgVarH;
        g210 g210VarA;
        e6x e6xVar2;
        Object obj4;
        azt aztVar;
        int i2;
        Object value;
        p0u p0uVar;
        Long l;
        String strR;
        ArrayList arrayList;
        int length;
        am30 am30Var;
        byte b = 4;
        byte b2 = 9;
        byte b3 = 3;
        byte b4 = 2;
        boolean z = true;
        am30 am30Var2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        int i3 = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ozq ozqVar = (ozq) this.i;
                t1z t1zVar = (t1z) this.j;
                ozqVar.getClass();
                t1zVar.getClass();
                if (!ozqVar.a.contains(t1zVar.getName())) {
                    ozqVar.f(t1zVar, CollectionsKt.b0((List) this.k, ",", null, null, new fmy((byte) 11), 30), kzq.Apply);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                qom qomVar = ((sez) this.i).f;
                d7s d7sVar = (d7s) this.j;
                ((pom) qomVar).a.a(new v30(d7sVar.b));
                y.e("TrackRecorderWatcher", "onRecorderContentUpdate - newMap " + ((Boolean) this.k) + ", recorderContent " + d7sVar);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                snz snzVar = (snz) this.i;
                bps bpsVar = snzVar.u;
                ycd ycdVar = (ycd) this.j;
                e1s e1sVar = (e1s) this.k;
                ybp ybpVar = snzVar.e;
                long j = snzVar.k;
                ycd ycdVarH = ybpVar.h(j);
                vhi vhiVar = snzVar.g;
                lc8 lc8Var = (lc8) vhiVar.d;
                Continuation continuation = null;
                uq50.O(new ced(new nrv(new ced(j740.v(new vz2(new ycd[]{bpsVar, ycdVar, e1sVar, ycdVarH, new f22(mwr.F(lc8Var.a, true, new String[]{"table_join_area_download_request_trails", "table_area_download_request"}, new ic8(j, lc8Var, (byte) 0)), vhiVar, (byte) 0), oo3.r(((pcz) snzVar.h).H), oo3.s(snzVar.f.c), snzVar.i.b(0L), ((zif) snzVar.j).a(afe.b)}, (byte) 10)), new zmz(snzVar, continuation, (byte) 0), b4), snzVar, (byte) 14), new zmz(snzVar, continuation, (byte) 1), b4), a930.G(snzVar));
                return Unit.a;
            case 3:
                Object obj5 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) obj5).booleanValue()) {
                    w7f w7fVar = (w7f) this.j;
                    TrailDetailsRecordingListFragment trailDetailsRecordingListFragment = (TrailDetailsRecordingListFragment) this.k;
                    if (trailDetailsRecordingListFragment.t == null) {
                        Intrinsics.l("trailDetailsShimmerBuilder");
                        throw null;
                    }
                    Context contextRequireContext = trailDetailsRecordingListFragment.requireContext();
                    contextRequireContext.getClass();
                    List listC = a.c(new cg20(contextRequireContext, R.dimen.space_24));
                    IntRange intRange = new IntRange(1, 3, 1);
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, intRange));
                    Iterator it = intRange.iterator();
                    while (((oug) it).d) {
                        arrayList2.add(new kg(((hug) it).nextInt()));
                    }
                    w7fVar.k(CollectionsKt.s0(listC, arrayList2), true);
                }
                return Unit.a;
            case 4:
                fvg fvgVar = (fvg) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) this.j).invoke(chq.a);
                if (fvgVar instanceof br9) {
                    ((uhl) this.k).setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 5:
                nsy nsyVar = (nsy) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((rb00) this.j).x.d((MapIdentifier) this.k, nsyVar.b, nsyVar.c);
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                sd00 sd00Var = (sd00) this.i;
                long jC = sd00Var.c((pd00) this.j);
                v30 v30Var = (v30) this.k;
                if (v30Var != null) {
                    long j2 = v30Var.a;
                    ae00 ae00VarP = sd00Var.b.P();
                    yd00 yd00Var = new yd00(j2, jC);
                    ae00VarP.getClass();
                    khg.x0(ae00VarP.a, false, true, new zd00(ae00VarP, yd00Var, (byte) 0));
                }
                return new Long(jC);
            case 7:
                i110 i110Var = (i110) this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r110 r110Var = (r110) this.j;
                xer xerVar = i110Var.b;
                r110Var.u = xerVar instanceof wer ? (wer) xerVar : null;
                t110 t110Var2 = (t110) this.k;
                xer xerVar2 = i110Var.b;
                p0u p0uVar2 = i110Var.a;
                xerVar2.getClass();
                boolean z2 = xerVar2 instanceof wer;
                wer werVar = z2 ? (wer) xerVar2 : null;
                Object[] objArr5 = (werVar == null || (l = t110Var2.f) == null || werVar.g.equals(l)) ? false : true;
                Object[] objArr6 = (p0uVar2 == null || (p0uVar = t110Var2.h) == null || p0uVar2.equals(p0uVar)) ? false : true;
                if (objArr5 == true || objArr6 == true) {
                    t110Var2.d = 0.0d;
                    t110Var2.a = false;
                    t110Var2.b = false;
                    t110Var2.e = null;
                    t110Var2.c = null;
                    s110Var = s110.Route;
                } else if (werVar == null || Intrinsics.f(werVar.f, t110Var2.g)) {
                    s110Var = s110.None;
                } else {
                    t110Var2.b = false;
                    t110Var2.e = null;
                    t110Var2.c = null;
                    s110Var = s110.Segment;
                }
                if (werVar != null) {
                    t110Var2.f = werVar.g;
                    t110Var2.g = werVar.f;
                }
                if (p0uVar2 != null) {
                    t110Var2.h = p0uVar2;
                }
                if (werVar != null && werVar.c >= 1.0f) {
                    n3l n3lVar = werVar.e;
                    n3l n3lVar2 = t110Var2.e;
                    if (n3lVar != null && n3lVar2 != null) {
                        t110Var2.d = Math.abs(n3lVar.a - n3lVar2.a) + t110Var2.d;
                    }
                }
                t110Var2.e = werVar != null ? werVar.e : null;
                if (!t110Var2.a && z2) {
                    wer werVar2 = (wer) xerVar2;
                    if (werVar2.e != null && werVar2.c >= 1065353216 && Double.compare(t110Var2.d, new w3l(0.05d).f()) >= 0) {
                        t110Var2.a = true;
                    }
                }
                if (!t110Var2.b && t110Var2.a && z2) {
                    wer werVar3 = (wer) xerVar2;
                    if (werVar3.c >= r4) {
                        if (werVar3.h < 1.0d) {
                            n3l n3lVar3 = werVar3.e;
                            double dAbs = werVar3.a;
                            if (n3lVar3 != null) {
                                dAbs = Math.abs(dAbs - werVar3.i);
                            }
                            if (Double.compare(dAbs, new lqc(50.0d).f()) < 0) {
                                t110Var2.b = true;
                            }
                        } else {
                            t110Var2.b = true;
                        }
                    }
                }
                int i4 = n110.a[s110Var.ordinal()];
                if (i4 == 1) {
                    ((r110) this.j).c();
                    ei9Var = new ei9();
                } else {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            ei9Var = i110Var.c;
                        } else {
                            k530.a();
                        }
                        return null;
                    }
                    e6x e6xVar3 = ((r110) this.j).q;
                    do {
                        value = e6xVar3.getValue();
                    } while (!e6xVar3.k(value, ei9.a((ei9) value, true, null, null, 13)));
                    ei9Var = ei9.a(i110Var.c, true, null, null, 13);
                }
                r110 r110Var2 = (r110) this.j;
                e6x e6xVar4 = r110Var2.j;
                t110 t110Var3 = (t110) this.k;
                while (true) {
                    Object value2 = e6xVar4.getValue();
                    g210 g210Var = (g210) value2;
                    h210 h210Var2 = r110Var2.b;
                    p0u p0uVar3 = i110Var.a;
                    xer xerVar3 = i110Var.b;
                    boolean z3 = t110Var3.a;
                    boolean z4 = t110Var3.b;
                    h210Var2.getClass();
                    g210Var.getClass();
                    xerVar3.getClass();
                    ei9Var.getClass();
                    if (xerVar3 instanceof wer) {
                        if (p0uVar3 == null || (aztVar = p0uVar3.a) == null) {
                            iterable = null;
                        } else {
                            p17 p17Var = aztVar.b;
                            mx10 mx10Var = ((wer) xerVar3).b;
                            mx10Var.getClass();
                            int i5 = o17.a[mx10Var.ordinal()];
                            if (i5 == z) {
                                iterable = p17Var.a;
                            } else {
                                if (i5 != b4) {
                                    k530.a();
                                    return null;
                                }
                                iterable = p17Var.b;
                            }
                        }
                        if (iterable == null) {
                            iterable = y9a.b;
                        }
                        if (z4 && ((wer) xerVar3).f != null) {
                            f210Var = e210.c;
                            if (!ei9Var.b) {
                                f210Var = null;
                            }
                            e6xVar = e6xVar4;
                            t110Var = t110Var3;
                            obj3 = value2;
                            h210Var = h210Var2;
                        } else if (z4) {
                            f210Var = d210.c;
                            if (!ei9Var.b) {
                                f210Var = null;
                            }
                            e6xVar = e6xVar4;
                            t110Var = t110Var3;
                            obj3 = value2;
                            h210Var = h210Var2;
                        } else if (p0uVar3 == null) {
                            e6xVar = e6xVar4;
                            t110Var = t110Var3;
                            obj3 = value2;
                            h210Var = h210Var2;
                            f210Var = null;
                        } else if (z3) {
                            if (z3) {
                                wer werVar4 = (wer) xerVar3;
                                if (werVar4.e == null || werVar4.d == null) {
                                    e6xVar = e6xVar4;
                                    t110Var = t110Var3;
                                    obj3 = value2;
                                    h210Var = h210Var2;
                                    f210Var = null;
                                }
                            }
                            wer werVar5 = (wer) xerVar3;
                            mx10 mx10Var2 = werVar5.b;
                            List list = p0uVar3.b;
                            double d = werVar5.i;
                            n3l n3lVar4 = ei9Var.d;
                            mx10Var2.getClass();
                            k03 k03Var2 = ei9Var.e;
                            if ((k03Var2 != null ? Integer.valueOf(k03Var2.b) : null) == null || n3lVar4 == null || mx10Var2 != k03Var2.a) {
                                e6xVar = e6xVar4;
                                t110Var = t110Var3;
                                i = 0;
                            } else {
                                e6xVar = e6xVar4;
                                t110Var = t110Var3;
                                int iCompare = Double.compare(k03Var2.c - n3lVar4.f(), 152.4000000006096d);
                                int i6 = k03Var2.b;
                                i = iCompare < 0 ? i6 + 1 : i6;
                            }
                            Iterator it2 = CollectionsKt.T0(iterable).iterator();
                            while (true) {
                                s3 s3Var = (s3) it2;
                                if (((Iterator) s3Var.d).hasNext()) {
                                    Object next = s3Var.next();
                                    IndexedValue indexedValue = (IndexedValue) next;
                                    Iterator it3 = it2;
                                    int i7 = indexedValue.a;
                                    xz6 xz6Var = (xz6) indexedValue.b;
                                    obj2 = next;
                                    if ((xz6Var.d instanceof f17) || Double.compare(xz6Var.c, d) <= 0 || i7 < i) {
                                        it2 = it3;
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            IndexedValue indexedValue2 = (IndexedValue) obj2;
                            if (indexedValue2 != null) {
                                int i8 = indexedValue2.a;
                                xz6 xz6Var2 = (xz6) indexedValue2.b;
                                obj3 = value2;
                                double d2 = xz6Var2.c;
                                k03 k03Var3 = new k03(mx10Var2, i8, d2);
                                if (k03Var2 != null) {
                                    double d3 = k03Var2.c;
                                    if (k03Var2.a != mx10Var2 || n3lVar4 == null) {
                                        k03Var = k03Var3;
                                    } else if (k03Var2.equals(k03Var3)) {
                                        if (Double.compare(d2 - d, 152.4000000006096d) <= 0) {
                                            k03Var = k03Var3;
                                        }
                                        f210Var = y110VarA;
                                    } else {
                                        k03Var = k03Var3;
                                        if (Double.compare(d2 - d3, 152.4000000006096d) > 0 ? Double.compare(d2 - d, 152.4000000006096d) > 0 : Double.compare(d, d3) < 0) {
                                        }
                                        f210Var = y110VarA;
                                    }
                                } else {
                                    k03Var = k03Var3;
                                }
                                h210Var = h210Var2;
                                y110VarA = h210Var.a(xz6Var2, werVar5.i, list, k03Var, false);
                                f210Var = y110VarA;
                            } else {
                                obj3 = value2;
                            }
                            h210Var = h210Var2;
                            y110VarA = null;
                            f210Var = y110VarA;
                        } else {
                            f210Var = c210.f;
                            if (!ei9Var.a) {
                                f210Var = null;
                            }
                            e6xVar = e6xVar4;
                            t110Var = t110Var3;
                            obj3 = value2;
                            h210Var = h210Var2;
                        }
                        wer werVar6 = (wer) xerVar3;
                        List list2 = p0uVar3 != null ? p0uVar3.b : null;
                        if (list2 == null) {
                            list2 = y9a.b;
                        }
                        List list3 = list2;
                        if (!z3 || werVar6.e == null) {
                            tfgVarH = isg.H(new z110[0]);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj6 : iterable) {
                                if (Double.compare(((xz6) obj6).c, werVar6.i) > 0) {
                                    arrayList3.add(obj6);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList();
                            boolean z5 = false;
                            for (Object obj7 : arrayList3) {
                                if (z5) {
                                    arrayList4.add(obj7);
                                } else if (!(((xz6) obj7).d instanceof f17)) {
                                    arrayList4.add(obj7);
                                    z5 = true;
                                }
                            }
                            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
                            Iterator it4 = arrayList4.iterator();
                            while (it4.hasNext()) {
                                arrayList5.add(h210Var.a((xz6) it4.next(), werVar6.i, list3, null, true));
                            }
                            tfgVarH = isg.c0(arrayList5);
                        }
                        g210VarA = g210.a(g210Var, f210Var, tfgVarH, false, false, null, 28);
                        e6xVar2 = e6xVar;
                        obj4 = obj3;
                    } else {
                        g210VarA = g210.a(g210Var, null, isg.H(new z110[0]), false, false, null, 28);
                        i110Var = i110Var;
                        ei9Var = ei9Var;
                        r110Var2 = r110Var2;
                        e6xVar2 = e6xVar4;
                        t110Var = t110Var3;
                        obj4 = value2;
                        b4 = b4;
                    }
                    if (e6xVar2.k(obj4, g210VarA)) {
                        f210 f210Var2 = ((g210) ((r110) this.j).j.getValue()).a;
                        z110 z110Var = f210Var2 instanceof z110 ? (z110) f210Var2 : null;
                        n03 key = z110Var != null ? z110Var.getKey() : null;
                        k03 k03Var4 = key instanceof k03 ? (k03) key : null;
                        r110 r110Var3 = (r110) this.j;
                        t110 t110Var4 = (t110) this.k;
                        k03 k03Var5 = t110Var4.c;
                        boolean z6 = (k03Var5 == null || k03Var4 == null || (k03Var5.a == k03Var4.a && ((i2 = k03Var4.b - k03Var5.b) == 0 || i2 == 1))) ? false : true;
                        t110Var4.c = k03Var4;
                        e6x e6xVar5 = r110Var3.l;
                        while (true) {
                            Object value3 = e6xVar5.getValue();
                            i110 i110Var2 = i110Var;
                            if (e6xVar5.k(value3, i110Var2.a != null ? new d110(t110Var4.a, t110Var4.b) : new d110(false, false))) {
                                return new h110(k03Var4, z6, i110Var2.d);
                            }
                            i110Var = i110Var2;
                        }
                    } else {
                        e6xVar4 = e6xVar2;
                        b4 = b4;
                        r110Var2 = r110Var2;
                        ei9Var = ei9Var;
                        i110Var = i110Var;
                        t110Var3 = t110Var;
                        z = true;
                    }
                }
                break;
            case 8:
                to6 to6Var = (to6) this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                r110 r110Var4 = (r110) this.j;
                io6 io6Var = r110Var4.d;
                ln1.f0(to6Var, io6Var, null, new qs00((Object) r110Var4, this.k, (Continuation) (objArr4 == true ? 1 : 0), b2), 2);
                ln1.f0(to6Var, io6Var, null, new e110(b4, r110Var4, objArr3 == true ? 1 : 0), 2);
                ln1.f0(to6Var, io6Var, null, new e110(b3, r110Var4, objArr2 == true ? 1 : 0), 2);
                ln1.f0(to6Var, io6Var, null, new e110(b, r110Var4, objArr == true ? 1 : 0), 2);
                return Unit.a;
            case 9:
                Object obj8 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ue3 ue3Var = (ue3) this.j;
                e710 e710Var = (e710) this.k;
                ue3Var.getClass();
                d710 d710VarR = e710Var.r(ue3Var, obj8);
                if (d710VarR instanceof b710) {
                    z = false;
                } else if (!(d710VarR instanceof c710)) {
                    k530.a();
                    return null;
                }
                return Boolean.valueOf(z);
            case 10:
                ng20 ng20Var = (ng20) this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ai10 ai10Var = (ai10) this.j;
                String str = ((wi20) this.k).a;
                tfj tfjVarA = ai10Var.d.a();
                if (ng20Var != null) {
                    if (ng20Var instanceof lg20) {
                        strR = "preparing";
                    } else if (ng20Var instanceof kg20) {
                        kg20 kg20Var = (kg20) ng20Var;
                        long j3 = kg20Var.b;
                        long j4 = kg20Var.c;
                        int iC = (int) ((j4 > 0 ? ixr.c(j3 / j4, 0.0f, 1.0f) : 0.0f) * 100.0f);
                        StringBuilder sb = new StringBuilder();
                        sb.append(iC);
                        sb.append("% (");
                        sb.append(j3);
                        sb.append("/");
                        strR = d6e.r(sb, " bytes)", j4);
                    } else if (ng20Var instanceof mg20) {
                        strR = "succeeded";
                    } else if (ng20Var instanceof ig20) {
                        strR = "cancelled";
                    } else if (ng20Var instanceof jg20) {
                        strR = "failed: " + ((jg20) ng20Var).b;
                    }
                    tfj.i(tfjVarA, "VideoUpload", u.j("Upload ", str, ServerSentEventKt.SPACE, strR), null, 12);
                    return Unit.a;
                }
                k530.a();
                return null;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((nqw) ((ci9) this.i).c).getValue() == di9.DismissedToStart) {
                    ((Function1) this.j).invoke((j120) this.k);
                }
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cm30 cm30Var = (cm30) this.i;
                cm30 cm30Var2 = cm30.c;
                am30[] am30VarArrC = cm30Var.c();
                am30 am30Var3 = (am30) this.k;
                int length2 = am30VarArrC.length;
                while (i3 < length2) {
                    if (am30VarArrC[i3].a == am30Var3.a) {
                        return Unit.a;
                    }
                    i3++;
                }
                File file = (File) this.j;
                Gson gson = new Gson();
                int length3 = am30VarArrC.length;
                Object[] objArrCopyOf = Arrays.copyOf(am30VarArrC, length3 + 1);
                objArrCopyOf[length3] = am30Var3;
                String json = gson.toJson(objArrCopyOf);
                json.getClass();
                cm30Var.a(file, json);
                return Unit.a;
            default:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                cm30 cm30Var3 = (cm30) this.i;
                cm30 cm30Var4 = cm30.c;
                am30[] am30VarArrC2 = cm30Var3.c();
                ReplayRequest replayRequest = (ReplayRequest) this.k;
                for (am30 am30Var4 : am30VarArrC2) {
                    if (am30Var4.a == replayRequest.getSurveyId()) {
                        am30Var2 = am30Var4;
                        if (am30Var2 == null) {
                            return Unit.a;
                        }
                        Gson gson2 = new Gson();
                        arrayList = new ArrayList();
                        length = am30VarArrC2.length;
                        while (i3 < length) {
                            am30Var = am30VarArrC2[i3];
                            if (am30Var.a != replayRequest.getSurveyId()) {
                                arrayList.add(am30Var);
                            }
                            i3++;
                        }
                        String json2 = gson2.toJson(arrayList);
                        File file2 = (File) this.j;
                        json2.getClass();
                        cm30Var3.a(file2, json2);
                        return Unit.a;
                    }
                }
                if (am30Var2 == null) {
                    return Unit.a;
                }
                Gson gson3 = new Gson();
                arrayList = new ArrayList();
                length = am30VarArrC2.length;
                while (i3 < length) {
                    am30Var = am30VarArrC2[i3];
                    if (am30Var.a != replayRequest.getSurveyId()) {
                        arrayList.add(am30Var);
                    }
                    i3++;
                }
                String json3 = gson3.toJson(arrayList);
                File file3 = (File) this.j;
                json3.getClass();
                cm30Var3.a(file3, json3);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s1z(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1z(Continuation continuation, w7f w7fVar, TrailDetailsRecordingListFragment trailDetailsRecordingListFragment) {
        super(2, continuation);
        this.h = (byte) 3;
        this.j = w7fVar;
        this.k = trailDetailsRecordingListFragment;
    }
}
