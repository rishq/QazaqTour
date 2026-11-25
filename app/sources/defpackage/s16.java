package defpackage;

import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s16 extends vb3 {
    public a36 e;
    public final Function2 f;
    public final Function1 g;
    public final l8i h;
    public final wic i;
    public final int j;
    public final owm k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s16(long j, a36 a36Var, Function2 function2, Function1 function1, l8i l8iVar, wic wicVar, int i, owm owmVar, int i2) {
        super(j);
        wicVar = (i2 & 32) != 0 ? null : wicVar;
        i = (i2 & 64) != 0 ? 0 : i;
        l8iVar.getClass();
        this.e = a36Var;
        this.f = function2;
        this.g = function1;
        this.h = l8iVar;
        this.i = wicVar;
        this.j = i;
        this.k = owmVar;
    }

    public static l86 s(p55 p55Var, boolean z) {
        if (z) {
            l86 l86Var = new l86();
            l86Var.e(R.layout.community_connection_item_dismissable, p55Var.d.getContext());
            return l86Var;
        }
        l86 l86Var2 = new l86();
        l86Var2.e(R.layout.community_connection_item_non_dismissable, p55Var.d.getContext());
        return l86Var2;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        p55 p55Var = (p55) dj20Var;
        p55Var.getClass();
        q(p55Var);
        s(p55Var, this.e.k).b(p55Var.s);
    }

    @Override // defpackage.ub3
    public final void c(dj20 dj20Var, int i, List list) {
        p55 p55Var = (p55) dj20Var;
        p55Var.getClass();
        ConstraintLayout constraintLayout = p55Var.s;
        list.getClass();
        if (list.contains(1)) {
            q(p55Var);
            l86 l86VarS = s(p55Var, true);
            dg4 dg4Var = new dg4();
            dg4Var.d = 300L;
            xp00.a(dg4Var, constraintLayout);
            l86VarS.b(constraintLayout);
            return;
        }
        if (!list.contains(2)) {
            if (list.contains(3)) {
                q(p55Var);
                return;
            } else {
                q(p55Var);
                s(p55Var, this.e.k).b(constraintLayout);
                return;
            }
        }
        q(p55Var);
        l86 l86VarS2 = s(p55Var, false);
        dg4 dg4Var2 = new dg4();
        dg4Var2.d = 300L;
        xp00.a(dg4Var2, constraintLayout);
        l86VarS2.b(constraintLayout);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof s16) {
            s16 s16Var = (s16) ub3Var;
            if (s16Var.c == this.c) {
                a36 a36Var = s16Var.e;
                a36 a36Var2 = this.e;
                boolean z = a36Var.k;
                boolean z2 = a36Var2.k;
                if (z == z2) {
                    return 3;
                }
                if (z && !z2) {
                    return 1;
                }
                if (z || !z2) {
                    return Unit.a;
                }
                return 2;
            }
        }
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.community_connection_item_non_dismissable;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        s16 s16Var = ub3Var instanceof s16 ? (s16) ub3Var : null;
        return Intrinsics.f(s16Var != null ? s16Var.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = p55.L;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        p55 p55Var = (p55) ek20.c(null, view, R.layout.community_connection_item_non_dismissable);
        s7j.U(p55Var, this.h);
        return p55Var;
    }

    public final void q(final p55 p55Var) {
        xu5 xu5Var;
        p55Var.B = this.e.a;
        synchronized (p55Var) {
            p55Var.K |= 16;
        }
        p55Var.m(23);
        p55Var.p();
        p55Var.C = this.e.c;
        synchronized (p55Var) {
            p55Var.K |= 2;
        }
        p55Var.m(43);
        p55Var.p();
        p55Var.A = this.e.e;
        synchronized (p55Var) {
            p55Var.K |= 32;
        }
        p55Var.m(27);
        p55Var.p();
        boolean z = false;
        z = false;
        final byte b = z ? (byte) 1 : (byte) 0;
        p55Var.E = new zqi(new Function0(this) { // from class: p16
            public final /* synthetic */ s16 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                s16 s16Var = this.c;
                switch (b2) {
                    case 0:
                        wic wicVar = s16Var.i;
                        if (wicVar != null) {
                            wicVar.d(s16Var.j, s16Var.e.f, s16Var.k.f0(), 0, s16Var.e.d);
                        }
                        s16Var.g.invoke(Long.valueOf(s16Var.e.f));
                        return Unit.a;
                    case 1:
                        a36 a36Var = s16Var.e;
                        sdi sdiVar = a36Var.h;
                        if (sdiVar == null) {
                            return null;
                        }
                        s16Var.f.invoke(new wz5(a36Var.f, sdiVar, s16Var.j, 0, a36Var.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                        return Unit.a;
                    default:
                        a36 a36Var2 = s16Var.e;
                        sdi sdiVar2 = a36Var2.j;
                        if (sdiVar2 == null) {
                            return null;
                        }
                        s16Var.f.invoke(new wz5(a36Var2.f, sdiVar2, s16Var.j, 0, a36Var2.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                        return Unit.a;
                }
            }
        });
        synchronized (p55Var) {
            p55Var.K |= 8;
        }
        p55Var.m(24);
        p55Var.p();
        final x0 x0Var = this.e.g;
        final byte b2 = 1;
        if (x0Var instanceof i06) {
            boolean z2 = this.e.i;
            boolean z3 = !z2;
            zqi zqiVar = new zqi(new Function0(this) { // from class: p16
                public final /* synthetic */ s16 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b3 = b2;
                    s16 s16Var = this.c;
                    switch (b3) {
                        case 0:
                            wic wicVar = s16Var.i;
                            if (wicVar != null) {
                                wicVar.d(s16Var.j, s16Var.e.f, s16Var.k.f0(), 0, s16Var.e.d);
                            }
                            s16Var.g.invoke(Long.valueOf(s16Var.e.f));
                            return Unit.a;
                        case 1:
                            a36 a36Var = s16Var.e;
                            sdi sdiVar = a36Var.h;
                            if (sdiVar == null) {
                                return null;
                            }
                            s16Var.f.invoke(new wz5(a36Var.f, sdiVar, s16Var.j, 0, a36Var.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                            return Unit.a;
                        default:
                            a36 a36Var2 = s16Var.e;
                            sdi sdiVar2 = a36Var2.j;
                            if (sdiVar2 == null) {
                                return null;
                            }
                            s16Var.f.invoke(new wz5(a36Var2.f, sdiVar2, s16Var.j, 0, a36Var2.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                            return Unit.a;
                    }
                }
            });
            Integer num = (Integer) x0Var.c;
            xu5Var = new xu5(x0Var, z2, z3, zqiVar, num != null ? num.intValue() : 0);
        } else if (x0Var instanceof j06) {
            boolean z4 = this.e.i;
            boolean z5 = !z4;
            final byte b3 = z ? (byte) 1 : (byte) 0;
            zqi zqiVar2 = new zqi(new Function0(this) { // from class: q16
                public final /* synthetic */ s16 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b4 = b3;
                    x0 x0Var2 = x0Var;
                    p55 p55Var2 = p55Var;
                    s16 s16Var = this.c;
                    switch (b4) {
                        case 0:
                            PopupMenu popupMenuR = s16Var.r(p55Var2, ((j06) x0Var2).e);
                            if (popupMenuR == null) {
                                return null;
                            }
                            popupMenuR.show();
                            return Unit.a;
                        default:
                            PopupMenu popupMenuR2 = s16Var.r(p55Var2, ((h06) x0Var2).e);
                            if (popupMenuR2 == null) {
                                return null;
                            }
                            popupMenuR2.show();
                            return Unit.a;
                    }
                }
            });
            Integer num2 = (Integer) x0Var.c;
            xu5Var = new xu5(x0Var, z4, z5, zqiVar2, num2 != null ? num2.intValue() : 0);
        } else if (x0Var instanceof h06) {
            boolean z6 = this.e.i;
            boolean z7 = !z6;
            zqi zqiVar3 = new zqi(new Function0(this) { // from class: q16
                public final /* synthetic */ s16 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    byte b4 = b2;
                    x0 x0Var2 = x0Var;
                    p55 p55Var2 = p55Var;
                    s16 s16Var = this.c;
                    switch (b4) {
                        case 0:
                            PopupMenu popupMenuR = s16Var.r(p55Var2, ((j06) x0Var2).e);
                            if (popupMenuR == null) {
                                return null;
                            }
                            popupMenuR.show();
                            return Unit.a;
                        default:
                            PopupMenu popupMenuR2 = s16Var.r(p55Var2, ((h06) x0Var2).e);
                            if (popupMenuR2 == null) {
                                return null;
                            }
                            popupMenuR2.show();
                            return Unit.a;
                    }
                }
            });
            Integer num3 = (Integer) x0Var.c;
            xu5Var = new xu5(x0Var, z6, z7, zqiVar3, num3 != null ? num3.intValue() : 0);
        } else {
            if (!(x0Var instanceof g06)) {
                k530.a();
                return;
            }
            xu5Var = xu5.l;
        }
        p55Var.G = xu5Var;
        synchronized (p55Var) {
            p55Var.K |= 4;
        }
        p55Var.m(11);
        p55Var.p();
        final byte b4 = 2;
        p55Var.D = new zqi(new Function0(this) { // from class: p16
            public final /* synthetic */ s16 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                s16 s16Var = this.c;
                switch (b5) {
                    case 0:
                        wic wicVar = s16Var.i;
                        if (wicVar != null) {
                            wicVar.d(s16Var.j, s16Var.e.f, s16Var.k.f0(), 0, s16Var.e.d);
                        }
                        s16Var.g.invoke(Long.valueOf(s16Var.e.f));
                        return Unit.a;
                    case 1:
                        a36 a36Var = s16Var.e;
                        sdi sdiVar = a36Var.h;
                        if (sdiVar == null) {
                            return null;
                        }
                        s16Var.f.invoke(new wz5(a36Var.f, sdiVar, s16Var.j, 0, a36Var.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                        return Unit.a;
                    default:
                        a36 a36Var2 = s16Var.e;
                        sdi sdiVar2 = a36Var2.j;
                        if (sdiVar2 == null) {
                            return null;
                        }
                        s16Var.f.invoke(new wz5(a36Var2.f, sdiVar2, s16Var.j, 0, a36Var2.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                        return Unit.a;
                }
            }
        });
        synchronized (p55Var) {
            p55Var.K |= 128;
        }
        p55Var.m(60);
        p55Var.p();
        a36 a36Var = this.e;
        if (!a36Var.i && a36Var.k) {
            z = true;
        }
        p55Var.F = Boolean.valueOf(z);
        synchronized (p55Var) {
            p55Var.K |= 1;
        }
        p55Var.m(59);
        p55Var.p();
    }

    public final PopupMenu r(p55 p55Var, String str) {
        final sdi sdiVar = this.e.h;
        if (sdiVar == null) {
            return null;
        }
        PopupMenu popupMenu = new PopupMenu(p55Var.d.getContext(), p55Var.x);
        popupMenu.getMenu().add(0, 0, 0, str);
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: r16
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() != 0) {
                    return false;
                }
                s16 s16Var = this.a;
                Function2 function2 = s16Var.f;
                a36 a36Var = s16Var.e;
                function2.invoke(new wz5(a36Var.f, sdiVar, s16Var.j, 0, a36Var.d), ((x16) s16Var.k.c).toAnalyticsLocation());
                return true;
            }
        });
        return popupMenu;
    }
}
