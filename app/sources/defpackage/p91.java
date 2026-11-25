package defpackage;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p91 {
    public final q91 a;
    public final n91 b;
    public final n91 c;
    public final View d;

    public p91(q91 q91Var, n91 n91Var, n91 n91Var2, View view) {
        this.a = q91Var;
        this.b = n91Var;
        this.c = n91Var2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        int i2;
        djy djyVar = (djy) this.b.invoke();
        byte b = 0;
        if (Intrinsics.f(djyVar, null)) {
            return false;
        }
        menu.clear();
        List list = djyVar.a;
        int size = list.size();
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        while (i3 < size) {
            cjy cjyVar = (cjy) list.get(i3);
            byte b2 = 2;
            if (cjyVar instanceof ljy) {
                i = i4 + 1;
                Object obj = cjyVar.a;
                if (Intrinsics.f(obj, hvo.f)) {
                    i2 = R.id.cut;
                } else if (Intrinsics.f(obj, hvo.g)) {
                    i2 = R.id.copy;
                } else if (Intrinsics.f(obj, hvo.h)) {
                    i2 = R.id.paste;
                } else if (Intrinsics.f(obj, hvo.i)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = Intrinsics.f(obj, hvo.j) ? R.id.autofill : i4;
                }
                ljy ljyVar = (ljy) cjyVar;
                MenuItem menuItemAdd = menu.add(i5, i2, i4, ljyVar.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new o91(ljyVar, this, b));
            } else {
                if (cjyVar instanceof rjy) {
                    i = i4 + 1;
                    Context context = this.d.getContext();
                    rjy rjyVar = (rjy) cjyVar;
                    TextClassification textClassification = rjyVar.b;
                    int i6 = rjyVar.c;
                    if (i6 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i4, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(textClassification.getIcon());
                        menuItemAdd2.setOnMenuItemClickListener(new o91(context, textClassification, b2));
                    } else {
                        byte b3 = i6 == 0 ? (byte) 1 : b;
                        final RemoteAction remoteAction = textClassification.getActions().get(i6);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, b3 != 0 ? 16908353 : b, i4, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(b3 == 0 ? (byte) 0 : (byte) 2);
                        if (b3 != 0 || remoteAction.shouldShowIcon()) {
                            menuItemAdd3.setIcon(remoteAction.getIcon().loadDrawable(context));
                        }
                        menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: moy
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) throws PendingIntent.CanceledException {
                                PendingIntent actionIntent = remoteAction.getActionIntent();
                                if (Build.VERSION.SDK_INT >= 34) {
                                    n7.s(actionIntent);
                                    return true;
                                }
                                actionIntent.send();
                                return true;
                            }
                        });
                    }
                } else if (cjyVar instanceof pjy) {
                    i5++;
                }
                i3++;
                b = 0;
            }
            i4 = i;
            i3++;
            b = 0;
        }
        return true;
    }
}
