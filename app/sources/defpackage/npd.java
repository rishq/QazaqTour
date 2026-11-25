package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class npd extends vb3 {
    public final rjc e;
    public final mnc f;
    public final l8i g;
    public final a h;
    public final int i;
    public final int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npd(long j, rjc rjcVar, mnc mncVar, l8i l8iVar, a aVar, int i, int i2) {
        super(j);
        mncVar.getClass();
        l8iVar.getClass();
        this.e = rjcVar;
        this.f = mncVar;
        this.g = l8iVar;
        this.h = aVar;
        this.i = i;
        this.j = i2;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        lv3 lv3Var = lv3.c;
        sjc sjcVar = (sjc) dj20Var;
        sjcVar.getClass();
        ImageView imageView = sjcVar.y;
        rjc rjcVar = this.e;
        if (rjcVar instanceof qjc) {
            p2a p2aVar = new p2a(this, sjcVar, (byte) 27);
            a36 a36Var = ((qjc) rjcVar).b;
            x0 x0Var = a36Var.g;
            boolean z = a36Var.i;
            boolean z2 = !z;
            zqi zqiVar = new zqi(p2aVar);
            Integer num = (Integer) x0Var.c;
            sjcVar.u(new xu5(x0Var, z, z2, zqiVar, num != null ? num.intValue() : 0));
            sjcVar.x(a36Var.a);
            sjcVar.y(a36Var.c);
            sjcVar.v(Integer.valueOf(doy.c(a36Var.k)));
            imageView.getClass();
            oy2.y(imageView, a36Var.e, lv3Var);
            sjcVar.w(new xi50(p2aVar, this));
            return;
        }
        if (!(rjcVar instanceof pjc)) {
            k530.a();
            return;
        }
        pjc pjcVar = (pjc) rjcVar;
        sjcVar.x(pjcVar.c);
        sjcVar.y(pjcVar.d);
        mpd mpdVar = new mpd(this, (byte) 0);
        i06 i06Var = new i06(pjcVar.e);
        boolean z3 = pjcVar.g;
        sjcVar.u(new xu5(i06Var, z3, !z3, new lpd(mpdVar), 0));
        sjcVar.v(8);
        sjcVar.w(mpdVar);
        imageView.getClass();
        oy2.y(imageView, "", lv3Var);
        int i2 = pjcVar.h;
        Context context = imageView.getContext();
        context.getClass();
        if (oy2.K(context)) {
            ((w6t) com.bumptech.glide.a.c(imageView.getContext()).b(Drawable.class).B("").i(i2)).y(imageView);
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_follow_suggestion;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        Object obj = null;
        npd npdVar = ub3Var instanceof npd ? (npd) ub3Var : null;
        if (npdVar != null) {
            Object obj2 = npdVar.e;
            if (obj2 instanceof qjc) {
                obj2 = ((qjc) obj2).b;
            } else if (!(obj2 instanceof pjc)) {
                k530.a();
                return false;
            }
            obj = obj2;
        }
        Object obj3 = this.e;
        if (obj3 instanceof qjc) {
            obj3 = ((qjc) obj3).b;
        } else if (!(obj3 instanceof pjc)) {
            k530.a();
            return false;
        }
        return Intrinsics.f(obj, obj3);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = sjc.G;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        sjc sjcVar = (sjc) ek20.c(null, view, R.layout.feed_follow_suggestion);
        s7j.U(sjcVar, this.g);
        return sjcVar;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        jpx.a primaryReason;
        jpx.a primaryReason2;
        jpx.a primaryReason3;
        joc jocVar = this.f.l;
        rjc rjcVar = this.e;
        long j = rjcVar.a;
        boolean z = rjcVar instanceof qjc;
        Continuation continuation = null;
        jpx jpxVar = z ? ((qjc) rjcVar).b.d : null;
        hz0 hz0Var = jocVar.a;
        long j2 = this.i;
        Long lValueOf = z ? Long.valueOf(j) : null;
        long j3 = this.j;
        wf0 wf0Var = wf0.Feed;
        hz0Var.b(new ib5(jpxVar != null ? kpx.toExtraReasonsJsonStrings(jpxVar, jocVar.c) : null, j2, (jpxVar == null || (primaryReason2 = jpxVar.getPrimaryReason()) == null) ? null : primaryReason2.getLabel(), (jpxVar == null || (primaryReason = jpxVar.getPrimaryReason()) == null) ? null : Double.valueOf(primaryReason.getScore()), (jpxVar == null || (primaryReason3 = jpxVar.getPrimaryReason()) == null) ? null : primaryReason3.getType(), wf0Var, j3, lValueOf));
        b01 b01Var = jocVar.b;
        String str = String.format("feed_carousel_suggested_member_%d_displayed_dwell_time", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        b01Var.getClass();
        ln1.f0(b01Var.a, b01Var.b, null, new wz0(b01Var, continuation, b01Var, str, (byte) 1), 2);
    }

    @Override // defpackage.ub3
    public final void o(o8f o8fVar) {
        joc jocVar = this.f.l;
        b01 b01Var = jocVar.b;
        String str = String.format("feed_carousel_suggested_member_%d_displayed_dwell_time", Arrays.copyOf(new Object[]{Long.valueOf(this.e.a)}, 1));
        ec3 ec3Var = new ec3(jocVar, this.i, this.j, (byte) 1);
        b01Var.getClass();
        ln1.f0(b01Var.a, b01Var.b, null, new zz0(b01Var, (Continuation) null, b01Var, str, ec3Var), 2);
    }
}
