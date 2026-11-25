package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oei extends vb3 {
    public final l8i e;
    public final Function0 f;
    public final Function0 g;
    public final Function0 h;
    public final rei i;
    public final WeakReference j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oei(l8i l8iVar, Function0 function0, ue6 ue6Var, se6 se6Var, rei reiVar, long j, WeakReference weakReference, int i) {
        super(j);
        Function0 neiVar = (i & 4) != 0 ? new nei((byte) 0) : ue6Var;
        Function0 neiVar2 = (i & 8) != 0 ? new nei((byte) 1) : se6Var;
        weakReference = (i & 128) != 0 ? null : weakReference;
        this.e = l8iVar;
        this.f = function0;
        this.g = neiVar;
        this.h = neiVar2;
        this.i = reiVar;
        this.j = weakReference;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        pei peiVar = (pei) dj20Var;
        peiVar.getClass();
        qei qeiVar = (qei) peiVar;
        qeiVar.C = this.i;
        synchronized (qeiVar) {
            qeiVar.E |= 1;
        }
        qeiVar.m(21);
        qeiVar.p();
        ConstraintLayout constraintLayout = peiVar.z;
        constraintLayout.getClass();
        final byte b = 0;
        vzd.B(constraintLayout, peiVar.d.getContext().getString(R.string.accessibility_list_click_label), new Function1(this) { // from class: lei
            public final /* synthetic */ oei c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b2 = b;
                oei oeiVar = this.c;
                View view = (View) obj;
                switch (b2) {
                    case 0:
                        view.getClass();
                        oeiVar.f.invoke();
                        break;
                    default:
                        view.getClass();
                        oeiVar.g.invoke();
                        break;
                }
                return Unit.a;
            }
        });
        ImageView imageView = peiVar.t;
        imageView.getClass();
        final byte b2 = 1;
        vzd.B(imageView, peiVar.d.getContext().getString(R.string.accessibility_list_delete_button_click_label, this.i.a), new Function1(this) { // from class: lei
            public final /* synthetic */ oei c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                oei oeiVar = this.c;
                View view = (View) obj;
                switch (b3) {
                    case 0:
                        view.getClass();
                        oeiVar.f.invoke();
                        break;
                    default:
                        view.getClass();
                        oeiVar.g.invoke();
                        break;
                }
                return Unit.a;
            }
        });
        ImageView imageView2 = peiVar.B;
        imageView2.getClass();
        String[] strArr = (String[]) this.i.c.toArray(new String[0]);
        oy2.R(imageView2, (String[]) Arrays.copyOf(strArr, strArr.length), null, null, null, null, null, Integer.valueOf(this.i.e), null, null, null, 3838);
        boolean z = this.i.j;
        ImageView imageView3 = peiVar.s;
        if (z) {
            imageView3.setVisibility(0);
        } else {
            imageView3.setVisibility(8);
        }
        peiVar.v.setContent(new gh5(true, 1026494265, new mei(this, b)));
    }

    @Override // defpackage.ub3
    /* JADX INFO: renamed from: e */
    public final o8f d(View view) {
        view.getClass();
        final o8f o8fVar = new o8f(l(view));
        ((pei) o8fVar.b).y.setOnTouchListener(new View.OnTouchListener() { // from class: kei
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                ga4 ga4Var;
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                WeakReference weakReference = this.b.j;
                if (weakReference == null || (ga4Var = (ga4) weakReference.get()) == null) {
                    return true;
                }
                ga4Var.a(o8fVar);
                return true;
            }
        });
        return o8fVar;
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int h() {
        return this.i.h ? 3 : 0;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        if (ub3Var instanceof oei) {
            return ((oei) ub3Var).i.equals(this.i);
        }
        return false;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = pei.D;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        pei peiVar = (pei) ek20.c(null, view, R.layout.list);
        s7j.U(peiVar, this.e);
        return peiVar;
    }
}
