package com.alltrails.trails.gallery.ui.interop;

import android.os.Bundle;
import com.alltrails.infra.ui.compose.fragment.ComposeFragment;
import defpackage.aqu;
import defpackage.b900;
import defpackage.c8z;
import defpackage.d8e;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.g7;
import defpackage.gwe;
import defpackage.hk;
import defpackage.hwp;
import defpackage.iwp;
import defpackage.j61;
import defpackage.kvn;
import defpackage.lce;
import defpackage.ln1;
import defpackage.muz;
import defpackage.myh;
import defpackage.nbe;
import defpackage.ouz;
import defpackage.p45;
import defpackage.qk5;
import defpackage.r1x;
import defpackage.rk5;
import defpackage.s0o;
import defpackage.s700;
import defpackage.tos;
import defpackage.u700;
import defpackage.uos;
import defpackage.v2y;
import defpackage.v700;
import defpackage.vbh;
import defpackage.wce;
import defpackage.wj;
import defpackage.xvh;
import defpackage.yj;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/trails/gallery/ui/interop/TrailGalleryFragment;", "Lcom/alltrails/infra/ui/compose/fragment/ComposeFragment;", "<init>", "()V", "trails-gallery-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailGalleryFragment extends ComposeFragment {
    public aqu b;
    public nbe c;
    public lce d;
    public s0o e;
    public gwe f;
    public iwp g;
    public hwp h;
    public final yj i;
    public final g7 j;
    public final g7 k;
    public final v2y l;
    public final yj m;

    public TrailGalleryFragment() {
        yj yjVarRegisterForActivityResult = registerForActivityResult(new wj(false), new hk(this, (byte) 10));
        yjVarRegisterForActivityResult.getClass();
        this.i = yjVarRegisterForActivityResult;
        uos uosVar = tos.a;
        this.j = p45.z(this, uosVar.b(b900.class), new v700(this, (byte) 0), new v700(this, (byte) 1));
        s700 s700Var = new s700(this, (byte) 0);
        xvh xvhVarA = myh.a(f2i.NONE, new muz(new muz(this, (byte) 23), (byte) 24));
        this.k = new g7(uosVar.b(c8z.class), new ouz(xvhVarA, (byte) 1), s700Var, new ouz(xvhVarA, (byte) 2));
        this.l = myh.b(new s700(this, (byte) 1));
        yj yjVarRegisterForActivityResult2 = registerForActivityResult(new wj((byte) 7), new kvn(this, (byte) 1));
        yjVarRegisterForActivityResult2.getClass();
        this.m = yjVarRegisterForActivityResult2;
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1691294042);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b900 b900Var = (b900) this.j.getValue();
            c8z c8zVar = (c8z) this.k.getValue();
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new s700(this, (byte) 2);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            aqu aquVar = this.b;
            if (aquVar == null) {
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
            }
            j61.h(b900Var, c8zVar, function0, aquVar, getViewModelFactory(), new d8e(((Number) this.l.getValue()).longValue()), wceVar, 72);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(this, i, (byte) 27);
        }
    }

    @Override // com.alltrails.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Continuation continuation = null;
        ln1.f0(vbh.B(getLifecycle()), null, null, new u700(this, continuation, (byte) 3), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new u700(this, continuation, (byte) 1), 3);
    }
}
