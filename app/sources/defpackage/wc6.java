package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wc6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ContentListFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc6(ContentListFragment contentListFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = contentListFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ContentListFragment contentListFragment = this.j;
        switch (b) {
            case 0:
                return new wc6(contentListFragment, continuation, (byte) 0);
            default:
                return new wc6(contentListFragment, continuation, (byte) 1);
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
        return ((wc6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objG0;
        dki dkiVar;
        dki bkiVar;
        byte b = this.h;
        ContentListFragment contentListFragment = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    pw5 pw5Var = ContentListFragment.i1;
                    if (contentListFragment.e0() instanceof yyi) {
                        owm owmVar = contentListFragment.A;
                        if (owmVar == null) {
                            Intrinsics.l("activityMapsEnabledUsecase");
                            throw null;
                        }
                        this.i = true;
                        objG0 = owmVar.g0(this);
                        if (objG0 == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objG0 = obj;
                if (((Boolean) objG0).booleanValue()) {
                    pw5 pw5Var2 = ContentListFragment.i1;
                    RecyclerView recyclerViewD0 = contentListFragment.d0();
                    recyclerViewD0.setPadding(recyclerViewD0.getPaddingLeft(), recyclerViewD0.getPaddingTop(), recyclerViewD0.getPaddingRight(), contentListFragment.getResources().getDimensionPixelSize(R.dimen.space_1200));
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    pw5 pw5Var3 = ContentListFragment.i1;
                    qzi qziVarE0 = contentListFragment.e0();
                    boolean z3 = qziVarE0.b;
                    if (z3) {
                        if ((qziVarE0 instanceof czi) || (qziVarE0 instanceof gzi) || (qziVarE0 instanceof nzi) || (qziVarE0 instanceof fzi) || (qziVarE0 instanceof ozi) || (qziVarE0 instanceof yyi)) {
                            z3 = false;
                        } else if (qziVarE0 instanceof pzi) {
                            z3 = true;
                        } else if (!(qziVarE0 instanceof hzi) && !(qziVarE0 instanceof kzi)) {
                            k530.a();
                            return null;
                        }
                        if (z3) {
                            if (qziVarE0 instanceof kzi) {
                                bkiVar = new cki(((kzi) qziVarE0).g);
                            } else if (qziVarE0 instanceof hzi) {
                                bkiVar = new cki(1000L);
                            } else if (qziVarE0 instanceof yyi) {
                                bkiVar = new bki(((yyi) qziVarE0).d);
                            } else {
                                dkiVar = null;
                            }
                            dkiVar = bkiVar;
                        } else {
                            dkiVar = null;
                        }
                    } else {
                        dkiVar = null;
                    }
                    if (dkiVar != null) {
                        uvv uvvVar = (uvv) contentListFragment.s.getValue();
                        qzi qziVarE1 = contentListFragment.e0();
                        q qVarRequireActivity = contentListFragment.requireActivity();
                        qVarRequireActivity.getClass();
                        l8i viewLifecycleOwner = contentListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        dd6 dd6VarB0 = contentListFragment.b0();
                        ComposeView composeView = dd6VarB0.x;
                        FrameLayout frameLayout = contentListFragment.b0().w;
                        frameLayout.getClass();
                        lgi lgiVar = (lgi) contentListFragment.H.getValue();
                        this.i = true;
                        uvvVar.getClass();
                        composeView.setVisibility(0);
                        CoordinatorLayout coordinatorLayout = dd6VarB0.u;
                        coordinatorLayout.getClass();
                        RecyclerView recyclerView = coordinatorLayout.getVisibility() == 0 ? dd6VarB0.t : dd6VarB0.z;
                        recyclerView.getClass();
                        e layoutManager = recyclerView.getLayoutManager();
                        final LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        final e6x e6xVarO = al6.O(Boolean.TRUE);
                        recyclerView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: svv
                            @Override // android.view.View.OnScrollChangeListener
                            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                                int iO;
                                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                                if (linearLayoutManager2 != null) {
                                    View viewY0 = linearLayoutManager2.Y0(0, linearLayoutManager2.G(), true, false);
                                    iO = viewY0 == null ? -1 : e.O(viewY0);
                                } else {
                                    iO = 0;
                                }
                                e6xVarO.m(null, Boolean.valueOf(iO == 0));
                            }
                        });
                        composeView.setContent(new gh5(true, 1497220573, new bli((Object) oo3.s(e6xVarO), (Object) uvvVar, (Object) qVarRequireActivity, (Object) dkiVar, (Object) frameLayout, (byte) 25)));
                        dd6VarB0.y.setContent(new gh5(true, 1627229422, new rvv(uvvVar, lgiVar, viewLifecycleOwner, qziVarE1, qVarRequireActivity, dkiVar, frameLayout)));
                        if (Unit.a == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
