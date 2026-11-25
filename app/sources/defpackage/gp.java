package defpackage;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.canhub.cropper.CropImageActivity;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import support.ada.embed.ui.AdaEmbedActivity;
import support.ada.embed.ui.AdaEmbedDialog;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gp extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp(Object obj, byte b) {
        super(1);
        this.h = b;
        this.i = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                kp kpVar = (kp) obj;
                kpVar.getClass();
                AdaEmbedActivity adaEmbedActivity = (AdaEmbedActivity) obj2;
                xwc xwcVar = new xwc(kpVar);
                dgh dghVar = xwc.c[0];
                adaEmbedActivity.startActivityForResult((Intent) xwcVar.a.getValue(), 8395);
                adaEmbedActivity.d = xwcVar;
                return Boolean.TRUE;
            case 1:
                kp kpVar2 = (kp) obj;
                kpVar2.getClass();
                AdaEmbedDialog adaEmbedDialog = (AdaEmbedDialog) obj2;
                xwc xwcVar2 = new xwc(kpVar2);
                dgh dghVar2 = xwc.c[0];
                adaEmbedDialog.startActivityForResult((Intent) xwcVar2.a.getValue(), 8395);
                adaEmbedDialog.s = xwcVar2;
                return Boolean.TRUE;
            case 2:
                gz gzVar = (gz) obj;
                fz fzVar = (fz) obj2;
                if (gzVar.J() != Integer.MAX_VALUE) {
                    if (gzVar.a().b) {
                        gzVar.v();
                    }
                    for (Map.Entry entry : gzVar.a().i.entrySet()) {
                        fzVar.a((az) entry.getKey(), ((Number) entry.getValue()).intValue(), gzVar.D());
                    }
                    w4n w4nVar = gzVar.D().r;
                    w4nVar.getClass();
                    while (!w4nVar.equals(fzVar.a.D())) {
                        for (az azVar : fzVar.c(w4nVar).keySet()) {
                            fzVar.a(azVar, fzVar.d(w4nVar, azVar), w4nVar);
                        }
                        w4nVar = w4nVar.r;
                        w4nVar.getClass();
                    }
                }
                return Unit.a;
            case 3:
                return Boolean.valueOf(((gnd) obj).j1(((sld) obj2).a));
            case 4:
                zjj zjjVar = (zjj) obj;
                a41 a41Var = ((m31) obj2).q;
                if (a41Var.getInsetsListener().i.g() > 0) {
                    jgl jglVar = t530.a;
                    zjjVar.b = true;
                    ckj ckjVar = zjjVar.e;
                    guh guhVarK0 = ckjVar.K0();
                    if (mug.b(zjjVar.c, 9223372034707292159L)) {
                        zjjVar.c = szr.P(guhVarK0.O(0L));
                        zjjVar.d = guhVarK0.g();
                    }
                    ckjVar.N0().H.b();
                    long jG = guhVarK0.g();
                    nhl nhlVar = a41Var.getInsetsListener().h;
                    int i = (int) (jG >> 32);
                    int i2 = (int) (jG & 4294967295L);
                    for (r530 r530Var : t530.b) {
                        Object objG = nhlVar.g(r530Var);
                        objG.getClass();
                        h630 h630Var = (h630) objG;
                        t530.a(zjjVar, ((s530) r530Var).c, h630Var.h, i, i2);
                        if (((Boolean) ((nqw) h630Var.b).getValue()).booleanValue()) {
                            t530.a(zjjVar, h630Var.f, h630Var.j, i, i2);
                            t530.a(zjjVar, h630Var.g, h630Var.k, i, i2);
                        }
                        t530.a(zjjVar, ((s530) r530Var).d, h630Var.i, i, i2);
                    }
                    ygl yglVar = a41Var.getInsetsListener().j;
                    if (yglVar.k()) {
                        SnapshotStateList snapshotStateList = a41Var.getInsetsListener().k;
                        Object[] objArr = yglVar.a;
                        int i3 = yglVar.b;
                        for (int i4 = 0; i4 < i3; i4++) {
                            uhl uhlVar = (uhl) objArr[i4];
                            tmg tmgVar = (tmg) snapshotStateList.get(i4);
                            Rect rect = (Rect) uhlVar.getValue();
                            zjjVar.f(tmgVar.b(), rect.left);
                            zjjVar.f(tmgVar.d(), rect.top);
                            zjjVar.f(tmgVar.c(), rect.right);
                            zjjVar.f(tmgVar.a(), rect.bottom);
                        }
                    }
                }
                return Unit.a;
            case 5:
                return Boolean.valueOf(((kug) obj2).a(((civ) obj).f));
            case 6:
                return Boolean.valueOf(ln1.d0((civ) obj, (Resources) obj2));
            case 7:
                ((ik20) obj2).r = (Function1) obj;
                return Unit.a;
            case 8:
                return Boolean.valueOf(Intrinsics.f(obj, obj2));
            case 9:
                fn20 fn20Var = (fn20) obj;
                fn20Var.getClass();
                ((yv2) obj2).h = fn20Var;
                return Unit.a;
            case 10:
                zis zisVar = (zis) obj;
                hl3 hl3Var = (hl3) obj2;
                if (hl3Var.o) {
                    ln1.f0(hl3Var.Q0(), null, null, new le3((Object) hl3Var, (Object) zisVar, continuation, (byte) 2), 3);
                }
                return Unit.a;
            case 11:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) obj2).cancel();
                }
                return Unit.a;
            case 12:
                return new ik((nj9) obj2, (byte) 8);
            case 13:
                rdt rdtVar = (rdt) obj;
                p230 p230Var = (p230) obj2;
                if (!Float.isNaN(p230Var.f) || !Float.isNaN(p230Var.g)) {
                    rdtVar.A(go00.a(Float.isNaN(p230Var.f) ? 0.5f : p230Var.f, Float.isNaN(p230Var.g) ? 0.5f : p230Var.g));
                }
                if (!Float.isNaN(p230Var.h)) {
                    rdtVar.i(p230Var.h);
                }
                if (!Float.isNaN(p230Var.i)) {
                    rdtVar.n(p230Var.i);
                }
                if (!Float.isNaN(p230Var.j)) {
                    rdtVar.r(p230Var.j);
                }
                if (!Float.isNaN(p230Var.k)) {
                    rdtVar.B(p230Var.k);
                }
                if (!Float.isNaN(p230Var.l)) {
                    rdtVar.C(p230Var.l);
                }
                if (!Float.isNaN(p230Var.m)) {
                    rdtVar.w(p230Var.m);
                }
                if (!Float.isNaN(p230Var.n) || !Float.isNaN(p230Var.o)) {
                    rdtVar.s(Float.isNaN(p230Var.n) ? 1.0f : p230Var.n);
                    rdtVar.v(Float.isNaN(p230Var.o) ? 1.0f : p230Var.o);
                }
                if (!Float.isNaN(p230Var.p)) {
                    rdtVar.c(p230Var.p);
                }
                return Unit.a;
            case 14:
                ((c4o) obj).getClass();
                ((CropImageActivity) obj2).u();
                return Unit.a;
            case 15:
                return Boolean.valueOf(!Intrinsics.f(obj, ((nqw) ((pp00) obj2).d).getValue()));
            case 16:
                ((rdt) obj).c(((Number) ((w5x) obj2).getValue()).floatValue());
                return Unit.a;
            case 17:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                View view = (View) entry2.getValue();
                WeakHashMap weakHashMap = tj20.a;
                return Boolean.valueOf(CollectionsKt.O(view.getTransitionName(), (Collection) obj2));
            case 18:
                pp9 pp9Var = (pp9) obj;
                if (!pp9Var.b.o) {
                    return er00.SkipSubtreeAndContinueTraversal;
                }
                pp9 pp9Var2 = pp9Var.q;
                if (pp9Var2 != null) {
                    d0f.r(pp9Var2, new gp((mpd) obj2, (byte) 18));
                }
                pp9Var.q = null;
                pp9Var.p = null;
                return er00.ContinueTraversal;
            case 19:
                String str = (String) obj;
                str.getClass();
                ((un8) obj2).getClass();
                try {
                    return Double.valueOf(Double.parseDouble(str));
                } catch (NumberFormatException unused) {
                    return null;
                }
            case 20:
                if (((Boolean) obj).booleanValue()) {
                    ((iya) obj2).h.mo44trySendJP2dKIU("#!upload");
                }
                return Unit.a;
            case 21:
                return new z1o(z1o.h(((z1o) obj).a, o41.y(((ske) obj2).a)));
            case 22:
                tke tkeVar = (tke) obj;
                tkeVar.getClass();
                o5o o5oVar = (o5o) obj2;
                o5oVar.getClass();
                ((fle) tkeVar).n.remove(o5oVar);
                return Unit.a;
            case 23:
                tke tkeVar2 = (tke) obj;
                tkeVar2.getClass();
                u5o u5oVar = (u5o) obj2;
                u5oVar.getClass();
                ((fle) tkeVar2).q.remove(u5oVar);
                return Unit.a;
            case 24:
                tke tkeVar3 = (tke) obj;
                tkeVar3.getClass();
                l6o l6oVar = (l6o) obj2;
                l6oVar.getClass();
                ((fle) tkeVar3).r.remove(l6oVar);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                tke tkeVar4 = (tke) obj;
                tkeVar4.getClass();
                n6o n6oVar = (n6o) obj2;
                n6oVar.getClass();
                ((fle) tkeVar4).s.remove(n6oVar);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                tke tkeVar5 = (tke) obj;
                tkeVar5.getClass();
                p6o p6oVar = (p6o) obj2;
                p6oVar.getClass();
                ((fle) tkeVar5).t.remove(p6oVar);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                yr9 yr9Var = (yr9) obj;
                m4f m4fVar = (m4f) obj2;
                v71 v71Var = m4fVar.l;
                if (m4fVar.n && m4fVar.w && v71Var != null) {
                    rt60 rt60VarB0 = yr9Var.B0();
                    long jO = rt60VarB0.o();
                    rt60VarB0.k().q();
                    try {
                        ((s0f) rt60VarB0.b).i(v71Var, 1);
                        m4fVar.c(yr9Var);
                    } finally {
                        u.D(rt60VarB0, jO);
                    }
                } else {
                    m4fVar.c(yr9Var);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                yr9 yr9Var2 = (yr9) obj;
                k74 k74VarK = yr9Var2.B0().k();
                Function2 function2 = ((p4f) obj2).e;
                if (function2 != null) {
                    function2.invoke(k74VarK, (m4f) yr9Var2.B0().c);
                }
                return Unit.a;
            default:
                vif vifVar = (vif) obj2;
                ln1.f0(vifVar.Q0(), null, null, new pa1(vifVar, ((hp9) obj).a, null, (byte) 16), 3);
                return Unit.a;
        }
    }
}
