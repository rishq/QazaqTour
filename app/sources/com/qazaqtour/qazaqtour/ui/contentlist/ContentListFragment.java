package com.qazaqtour.qazaqtour.ui.contentlist;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.result.CreateListFragmentResult;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.result.a;
import defpackage.a4y;
import defpackage.a930;
import defpackage.ad6;
import defpackage.af6;
import defpackage.al5;
import defpackage.b8v;
import defpackage.bd6;
import defpackage.bw4;
import defpackage.c55;
import defpackage.c8j;
import defpackage.ca6;
import defpackage.ced;
import defpackage.cn1;
import defpackage.dd6;
import defpackage.dgh;
import defpackage.din;
import defpackage.e3o;
import defpackage.e6;
import defpackage.e6x;
import defpackage.e78;
import defpackage.ed6;
import defpackage.el20;
import defpackage.els;
import defpackage.eyv;
import defpackage.f2i;
import defpackage.f4h;
import defpackage.fx7;
import defpackage.g1s;
import defpackage.g7;
import defpackage.go;
import defpackage.gv10;
import defpackage.h4o;
import defpackage.hm2;
import defpackage.hn;
import defpackage.hpr;
import defpackage.hy10;
import defpackage.hzi;
import defpackage.id6;
import defpackage.ik9;
import defpackage.isg;
import defpackage.isi;
import defpackage.iw;
import defpackage.iz4;
import defpackage.j4y;
import defpackage.jb6;
import defpackage.jsw;
import defpackage.k0;
import defpackage.k7i;
import defpackage.khl;
import defpackage.ksw;
import defpackage.kzi;
import defpackage.l0;
import defpackage.l8f;
import defpackage.l8i;
import defpackage.lg6;
import defpackage.lgi;
import defpackage.ln1;
import defpackage.lr;
import defpackage.m00;
import defpackage.m4w;
import defpackage.m7i;
import defpackage.mbj;
import defpackage.mk1;
import defpackage.mlw;
import defpackage.muv;
import defpackage.myh;
import defpackage.n640;
import defpackage.nhn;
import defpackage.njs;
import defpackage.nqw;
import defpackage.nzi;
import defpackage.o2t;
import defpackage.o34;
import defpackage.o41;
import defpackage.oe6;
import defpackage.oie;
import defpackage.owm;
import defpackage.oyo;
import defpackage.p2y;
import defpackage.p36;
import defpackage.p45;
import defpackage.p9q;
import defpackage.phn;
import defpackage.pw5;
import defpackage.q0b;
import defpackage.q2j;
import defpackage.q5z;
import defpackage.q65;
import defpackage.q810;
import defpackage.qd6;
import defpackage.qgn;
import defpackage.qin;
import defpackage.qpy;
import defpackage.qvv;
import defpackage.qx2;
import defpackage.qzi;
import defpackage.rc6;
import defpackage.rcr;
import defpackage.re6;
import defpackage.rud;
import defpackage.tos;
import defpackage.tu4;
import defpackage.tvu;
import defpackage.u;
import defpackage.uc6;
import defpackage.uj;
import defpackage.un8;
import defpackage.uos;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vnh;
import defpackage.vyx;
import defpackage.vz2;
import defpackage.w7f;
import defpackage.w7i;
import defpackage.w9a;
import defpackage.wvh;
import defpackage.x5;
import defpackage.x93;
import defpackage.xb;
import defpackage.xc6;
import defpackage.xd6;
import defpackage.xj;
import defpackage.xvh;
import defpackage.xyb;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.yj;
import defpackage.yyi;
import defpackage.z68;
import defpackage.ziq;
import defpackage.zn2;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\f²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/contentlist/ContentListFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "Ljsw;", "Lrcr;", "", "<init>", "()V", "pw5", "Llg6;", "contentState", "Li5z;", "uploadTooltip", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ContentListFragment extends BaseFragment implements jsw, rcr {
    public owm A;
    public mlw B;
    public hn C;
    public final g7 D;
    public final g7 E;
    public final g7 F;
    public final g7 G;
    public final g7 H;
    public final yj I;
    public final zn2 J;
    public ad6 K;
    public oyo L;
    public final zn2 M;
    public final v2y N;
    public final xvh O;
    public final hpr P;
    public tu4 Q;
    public f4h R;
    public final zn2 S;
    public final xc6 T;
    public final zn2 U;
    public final qx2 V;
    public final zn2 W;
    public final yj X;
    public final yj Y;
    public final xvh Z;
    public el20 f;
    public hm2 g;
    public a4y h;
    public xyb i;
    public jb6 j;
    public n640 k;
    public wvh l;
    public gv10 m;
    public wvh n;
    public final xvh o;
    public wvh p;
    public final xvh q;
    public wvh r;
    public final xvh s;
    public wvh t;
    public final xvh u;
    public q810 v;
    public wvh w;
    public final xvh x;
    public fx7 y;
    public eyv z;
    public static final /* synthetic */ dgh[] y1 = {new khl(ContentListFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/ContentListFragmentBinding;", 0), new khl(ContentListFragment.class, "pagedAdapter", "getPagedAdapter()Lcom/qazaqtour/infra/legacy/groupie/GroupAdapter;", 0), new khl(ContentListFragment.class, "contentListMenuHelper", "getContentListMenuHelper()Lcom/qazaqtour/qazaqtour/ui/contentlist/ContentListMenuHelper;", 0), new khl(ContentListFragment.class, "pagedGroupItem", "getPagedGroupItem()Lcom/qazaqtour/groupiepaging/PagedGroupItemWithSpacing;", 0), new khl(ContentListFragment.class, "adapter", "getAdapter()Lcom/qazaqtour/infra/legacy/groupie/GroupAdapter;", 0)};
    public static final pw5 i1 = new pw5();

    public ContentListFragment() {
        final byte b = 1;
        tu4 tu4Var = new tu4(this, b);
        f2i f2iVar = f2i.NONE;
        this.o = myh.a(f2iVar, tu4Var);
        this.q = myh.a(f2iVar, new tu4(this, (byte) 14));
        this.s = myh.a(f2iVar, new tu4(this, (byte) 15));
        this.u = myh.a(f2iVar, new tu4(this, (byte) 16));
        byte b2 = 2;
        this.x = myh.a(f2iVar, new tu4(this, b2));
        uos uosVar = tos.a;
        byte b3 = 8;
        this.D = p45.z(this, uosVar.b(q5z.class), new e6(this, b3), new x5(this, this, b3));
        byte b4 = 3;
        tu4 tu4Var2 = new tu4(this, b4);
        byte b5 = 4;
        xvh xvhVarA = myh.a(f2iVar, new ca6(new bd6(this, b5), (byte) 1));
        this.E = new g7(uosVar.b(re6.class), new iw(xvhVarA, (byte) 26), tu4Var2, new iw(xvhVarA, (byte) 27));
        final byte b6 = 0;
        this.F = new g7(uosVar.b(bw4.class), new bd6(this, b6), new tu4(this, b5), new bd6(this, b));
        byte b7 = 5;
        this.G = new g7(uosVar.b(c55.class), new bd6(this, b2), new tu4(this, b7), new bd6(this, b4));
        tu4 tu4Var3 = new tu4(this, (byte) 6);
        xvh xvhVarA2 = myh.a(f2iVar, new ca6(new bd6(this, b7), (byte) 2));
        this.H = new g7(uosVar.b(lgi.class), new iw(xvhVarA2, (byte) 28), tu4Var3, new iw(xvhVarA2, (byte) 29));
        this.I = q2j.U(this, new rc6(this, b6));
        this.J = new zn2(this, new rc6(this, b2));
        this.M = e78.h(this);
        this.N = myh.b(new tu4(this, (byte) 10));
        this.O = myh.a(f2iVar, new tu4(this, (byte) 12));
        this.P = new hpr();
        this.S = e78.h(this);
        this.T = new xc6(this);
        this.U = e78.h(this);
        this.V = new qx2(this);
        this.W = e78.h(this);
        yj yjVarRegisterForActivityResult = registerForActivityResult(new a(), new uj(this) { // from class: vc6
            public final /* synthetic */ ContentListFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b8 = b6;
                ContentListFragment contentListFragment = this.c;
                switch (b8) {
                    case 0:
                        CreateListFragmentResult createListFragmentResult = (CreateListFragmentResult) obj;
                        pw5 pw5Var = ContentListFragment.i1;
                        createListFragmentResult.getClass();
                        if (createListFragmentResult instanceof CreateListFragmentResult.DeleteList) {
                            re6 re6VarG0 = contentListFragment.g0();
                            ln1.f0(a930.G(re6VarG0), null, null, new ji1((Object) re6VarG0, ((CreateListFragmentResult.DeleteList) createListFragmentResult).b, (Continuation) null, (byte) 3), 3);
                            break;
                        } else if (createListFragmentResult instanceof CreateListFragmentResult.LeaveCollaborativeList) {
                            contentListFragment.c0().G6(((CreateListFragmentResult.LeaveCollaborativeList) createListFragmentResult).b);
                            break;
                        } else if (createListFragmentResult instanceof CreateListFragmentResult.ShowOwnershipTransfer) {
                            contentListFragment.c0().L6();
                            break;
                        } else if (!(createListFragmentResult instanceof CreateListFragmentResult.NoActionRequired)) {
                            k530.a();
                            break;
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        pw5 pw5Var2 = ContentListFragment.i1;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            Intent intent = activityResult.c;
                            Continuation continuation = null;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                re6 re6VarG1 = contentListFragment.g0();
                                Context contextRequireContext = contentListFragment.requireContext();
                                contextRequireContext.getClass();
                                ln1.f0(a930.G(re6VarG1), null, null, new ia(re6VarG1, data, contextRequireContext, continuation, (byte) 10), 3);
                            }
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult.getClass();
        this.X = yjVarRegisterForActivityResult;
        yj yjVarRegisterForActivityResult2 = registerForActivityResult(new xj(b), new uj(this) { // from class: vc6
            public final /* synthetic */ ContentListFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b8 = b;
                ContentListFragment contentListFragment = this.c;
                switch (b8) {
                    case 0:
                        CreateListFragmentResult createListFragmentResult = (CreateListFragmentResult) obj;
                        pw5 pw5Var = ContentListFragment.i1;
                        createListFragmentResult.getClass();
                        if (createListFragmentResult instanceof CreateListFragmentResult.DeleteList) {
                            re6 re6VarG0 = contentListFragment.g0();
                            ln1.f0(a930.G(re6VarG0), null, null, new ji1((Object) re6VarG0, ((CreateListFragmentResult.DeleteList) createListFragmentResult).b, (Continuation) null, (byte) 3), 3);
                            break;
                        } else if (createListFragmentResult instanceof CreateListFragmentResult.LeaveCollaborativeList) {
                            contentListFragment.c0().G6(((CreateListFragmentResult.LeaveCollaborativeList) createListFragmentResult).b);
                            break;
                        } else if (createListFragmentResult instanceof CreateListFragmentResult.ShowOwnershipTransfer) {
                            contentListFragment.c0().L6();
                            break;
                        } else if (!(createListFragmentResult instanceof CreateListFragmentResult.NoActionRequired)) {
                            k530.a();
                            break;
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        pw5 pw5Var2 = ContentListFragment.i1;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            Intent intent = activityResult.c;
                            Continuation continuation = null;
                            Uri data = intent != null ? intent.getData() : null;
                            if (data != null) {
                                re6 re6VarG1 = contentListFragment.g0();
                                Context contextRequireContext = contentListFragment.requireContext();
                                contextRequireContext.getClass();
                                ln1.f0(a930.G(re6VarG1), null, null, new ia(re6VarG1, data, contextRequireContext, continuation, (byte) 10), 3);
                            }
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult2.getClass();
        this.Y = yjVarRegisterForActivityResult2;
        this.Z = myh.a(f2iVar, new tu4(this, HttpConstants.CR));
    }

    @Override // defpackage.rcr
    public final void M() {
        RecyclerView recyclerViewD0 = d0();
        recyclerViewD0.post(new uc6(recyclerViewD0, (byte) 0));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final w7f a0() {
        return (w7f) this.W.getValue(this, y1[4]);
    }

    @Override // defpackage.rcr
    public final void b() {
        g0().P6();
    }

    public final dd6 b0() {
        return (dd6) this.J.getValue(this, y1[0]);
    }

    public final bw4 c0() {
        return (bw4) this.F.getValue();
    }

    public final RecyclerView d0() {
        RecyclerView recyclerView = b0().z;
        recyclerView.getClass();
        if (recyclerView.getVisibility() == 0) {
            RecyclerView recyclerView2 = b0().z;
            recyclerView2.getClass();
            return recyclerView2;
        }
        RecyclerView recyclerView3 = b0().t;
        recyclerView3.getClass();
        return recyclerView3;
    }

    public final qzi e0() {
        return (qzi) this.O.getValue();
    }

    public final q5z f0() {
        return (q5z) this.D.getValue();
    }

    public final re6 g0() {
        return (re6) this.E.getValue();
    }

    public final void h0(ksw kswVar) {
        kswVar.getClass();
        g0().Z.g(kswVar);
    }

    public final void i0(View view) {
        j4y j4yVar = ((c55) this.G.getValue()).e;
        ((nqw) j4yVar.b).setValue(Boolean.valueOf(!view.canScrollVertically(-1)));
        ((nqw) j4yVar.c).setValue(Boolean.FALSE);
    }

    public final void j0() {
        d0().setAdapter(a0());
        b8v b8vVar = new b8v();
        b8v b8vVar2 = new b8v();
        a0().a(b8vVar);
        a0().a(b8vVar2);
        els elsVar = new els();
        els elsVar2 = new els();
        els elsVar3 = new els();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        g1s g1sVar = g0().U;
        k7i k7iVar = k7i.STARTED;
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        o34 o34Var = new o34(un8VarC, k7iVar, g1sVar, (Continuation) null, this, elsVar3, elsVar, b8vVar, elsVar2, b8vVar2);
        Continuation continuation = null;
        byte b = 3;
        ln1.f0(w7iVarB, null, null, o34Var, 3);
        f4h f4hVar = new f4h(new l8f(this.P));
        this.R = f4hVar;
        f4hVar.e(d0());
        hpr hprVar = this.P;
        hprVar.getClass();
        vnh vnhVarD0 = ln1.D0(new nhn(hprVar, (byte) 0).z(new o2t(y9a.b), new ziq((byte) 28)).w(tvu.e), "ContentListFragment", null, null, new lr((Object) this, (Object) b8vVar2, (Object) b8vVar, (byte) 22), 6);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner2);
        b0().s(getViewLifecycleOwner());
        n640 n640Var = new n640(p9q.r(g0().U, null, 3), g0());
        ed6 ed6Var = (ed6) b0();
        ed6Var.H = n640Var;
        synchronized (ed6Var) {
            ed6Var.J |= 8;
        }
        ed6Var.m(3);
        ed6Var.p();
        re6 re6VarG0 = g0();
        qgn qgnVar = (qgn) this.N.getValue();
        xyb xybVar = this.i;
        if (xybVar == null) {
            Intrinsics.l("exploreTileDownloadResourceManager");
            throw null;
        }
        qin qinVarA = xybVar.a().a();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        q0b q0bVar = re6VarG0.o;
        qgnVar.getClass();
        byte b2 = 1;
        if (!re6VarG0.C1.get()) {
            ln1.f0(a930.G(re6VarG0), null, null, new qd6(re6VarG0, continuation, b2), 3);
        }
        x93 x93Var = re6VarG0.Z;
        x93Var.getClass();
        byte b3 = 4;
        uq50.O(new ced(ut3.g0(cn1.i(re6VarG0.D1), new vz2((ycd[]) CollectionsKt.M0(iz4.j(cn1.i(new nhn(x93Var, (byte) 0)), o41.t(new k0(re6VarG0.I.f, (byte) 17), 200L), cn1.i(re6VarG0.y1), cn1.i(qgnVar), cn1.i(qinVarA), re6VarG0.f.b(0L), re6VarG0.I1)).toArray(new ycd[0]), (byte) 1), re6VarG0.H1, new oe6(re6VarG0, contextRequireContext, null)), new qd6(re6VarG0, continuation, b3), (byte) 2), a930.G(re6VarG0));
        ln1.f0(a930.G(re6VarG0), null, null, new xd6(re6VarG0, continuation, (byte) 7), 3);
        vnh vnhVarD1 = ln1.D0(new phn(new din(re6VarG0.i1.E(q0bVar).w(q0bVar).s(new p36(new id6(re6VarG0, (byte) 2), (byte) 21), Integer.MAX_VALUE), new p36(new id6(re6VarG0, b), (byte) 22), b2).E(q0bVar).w(re6VarG0.p), new m00(new id6(re6VarG0, b3), HttpConstants.CR), cn1.f, cn1.e), "ContentListFragmentViewModel", null, null, new id6(re6VarG0, (byte) 5), 6);
        al5 al5Var = re6VarG0.V;
        al5Var.getClass();
        al5Var.a(vnhVarD1);
    }

    public final void k0(String str) {
        if (str != null) {
            b0().u.setVisibility(0);
            b0().t.setAdapter(a0());
            b0().v.setVisibility(8);
            b0().s.setVisibility(0);
            b0().C.setText(str);
            b0().E.setTitle(ServerSentEventKt.SPACE);
            this.K = new ad6(this, str);
            b0().s.a(this.K);
            if ((e0() instanceof kzi) && e0().b) {
                b0().E.setOnClickListener(new go(this, (byte) 7));
            }
            q activity = getActivity();
            mk1 mk1Var = null;
            mk1 mk1Var2 = activity instanceof mk1 ? (mk1) activity : null;
            if (mk1Var2 != null) {
                mk1Var2.setSupportActionBar(b0().D);
                xb supportActionBar = mk1Var2.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.q(true);
                }
                xb supportActionBar2 = mk1Var2.getSupportActionBar();
                if (supportActionBar2 != null) {
                    supportActionBar2.s(mbj.h0(str));
                }
                mk1Var = mk1Var2;
            }
            if (mk1Var != null) {
                return;
            }
        }
        b0().v.setVisibility(0);
        b0().u.setVisibility(8);
        b0().z.setAdapter(a0());
        Unit unit = Unit.a;
    }

    public final boolean l0() {
        Bundle arguments = getArguments();
        return arguments != null && arguments.getBoolean("arg:emitCommunityFeedScrollEvents", false) && (e0() instanceof yyi) && e0().b;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        q810 q810Var = this.v;
        if (q810Var == null) {
            Intrinsics.l("uiAlertEventService");
            throw null;
        }
        qpy.a(this, q810Var, muv.c(e3o.v), new rud(1, this, oie.class, "consumeUiAlert", "consumeUiAlert(Landroidx/fragment/app/Fragment;Lcom/qazaqtour/ui/alerts/domain/TriggeredUiAlert;)V", 1, (byte) 14));
        m7i lifecycle = getLifecycle();
        a4y a4yVar = this.h;
        if (a4yVar == null) {
            Intrinsics.l("systemListMonitor");
            throw null;
        }
        lifecycle.a(a4yVar);
        m7i lifecycle2 = getLifecycle();
        xyb xybVar = this.i;
        if (xybVar != null) {
            lifecycle2.a(xybVar);
        } else {
            Intrinsics.l("exploreTileDownloadResourceManager");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ContentListFragment contentListFragment;
        layoutInflater.getClass();
        int i = dd6.I;
        dd6 dd6Var = (dd6) z68.c(layoutInflater, R.layout.content_list_fragment, viewGroup, false);
        dd6Var.getClass();
        dgh[] dghVarArr = y1;
        dgh dghVar = dghVarArr[0];
        zn2 zn2Var = this.J;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = dd6Var;
        w7f w7fVar = new w7f();
        w7fVar.setStateRestorationPolicy(njs.PREVENT_WHEN_EMPTY);
        w7fVar.setHasStableIds(true);
        dgh dghVar2 = dghVarArr[4];
        zn2 zn2Var2 = this.W;
        zn2Var2.getClass();
        dghVar2.getClass();
        zn2Var2.d = w7fVar;
        Bundle arguments = getArguments();
        k0(arguments != null ? arguments.getString("arg:title") : null);
        if (e0() instanceof nzi) {
            for (RecyclerView recyclerView : iz4.j(b0().z, b0().t)) {
                recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
                ik9 ik9Var = new ik9(requireContext());
                Drawable drawable = requireContext().getDrawable(R.drawable.denali_divider);
                drawable.getClass();
                ik9Var.a = drawable;
                recyclerView.i(ik9Var);
            }
        }
        qvv qvvVar = (qvv) this.q.getValue();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        qzi qziVarE0 = e0();
        bw4 bw4VarC0 = c0();
        re6 re6VarG0 = g0();
        qvvVar.getClass();
        qziVarE0.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        kzi kziVar = qziVarE0 instanceof kzi ? (kzi) qziVarE0 : null;
        if (kziVar == null) {
            contentListFragment = this;
        } else {
            contentListFragment = this;
            ln1.f0(w7iVarB, null, null, new q65(qvvVar, contentListFragment, bw4VarC0, w7iVarB, re6VarG0, kziVar, null, (byte) 4), 3);
        }
        View view = contentListFragment.b0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        f4h f4hVar = this.R;
        if (f4hVar != null) {
            f4hVar.e(null);
        }
        this.R = null;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() throws Exception {
        super.onPause();
        this.V.e();
        g0().W6(false);
        re6 re6VarG0 = g0();
        qzi qziVar = re6VarG0.h;
        Continuation continuation = null;
        if (qziVar != null && ((qziVar instanceof kzi) || (qziVar instanceof hzi))) {
            ln1.f0(a930.G(re6VarG0), null, null, new xd6(re6VarG0, continuation, (byte) 6), 3);
        }
        if (((qziVar instanceof kzi) && qziVar.b) || (qziVar instanceof hzi)) {
            hy10 hy10Var = re6VarG0.s;
            m4w m4wVar = hy10Var.a;
            w9a w9aVar = w9a.b;
            m4wVar.a(w9aVar);
            hy10Var.b.a(w9aVar);
        }
        qzi qziVarE0 = e0();
        if ((qziVarE0 instanceof kzi ? (kzi) qziVarE0 : null) != null) {
            bw4 bw4VarC0 = c0();
            ln1.f0(a930.G(bw4VarC0), null, null, new l0(bw4VarC0, continuation, (byte) 28), 3);
        }
        c8j.S(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
    
        if ((r1 instanceof defpackage.ozi) != false) goto L39;
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment.onResume():void");
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Object value;
        h4o onBackPressedDispatcher;
        super.onStart();
        q activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            onBackPressedDispatcher.a(viewLifecycleOwner, this.V);
        }
        e6x e6xVar = g0().T;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, lg6.a((lg6) value, null, null, false, false, false, false, null, null, false, 4091)));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (g0().I6().c) {
            ((vyx) this.o.getValue()).s(p2y.ContentListScreenExited);
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        q qVarRequireActivity = requireActivity();
        qVarRequireActivity.getClass();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        af6 af6Var = new af6(qVarRequireActivity, g0(), viewLifecycleOwner, e0(), new tu4(this, (byte) 7));
        dgh dghVar = y1[2];
        zn2 zn2Var = this.S;
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = af6Var;
        isi.V(this, new tu4(this, (byte) 8));
    }
}
