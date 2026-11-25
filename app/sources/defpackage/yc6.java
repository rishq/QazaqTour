package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.infra.oauth2.OAuth2Activity;
import com.alltrails.shared.oauth.garmin.GarminOAuthWebActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yc6 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc6(foj fojVar, Context context, foj fojVar2, Function0 function0, Function0 function1, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.j = fojVar;
        this.k = context;
        this.l = fojVar2;
        this.m = function0;
        this.n = function1;
        this.o = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.k;
        Object obj5 = this.m;
        Object obj6 = this.l;
        Object obj7 = this.j;
        switch (b) {
            case 0:
                yc6 yc6Var = new yc6(continuation, (ContentListFragment) obj7, (els) obj4, (els) obj6, (b8v) obj3, (els) obj5, (b8v) obj2);
                yc6Var.i = obj;
                return yc6Var;
            case 1:
                yc6 yc6Var2 = new yc6((foj) obj7, (Context) obj4, (foj) obj6, (Function0) obj5, (Function0) obj3, (Function1) obj2, continuation);
                yc6Var2.i = obj;
                return yc6Var2;
            default:
                yc6 yc6Var3 = new yc6((zks) obj7, (jxs) obj6, (s6w) obj5, (els) obj4, (to6) obj3, (nrv) obj2, continuation);
                yc6Var3.i = obj;
                return yc6Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((yc6) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((yc6) create((alv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((yc6) create((fvg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        boolean z;
        byte b = this.h;
        Throwable th2 = null;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.j;
        byte b2 = 1;
        Object obj6 = this.l;
        Object obj7 = this.k;
        switch (b) {
            case 0:
                els elsVar = (els) obj4;
                b8v b8vVar = (b8v) obj3;
                Object obj8 = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                lg6 lg6Var = (lg6) obj8;
                ContentListFragment contentListFragment = (ContentListFragment) obj5;
                xvh xvhVar = contentListFragment.Z;
                pw5 pw5Var = ContentListFragment.i1;
                af6 af6Var = (af6) contentListFragment.S.getValue(contentListFragment, ContentListFragment.y1[2]);
                boolean z2 = lg6Var.e;
                lxm lxmVar = lg6Var.i;
                List list = lg6Var.b;
                MenuItem menuItem = af6Var.d;
                if (menuItem != null) {
                    menuItem.setVisible(!z2);
                }
                MenuItem menuItem2 = af6Var.b;
                if (menuItem2 != null) {
                    menuItem2.setVisible(z2);
                }
                els elsVar2 = (els) obj7;
                boolean zF = Intrinsics.f(lxmVar, elsVar2.b);
                List list2 = lg6Var.a;
                els elsVar3 = (els) obj6;
                if (Intrinsics.f(list2, elsVar3.b) && zF) {
                    th = null;
                } else {
                    elsVar3.b = list2;
                    Iterator it = list2.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            th = th2;
                            if (!(((kg6) it.next()) instanceof gf6)) {
                                i++;
                                th2 = th;
                            }
                        } else {
                            th = th2;
                            i = -1;
                        }
                    }
                    List list3 = list2;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                    int i2 = 0;
                    for (Object obj9 : list3) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            iz4.p();
                            throw th;
                        }
                        kg6 kg6Var = (kg6) obj9;
                        xe6 xe6Var = (xe6) xvhVar.getValue();
                        if (i2 != i) {
                            z = false;
                        } else {
                            eyv eyvVar = contentListFragment.z;
                            if (eyvVar == null) {
                                Intrinsics.l("shareAnimationShownUsecase");
                                throw th;
                            }
                            if (eyvVar.a()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        arrayList.add(xe6Var.a(kg6Var, lxmVar, z));
                        i2 = i3;
                    }
                    b8vVar.x(arrayList, true);
                    b8vVar.b.b();
                }
                if (!Intrinsics.f(list, elsVar.b) || !zF) {
                    elsVar.b = list;
                    List list4 = list;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((xe6) xvhVar.getValue()).a((kg6) it2.next(), lxmVar, false));
                    }
                    ((b8v) obj2).x(arrayList2, true);
                }
                if (!zF) {
                    elsVar2.b = lxmVar;
                    ?? r2 = th;
                    ln1.f0(nn1.H(contentListFragment), r2, r2, new wc6(contentListFragment, r2, b2), 3);
                }
                return Unit.a;
            case 1:
                Context context = (Context) obj7;
                alv alvVar = (alv) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (alvVar != null) {
                    if (alvVar instanceof wkv) {
                        int i4 = GarminOAuthWebActivity.e;
                        wkv wkvVar = (wkv) alvVar;
                        String str = wkvVar.a;
                        hfn hfnVar = wkvVar.b;
                        context.getClass();
                        Intent intent = new Intent(context, (Class<?>) GarminOAuthWebActivity.class);
                        intent.putExtra("extra:authUrl", str);
                        intent.putExtra("extra:requestToken", hfnVar);
                        ((foj) obj5).a(intent, null);
                    } else if (alvVar instanceof xkv) {
                        int i5 = OAuth2Activity.f;
                        xkv xkvVar = (xkv) alvVar;
                        ((foj) obj6).a(vzd.t(context, xkvVar.a, xkvVar.b), null);
                    } else if (alvVar instanceof vkv) {
                        ((Function0) obj4).invoke();
                    } else if (alvVar instanceof ykv) {
                        ((Function0) obj3).invoke();
                    } else if (alvVar instanceof zkv) {
                        ((Function1) obj2).invoke(iy5.Garmin);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                els elsVar4 = (els) obj7;
                jxs jxsVar = (jxs) obj6;
                zks zksVar = (zks) obj5;
                fvg fvgVar = (fvg) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (fvgVar instanceof ar9) {
                    if (!zksVar.b) {
                        zksVar.b = true;
                        f7w f7wVarF = ((s6w) obj4).f();
                        jxsVar.getClass();
                        f7wVarF.getClass();
                    }
                } else if (fvgVar instanceof br9) {
                    m7h m7hVar = (m7h) elsVar4.b;
                    Continuation continuation = null;
                    if (m7hVar != null) {
                        m7hVar.a(null);
                    }
                    elsVar4.b = ln1.f0((to6) obj3, null, null, new k3v((nrv) obj2, zksVar, jxsVar, continuation, (byte) 11), 3);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc6(zks zksVar, jxs jxsVar, s6w s6wVar, els elsVar, to6 to6Var, nrv nrvVar, Continuation continuation) {
        super(2, continuation);
        this.j = zksVar;
        this.l = jxsVar;
        this.m = s6wVar;
        this.k = elsVar;
        this.n = to6Var;
        this.o = nrvVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc6(Continuation continuation, ContentListFragment contentListFragment, els elsVar, els elsVar2, b8v b8vVar, els elsVar3, b8v b8vVar2) {
        super(2, continuation);
        this.j = contentListFragment;
        this.k = elsVar;
        this.l = elsVar2;
        this.n = b8vVar;
        this.m = elsVar3;
        this.o = b8vVar2;
    }
}
