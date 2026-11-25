package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class go3 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go3(Object obj, int i, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.i = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                return new go3((SnapshotStateList) obj2, this.i, continuation, (byte) 0);
            case 1:
                return new go3((mk1) obj2, this.i, continuation, (byte) 1);
            case 2:
                return new go3((ExploreFragment) obj2, this.i, continuation, (byte) 2);
            case 3:
                go3 go3Var = new go3((q3c) obj2, continuation, (byte) 3);
                go3Var.i = ((Number) obj).intValue();
                return go3Var;
            case 4:
                go3 go3Var2 = new go3((ukf) obj2, continuation, (byte) 4);
                go3Var2.i = ((Number) obj).intValue();
                return go3Var2;
            case 5:
                return new go3((Function1) obj2, this.i, continuation, (byte) 5);
            case 6:
                return new go3((n0g) obj2, this.i, continuation, (byte) 6);
            case 7:
                return new go3((ywh) obj2, this.i, continuation, (byte) 7);
            case 8:
                return new go3((e1i) obj2, this.i, continuation, (byte) 8);
            case 9:
                return new go3((ugm) obj2, this.i, continuation, (byte) 9);
            case 10:
                go3 go3Var3 = new go3((zdp) obj2, continuation, (byte) 10);
                go3Var3.i = ((Number) obj).intValue();
                return go3Var3;
            default:
                return new go3((stt) obj2, this.i, continuation, (byte) 11);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((go3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((go3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((go3) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((go3) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((go3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((go3) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        xb supportActionBar;
        HomepageState homepageState;
        Object value;
        Object objA;
        String type;
        String id;
        String name;
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                snapshotStateList.clear();
                int i = this.i;
                for (int i2 = 0; i2 < i; i2++) {
                    snapshotStateList.add(new Integer(0));
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mk1 mk1Var = (mk1) obj2;
                if (mk1Var != null && (supportActionBar = mk1Var.getSupportActionBar()) != null) {
                    supportActionBar.y(this.i);
                }
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr = ExploreFragment.O;
                ((ExploreFragment) obj2).W().h7(this.i);
                break;
            case 3:
                int i3 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3c q3cVar = (q3c) obj2;
                if (q3cVar.g2 == 1) {
                    ai0 ai0VarA = q3cVar.h2;
                    if (ai0VarA == null) {
                        HomepageState homepageState2 = q3cVar.p2;
                        ai0VarA = homepageState2 != null ? feb.a(homepageState2) : null;
                    }
                    if (ai0VarA != null) {
                        q3cVar.v.d(feb.a((HomepageState) q3cVar.r2.b.getValue()), ai0VarA, u3c.Swipe);
                    }
                    if (i3 == 3) {
                        homepageState = HomepageState.HybridListResults.c;
                    } else if (i3 == 4 || i3 == 5) {
                        homepageState = HomepageState.HybridMapResults.c;
                    } else {
                        homepageState = i3 != 6 ? null : HomepageState.HybridSplitResults.c;
                    }
                    q3cVar.h2 = homepageState != null ? feb.a(homepageState) : null;
                }
                break;
            case 4:
                int i4 = this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((ukf) obj2).q;
                do {
                    value = e6xVar.getValue();
                    objA = (t2v) value;
                    s2v s2vVar = objA instanceof s2v ? (s2v) objA : null;
                    if (s2vVar != null) {
                        objA = s2v.a(s2vVar, null, i4, 3);
                    }
                } while (!e6xVar.k(value, objA));
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((Function1) obj2).invoke(new Integer(this.i));
                break;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n0g n0gVar = (n0g) obj2;
                List list = n0gVar.a;
                int i5 = this.i;
                hpc hpcVar = (hpc) CollectionsKt.W(i5, list);
                wic wicVar = n0gVar.d;
                int i6 = n0gVar.e;
                a aVar = n0gVar.b;
                af0 af0Var = n0gVar.c;
                of0 of0Var = of0.Photo;
                pc0 pc0Var = new pc0((Long) null, i6, aVar, af0Var, of0Var, 33);
                v9q v9qVarM657boximpl = hpcVar != null ? v9q.m657boximpl(v9q.m658constructorimpl(hpcVar.a)) : null;
                wicVar.getClass();
                pz0 pz0VarA = wicVar.c.a(pc0Var);
                vlc.a.C0099a c0099aA = wicVar.f.a();
                hz0 hz0Var = wicVar.a;
                long j = i6;
                long j2 = pz0VarA.f;
                long j3 = pz0VarA.e;
                String str = pz0VarA.c;
                qf0 qf0Var = pz0VarA.j;
                long j4 = pz0VarA.m;
                String string = (v9qVarM657boximpl != null ? Long.valueOf(v9qVarM657boximpl.m663unboximpl()) : "").toString();
                String str2 = (c0099aA == null || (name = c0099aA.getName()) == null) ? "" : name;
                String str3 = (c0099aA == null || (id = c0099aA.getId()) == null) ? "" : id;
                String str4 = (c0099aA == null || (type = c0099aA.getType()) == null) ? "" : type;
                long j5 = i5;
                Integer num = pz0VarA.o;
                hz0Var.b(new p75(af0Var, j, str2, str3, str4, j2, j3, num != null ? num.intValue() : 0L, string, j5, of0Var, str, qf0Var, j4));
                break;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ywh ywhVar = (ywh) obj2;
                int i7 = this.i;
                lp3 lp3Var = ywhVar.d;
                if (lp3Var.k() != i7 || lp3Var.l() != 0) {
                    ywhVar.m.h();
                    go8 go8Var = ywhVar.a;
                }
                lp3Var.A(i7, 0);
                lp3Var.e = null;
                bvh bvhVar = ywhVar.j;
                if (bvhVar != null) {
                    bvhVar.l();
                }
                break;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e1i) obj2).j(this.i, 0);
                break;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ugm) obj2).u(this.i);
                break;
            case 10:
                int i8 = this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zdp) obj2).c.c(Integer.valueOf(i8), "CurrentTabIndexKey");
                break;
            default:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                stt sttVar = (stt) obj2;
                String str5 = (String) ((g1s) sttVar.c.f).b.getValue();
                boolean zT = StringsKt.T(str5);
                int i9 = this.i;
                Object uotVar = zT ? i9 > 100 ? new uot(new bpy(R.string.search_results_count_over_threshold)) : new vot(i9) : i9 > 100 ? new uot(dpy.e(R.string.search_results_count_over_threshold_mentions, new apy(str5))) : new wot(i9, str5);
                e6x e6xVar2 = sttVar.n;
                e6xVar2.getClass();
                e6xVar2.m(null, uotVar);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ go3(bl20 bl20Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bl20Var;
    }
}
