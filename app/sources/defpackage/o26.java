package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o26 extends vb3 {
    public final p26 e;
    public final Function2 f;
    public final Function1 g;
    public final int h;
    public final l8i i;
    public final wic j;
    public final owm k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o26(long j, p26 p26Var, Function2 function2, Function1 function1, int i, l8i l8iVar, wic wicVar, owm owmVar, int i2) {
        super(j);
        i = (i2 & 16) != 0 ? 0 : i;
        wicVar = (i2 & 128) != 0 ? null : wicVar;
        l8iVar.getClass();
        this.e = p26Var;
        this.f = function2;
        this.g = function1;
        this.h = i;
        this.i = l8iVar;
        this.j = wicVar;
        this.k = owmVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        r55 r55Var = (r55) dj20Var;
        r55Var.getClass();
        r55Var.y = this.e.a;
        synchronized (r55Var) {
            r55Var.H |= 4;
        }
        r55Var.m(23);
        r55Var.p();
        r55Var.z = this.e.b;
        synchronized (r55Var) {
            r55Var.H |= 1;
        }
        r55Var.m(43);
        r55Var.p();
        r55Var.x = this.e.d;
        synchronized (r55Var) {
            r55Var.H |= 8;
        }
        r55Var.m(27);
        r55Var.p();
        final byte b = 0;
        r55Var.A = new zqi(new Function0(this) { // from class: n26
            public final /* synthetic */ o26 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                o26 o26Var = this.c;
                switch (b2) {
                    case 0:
                        p26 p26Var = o26Var.e;
                        sdi sdiVar = p26Var.f;
                        if (sdiVar != null) {
                            o26Var.f.invoke(new wz5(p26Var.e, sdiVar, 0, 0, p26Var.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    case 1:
                        p26 p26Var2 = o26Var.e;
                        sdi sdiVar2 = p26Var2.g;
                        if (sdiVar2 != null) {
                            o26Var.f.invoke(new wz5(o26Var.c, sdiVar2, 0, 0, p26Var2.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    default:
                        p26 p26Var3 = o26Var.e;
                        wic wicVar = o26Var.j;
                        if (wicVar != null) {
                            wicVar.d(o26Var.h, p26Var3.e, o26Var.k.f0(), 0, p26Var3.c);
                        }
                        o26Var.g.invoke(Long.valueOf(p26Var3.e));
                        break;
                }
                return Unit.a;
            }
        });
        synchronized (r55Var) {
            r55Var.H |= 32;
        }
        final byte b2 = 1;
        r55Var.m(1);
        r55Var.p();
        r55Var.B = new zqi(new Function0(this) { // from class: n26
            public final /* synthetic */ o26 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                o26 o26Var = this.c;
                switch (b3) {
                    case 0:
                        p26 p26Var = o26Var.e;
                        sdi sdiVar = p26Var.f;
                        if (sdiVar != null) {
                            o26Var.f.invoke(new wz5(p26Var.e, sdiVar, 0, 0, p26Var.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    case 1:
                        p26 p26Var2 = o26Var.e;
                        sdi sdiVar2 = p26Var2.g;
                        if (sdiVar2 != null) {
                            o26Var.f.invoke(new wz5(o26Var.c, sdiVar2, 0, 0, p26Var2.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    default:
                        p26 p26Var3 = o26Var.e;
                        wic wicVar = o26Var.j;
                        if (wicVar != null) {
                            wicVar.d(o26Var.h, p26Var3.e, o26Var.k.f0(), 0, p26Var3.c);
                        }
                        o26Var.g.invoke(Long.valueOf(p26Var3.e));
                        break;
                }
                return Unit.a;
            }
        });
        synchronized (r55Var) {
            r55Var.H |= 2;
        }
        r55Var.m(35);
        r55Var.p();
        final byte b3 = 2;
        r55Var.C = new zqi(new Function0(this) { // from class: n26
            public final /* synthetic */ o26 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                o26 o26Var = this.c;
                switch (b4) {
                    case 0:
                        p26 p26Var = o26Var.e;
                        sdi sdiVar = p26Var.f;
                        if (sdiVar != null) {
                            o26Var.f.invoke(new wz5(p26Var.e, sdiVar, 0, 0, p26Var.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    case 1:
                        p26 p26Var2 = o26Var.e;
                        sdi sdiVar2 = p26Var2.g;
                        if (sdiVar2 != null) {
                            o26Var.f.invoke(new wz5(o26Var.c, sdiVar2, 0, 0, p26Var2.c), ((x16) o26Var.k.c).toAnalyticsLocation());
                        }
                        break;
                    default:
                        p26 p26Var3 = o26Var.e;
                        wic wicVar = o26Var.j;
                        if (wicVar != null) {
                            wicVar.d(o26Var.h, p26Var3.e, o26Var.k.f0(), 0, p26Var3.c);
                        }
                        o26Var.g.invoke(Long.valueOf(p26Var3.e));
                        break;
                }
                return Unit.a;
            }
        });
        synchronized (r55Var) {
            r55Var.H |= 64;
        }
        r55Var.m(26);
        r55Var.p();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_connection_request;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        o26 o26Var = ub3Var instanceof o26 ? (o26) ub3Var : null;
        return Intrinsics.f(o26Var != null ? o26Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = r55.I;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        r55 r55Var = (r55) ek20.c(null, view, R.layout.community_connection_request);
        s7j.U(r55Var, this.i);
        return r55Var;
    }
}
