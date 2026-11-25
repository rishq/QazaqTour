package defpackage;

import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u16 implements x73 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u16(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x73
    public final void onClick(View view) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t16 t16Var = (t16) obj;
                view.getClass();
                final int i = t16Var.a;
                View view2 = t16Var.b;
                final lr10 lr10Var = t16Var.c;
                final hr10 hr10Var = t16Var.d;
                String str = t16Var.e;
                final mu5 mu5Var = t16Var.f;
                PopupMenu popupMenu = new PopupMenu(view2.getContext(), view2);
                popupMenu.getMenu().add(0, 0, 0, str);
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: v16
                    @Override // android.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        if (menuItem.getItemId() != 0) {
                            return false;
                        }
                        mu5Var.U2(new v8n(i, lr10Var), hr10Var);
                        return true;
                    }
                });
                popupMenu.show();
                break;
            default:
                nfw nfwVar = (nfw) obj;
                view.getClass();
                Continuation continuation = null;
                ln1.f0(szr.x(nfwVar.g.a()), null, null, new neb((byte) 1, continuation, new hp2((Object) nfwVar, continuation, (byte) 18)), 3);
                break;
        }
    }
}
