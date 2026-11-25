package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.preference.PreferenceDialogFragmentCompat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class rx {
    public final nx a;
    public final int b;

    public rx(Context context, int i) {
        this.a = new nx(new ContextThemeWrapper(context, sx.f(i, context)));
        this.b = i;
    }

    public void a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        nx nxVar = this.a;
        nxVar.p = listAdapter;
        nxVar.q = onClickListener;
    }

    public rx b(Drawable drawable) {
        this.a.c = drawable;
        return this;
    }

    public rx c(CharSequence charSequence) {
        this.a.f = charSequence;
        return this;
    }

    public sx create() {
        ListAdapter pxVar;
        nx nxVar = this.a;
        ContextThemeWrapper contextThemeWrapper = nxVar.a;
        ContextThemeWrapper contextThemeWrapper2 = nxVar.a;
        sx sxVar = new sx(contextThemeWrapper, this.b);
        View view = nxVar.e;
        qx qxVar = sxVar.h;
        if (view != null) {
            qxVar.w = view;
        } else {
            CharSequence charSequence = nxVar.d;
            if (charSequence != null) {
                qxVar.d = charSequence;
                TextView textView = qxVar.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = nxVar.c;
            if (drawable != null) {
                qxVar.s = drawable;
                ImageView imageView = qxVar.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    qxVar.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = nxVar.f;
        if (charSequence2 != null) {
            qxVar.e = charSequence2;
            TextView textView2 = qxVar.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = nxVar.g;
        if (charSequence3 != null) {
            qxVar.c(-1, charSequence3, nxVar.h);
        }
        CharSequence charSequence4 = nxVar.i;
        if (charSequence4 != null) {
            qxVar.c(-2, charSequence4, nxVar.j);
        }
        CharSequence charSequence5 = nxVar.k;
        if (charSequence5 != null) {
            qxVar.c(-3, charSequence5, nxVar.l);
        }
        if (nxVar.o != null || nxVar.p != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) nxVar.b.inflate(qxVar.A, (ViewGroup) null);
            if (nxVar.t) {
                pxVar = new kx(nxVar, contextThemeWrapper2, qxVar.B, nxVar.o, alertController$RecycleListView);
            } else {
                int i = nxVar.u ? qxVar.C : qxVar.D;
                pxVar = nxVar.p;
                if (pxVar == null) {
                    pxVar = new px(contextThemeWrapper2, i, R.id.text1, nxVar.o);
                }
            }
            qxVar.x = pxVar;
            qxVar.y = nxVar.v;
            if (nxVar.q != null) {
                alertController$RecycleListView.setOnItemClickListener(new lx(nxVar, qxVar));
            } else if (nxVar.w != null) {
                alertController$RecycleListView.setOnItemClickListener(new mx(nxVar, alertController$RecycleListView, qxVar));
            }
            if (nxVar.u) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (nxVar.t) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            qxVar.f = alertController$RecycleListView;
        }
        View view2 = nxVar.r;
        if (view2 != null) {
            qxVar.g = view2;
            qxVar.h = false;
        }
        sxVar.setCancelable(nxVar.m);
        if (nxVar.m) {
            sxVar.setCanceledOnTouchOutside(true);
        }
        sxVar.setOnCancelListener(null);
        sxVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = nxVar.n;
        if (onKeyListener != null) {
            sxVar.setOnKeyListener(onKeyListener);
        }
        return sxVar;
    }

    public void d(int i) {
        nx nxVar = this.a;
        nxVar.f = nxVar.a.getText(i);
    }

    public rx e(CharSequence charSequence, PreferenceDialogFragmentCompat preferenceDialogFragmentCompat) {
        nx nxVar = this.a;
        nxVar.i = charSequence;
        nxVar.j = preferenceDialogFragmentCompat;
        return this;
    }

    public void f(zb2 zb2Var) {
        nx nxVar = this.a;
        nxVar.k = nxVar.a.getText(com.alltrails.alltrails.R.string.mapbox_attributionTelemetryNeutral);
        nxVar.l = zb2Var;
    }

    public rx g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        nx nxVar = this.a;
        nxVar.g = charSequence;
        nxVar.h = onClickListener;
        return this;
    }

    public Context getContext() {
        return this.a.a;
    }

    public void h(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        nx nxVar = this.a;
        nxVar.o = charSequenceArr;
        nxVar.q = onClickListener;
        nxVar.v = i;
        nxVar.u = true;
    }

    public void i(int i) {
        nx nxVar = this.a;
        nxVar.d = nxVar.a.getText(i);
    }

    public final sx j() {
        sx sxVarCreate = create();
        sxVarCreate.show();
        return sxVarCreate;
    }

    public rx setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        nx nxVar = this.a;
        nxVar.i = nxVar.a.getText(i);
        nxVar.j = onClickListener;
        return this;
    }

    public rx setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        nx nxVar = this.a;
        nxVar.g = nxVar.a.getText(i);
        nxVar.h = onClickListener;
        return this;
    }

    public rx setTitle(CharSequence charSequence) {
        this.a.d = charSequence;
        return this;
    }

    public rx setView(View view) {
        this.a.r = view;
        return this;
    }

    public rx(Context context) {
        this(context, sx.f(0, context));
    }
}
